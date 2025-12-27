<template>
  <div>
    <div class="card">
      <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
        <h1>Categories</h1>
        <button class="btn btn-primary" @click="openModal()">Add Category</button>
      </div>

      <div v-if="message" :class="['alert', messageType === 'success' ? 'alert-success' : 'alert-error']">
        {{ message }}
      </div>

      <table class="table" v-if="categories.length > 0">
        <thead>
          <tr>
            <th>Name</th>
            <th>Description</th>
            <th>Created At</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="category in categories" :key="category.id">
            <td>{{ category.name }}</td>
            <td>{{ category.description || '-' }}</td>
            <td>{{ formatDate(category.createdAt) }}</td>
            <td>
              <button class="btn btn-secondary" @click="openModal(category)" style="margin-right: 8px;">Edit</button>
              <button class="btn btn-danger" @click="deleteCategory(category.id)">Delete</button>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-else style="text-align: center; padding: 40px; color: #6b7280;">
        No categories found. Create your first category!
      </div>
    </div>

    <!-- Modal -->
    <div v-if="showModal" class="modal" @click.self="closeModal">
      <div class="modal-content">
        <div class="modal-header">
          <h2>{{ editingCategory ? 'Edit Category' : 'Add Category' }}</h2>
          <button class="close-btn" @click="closeModal">&times;</button>
        </div>
        <form @submit.prevent="saveCategory">
          <div class="form-group">
            <label>Name *</label>
            <input v-model="formData.name" type="text" required />
          </div>
          <div class="form-group">
            <label>Description</label>
            <textarea v-model="formData.description" rows="3"></textarea>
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
import { categoryService } from '../services/api'

export default {
  name: 'Categories',
  data() {
    return {
      categories: [],
      showModal: false,
      editingCategory: null,
      formData: {
        name: '',
        description: ''
      },
      message: '',
      messageType: 'success'
    }
  },
  mounted() {
    this.loadCategories()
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
    openModal(category = null) {
      this.editingCategory = category
      if (category) {
        this.formData = {
          name: category.name,
          description: category.description || ''
        }
      } else {
        this.formData = {
          name: '',
          description: ''
        }
      }
      this.showModal = true
    },
    closeModal() {
      this.showModal = false
      this.editingCategory = null
      this.formData = {
        name: '',
        description: ''
      }
    },
    async saveCategory() {
      try {
        if (this.editingCategory) {
          await categoryService.update(this.editingCategory.id, this.formData)
          this.showMessage('Category updated successfully', 'success')
        } else {
          await categoryService.create(this.formData)
          this.showMessage('Category created successfully', 'success')
        }
        this.closeModal()
        this.loadCategories()
      } catch (error) {
        this.showMessage('Error saving category', 'error')
      }
    },
    async deleteCategory(id) {
      if (!confirm('Are you sure you want to delete this category?')) {
        return
      }
      try {
        await categoryService.delete(id)
        this.showMessage('Category deleted successfully', 'success')
        this.loadCategories()
      } catch (error) {
        this.showMessage('Error deleting category', 'error')
      }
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

