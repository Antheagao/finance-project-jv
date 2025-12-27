<template>
  <div>
    <div class="card">
      <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
        <h1>Expenses</h1>
        <button class="btn btn-primary" @click="openModal()">Add Expense</button>
      </div>

      <div v-if="message" :class="['alert', messageType === 'success' ? 'alert-success' : 'alert-error']">
        {{ message }}
      </div>

      <div style="margin-bottom: 20px; display: flex; gap: 10px;">
        <select v-model="selectedCategory" @change="loadExpenses" style="padding: 8px; border-radius: 6px;">
          <option value="">All Categories</option>
          <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
        </select>
      </div>

      <table class="table" v-if="expenses.length > 0">
        <thead>
          <tr>
            <th>Description</th>
            <th>Amount</th>
            <th>Category</th>
            <th>Date</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="expense in expenses" :key="expense.id">
            <td>{{ expense.description }}</td>
            <td>${{ formatCurrency(expense.amount) }}</td>
            <td>{{ expense.categoryName }}</td>
            <td>{{ formatDate(expense.date) }}</td>
            <td>
              <button class="btn btn-secondary" @click="openModal(expense)" style="margin-right: 8px;">Edit</button>
              <button class="btn btn-danger" @click="deleteExpense(expense.id)">Delete</button>
            </td>
          </tr>
        </tbody>
        <tfoot>
          <tr style="font-weight: bold; background: #f9fafb;">
            <td colspan="1">Total</td>
            <td>${{ formatCurrency(totalAmount) }}</td>
            <td colspan="3"></td>
          </tr>
        </tfoot>
      </table>
      <div v-else style="text-align: center; padding: 40px; color: #6b7280;">
        No expenses found. Add your first expense!
      </div>
    </div>

    <!-- Modal -->
    <div v-if="showModal" class="modal" @click.self="closeModal">
      <div class="modal-content">
        <div class="modal-header">
          <h2>{{ editingExpense ? 'Edit Expense' : 'Add Expense' }}</h2>
          <button class="close-btn" @click="closeModal">&times;</button>
        </div>
        <form @submit.prevent="saveExpense">
          <div class="form-group">
            <label>Description *</label>
            <input v-model="formData.description" type="text" required />
          </div>
          <div class="form-group">
            <label>Amount *</label>
            <input v-model.number="formData.amount" type="number" step="0.01" min="0.01" required />
          </div>
          <div class="form-group">
            <label>Category *</label>
            <select v-model.number="formData.categoryId" required>
              <option value="">Select a category</option>
              <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
            </select>
          </div>
          <div class="form-group">
            <label>Date *</label>
            <input v-model="formData.date" type="date" required />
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
import { expenseService, categoryService } from '../services/api'

export default {
  name: 'Expenses',
  data() {
    return {
      expenses: [],
      categories: [],
      showModal: false,
      editingExpense: null,
      selectedCategory: '',
      formData: {
        description: '',
        amount: '',
        categoryId: '',
        date: new Date().toISOString().split('T')[0]
      },
      message: '',
      messageType: 'success'
    }
  },
  computed: {
    totalAmount() {
      return this.expenses.reduce((sum, expense) => sum + parseFloat(expense.amount), 0)
    }
  },
  mounted() {
    this.loadCategories()
    this.loadExpenses()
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
    async loadExpenses() {
      try {
        const params = this.selectedCategory ? { categoryId: this.selectedCategory } : {}
        const response = await expenseService.getAll(params)
        this.expenses = response.data
      } catch (error) {
        this.showMessage('Error loading expenses', 'error')
      }
    },
    openModal(expense = null) {
      this.editingExpense = expense
      if (expense) {
        this.formData = {
          description: expense.description,
          amount: expense.amount,
          categoryId: expense.categoryId,
          date: expense.date
        }
      } else {
        this.formData = {
          description: '',
          amount: '',
          categoryId: '',
          date: new Date().toISOString().split('T')[0]
        }
      }
      this.showModal = true
    },
    closeModal() {
      this.showModal = false
      this.editingExpense = null
      this.formData = {
        description: '',
        amount: '',
        categoryId: '',
        date: new Date().toISOString().split('T')[0]
      }
    },
    async saveExpense() {
      try {
        if (this.editingExpense) {
          await expenseService.update(this.editingExpense.id, this.formData)
          this.showMessage('Expense updated successfully', 'success')
        } else {
          await expenseService.create(this.formData)
          this.showMessage('Expense created successfully', 'success')
        }
        this.closeModal()
        this.loadExpenses()
      } catch (error) {
        this.showMessage('Error saving expense', 'error')
      }
    },
    async deleteExpense(id) {
      if (!confirm('Are you sure you want to delete this expense?')) {
        return
      }
      try {
        await expenseService.delete(id)
        this.showMessage('Expense deleted successfully', 'success')
        this.loadExpenses()
      } catch (error) {
        this.showMessage('Error deleting expense', 'error')
      }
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

