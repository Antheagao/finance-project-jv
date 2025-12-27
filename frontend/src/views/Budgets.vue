<template>
  <div>
    <div class="card">
      <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
        <h1>Budgets</h1>
        <button class="btn btn-primary" @click="openModal()">Add Budget</button>
      </div>

      <div v-if="message" :class="['alert', messageType === 'success' ? 'alert-success' : 'alert-error']">
        {{ message }}
      </div>

      <table class="table" v-if="budgets.length > 0">
        <thead>
          <tr>
            <th>Category</th>
            <th>Amount</th>
            <th>Start Date</th>
            <th>End Date</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="budget in budgets" :key="budget.id">
            <td>{{ budget.categoryName }}</td>
            <td>${{ formatCurrency(budget.amount) }}</td>
            <td>{{ formatDate(budget.startDate) }}</td>
            <td>{{ formatDate(budget.endDate) }}</td>
            <td>
              <span :style="{ color: isActive(budget) ? '#10b981' : '#6b7280' }">
                {{ isActive(budget) ? 'Active' : 'Inactive' }}
              </span>
            </td>
            <td>
              <button class="btn btn-secondary" @click="openModal(budget)" style="margin-right: 8px;">Edit</button>
              <button class="btn btn-danger" @click="deleteBudget(budget.id)">Delete</button>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else style="text-align: center; padding: 40px; color: #6b7280;">
        No budgets found. Create your first budget!
      </div>
    </div>

    <!-- Modal -->
    <div v-if="showModal" class="modal" @click.self="closeModal">
      <div class="modal-content">
        <div class="modal-header">
          <h2>{{ editingBudget ? 'Edit Budget' : 'Add Budget' }}</h2>
          <button class="close-btn" @click="closeModal">&times;</button>
        </div>
        <form @submit.prevent="saveBudget">
          <div class="form-group">
            <label>Category *</label>
            <select v-model.number="formData.categoryId" required>
              <option value="">Select a category</option>
              <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
            </select>
          </div>
          <div class="form-group">
            <label>Amount *</label>
            <input v-model.number="formData.amount" type="number" step="0.01" min="0.01" required />
          </div>
          <div class="form-group">
            <label>Start Date *</label>
            <input v-model="formData.startDate" type="date" required />
          </div>
          <div class="form-group">
            <label>End Date *</label>
            <input v-model="formData.endDate" type="date" required />
          </div>
          <div style="display: flex; gap: 10px; justify-content: flex-end;">
            <button type="button" class="btn btn-secondary" @click="closeModal">Cancel</button>
            <button type="submit" class="btn btn-primary">Save</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script>
import { budgetService, categoryService } from '../services/api'

export default {
  name: 'Budgets',
  data() {
    return {
      budgets: [],
      categories: [],
      showModal: false,
      editingBudget: null,
      formData: {
        amount: '',
        categoryId: '',
        startDate: '',
        endDate: ''
      },
      message: '',
      messageType: 'success'
    }
  },
  mounted() {
    this.loadCategories()
    this.loadBudgets()
  },
  methods: {
    async loadCategories() {
      try {
        const response = await categoryService.getAll()
        this.categories = response.data
      } catch (error) {
        this.showMessage('Error loading categories', 'error')
      }
    },
    async loadBudgets() {
      try {
        const response = await budgetService.getAll()
        this.budgets = response.data
      } catch (error) {
        this.showMessage('Error loading budgets', 'error')
      }
    },
    openModal(budget = null) {
      this.editingBudget = budget
      if (budget) {
        this.formData = {
          amount: budget.amount,
          categoryId: budget.categoryId,
          startDate: budget.startDate,
          endDate: budget.endDate
        }
      } else {
        const today = new Date().toISOString().split('T')[0]
        this.formData = {
          amount: '',
          categoryId: '',
          startDate: today,
          endDate: ''
        }
      }
      this.showModal = true
    },
    closeModal() {
      this.showModal = false
      this.editingBudget = null
      const today = new Date().toISOString().split('T')[0]
      this.formData = {
        amount: '',
        categoryId: '',
        startDate: today,
        endDate: ''
      }
    },
    async saveBudget() {
      try {
        if (this.editingBudget) {
          await budgetService.update(this.editingBudget.id, this.formData)
          this.showMessage('Budget updated successfully', 'success')
        } else {
          await budgetService.create(this.formData)
          this.showMessage('Budget created successfully', 'success')
        }
        this.closeModal()
        this.loadBudgets()
      } catch (error) {
        this.showMessage('Error saving budget', 'error')
      }
    },
    async deleteBudget(id) {
      if (!confirm('Are you sure you want to delete this budget?')) {
        return
      }
      try {
        await budgetService.delete(id)
        this.showMessage('Budget deleted successfully', 'success')
        this.loadBudgets()
      } catch (error) {
        this.showMessage('Error deleting budget', 'error')
      }
    },
    isActive(budget) {
      const today = new Date()
      const startDate = new Date(budget.startDate)
      const endDate = new Date(budget.endDate)
      return today >= startDate && today <= endDate
    },
    formatCurrency(amount) {
      return parseFloat(amount).toFixed(2)
    },
    formatDate(dateString) {
      if (!dateString) return '-'
      return new Date(dateString).toLocaleDateString()
    },
    showMessage(text, type) {
      this.message = text
      this.messageType = type
      setTimeout(() => {
        this.message = ''
      }, 3000)
    }
  }
}
</script>

