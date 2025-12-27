<template>
  <div>
    <div class="card">
      <h1 style="margin-bottom: 20px;">Reports & Analytics</h1>
      
      <div style="margin-bottom: 20px; display: flex; gap: 10px; align-items: center;">
        <label>Start Date:</label>
        <input v-model="startDate" type="date" style="padding: 8px; border-radius: 6px;" />
        <label>End Date:</label>
        <input v-model="endDate" type="date" style="padding: 8px; border-radius: 6px;" />
        <button class="btn btn-primary" @click="loadAnalytics">Load Report</button>
      </div>

      <div v-if="loading" style="text-align: center; padding: 40px;">
        Loading analytics...
      </div>

      <div v-else-if="analytics">
        <!-- Statistics Cards -->
        <div class="stats-grid">
          <div class="stat-card">
            <h3>Total Expenses</h3>
            <div class="value">${{ formatCurrency(analytics.totalExpenses) }}</div>
          </div>
          <div class="stat-card">
            <h3>Total Budget</h3>
            <div class="value">${{ formatCurrency(analytics.totalBudget) }}</div>
          </div>
          <div class="stat-card">
            <h3>Remaining Budget</h3>
            <div class="value" :class="analytics.remainingBudget >= 0 ? 'positive' : 'negative'">
              ${{ formatCurrency(analytics.remainingBudget) }}
            </div>
          </div>
        </div>

        <!-- Expenses by Category -->
        <div class="card" style="margin-top: 20px;">
          <h2 style="margin-bottom: 20px;">Expenses by Category</h2>
          <table class="table" v-if="analytics.expensesByCategory && analytics.expensesByCategory.length > 0">
            <thead>
              <tr>
                <th>Category</th>
                <th>Total Amount</th>
                <th>Number of Expenses</th>
                <th>Average</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in analytics.expensesByCategory" :key="item.categoryName">
                <td>{{ item.categoryName }}</td>
                <td>${{ formatCurrency(item.totalAmount) }}</td>
                <td>{{ item.expenseCount }}</td>
                <td>${{ formatCurrency(item.totalAmount / item.expenseCount) }}</td>
              </tr>
            </tbody>
          </table>
          <div v-else style="text-align: center; padding: 20px; color: #6b7280;">
            No expenses found for this period.
          </div>
        </div>

        <!-- Monthly Expenses -->
        <div class="card" style="margin-top: 20px;">
          <h2 style="margin-bottom: 20px;">Monthly Expenses</h2>
          <table class="table" v-if="analytics.monthlyExpenses && Object.keys(analytics.monthlyExpenses).length > 0">
            <thead>
              <tr>
                <th>Month</th>
                <th>Total Amount</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(amount, month) in analytics.monthlyExpenses" :key="month">
                <td>{{ formatMonth(month) }}</td>
                <td>${{ formatCurrency(amount) }}</td>
              </tr>
            </tbody>
          </table>
          <div v-else style="text-align: center; padding: 20px; color: #6b7280;">
            No monthly data available.
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { analyticsService } from '../services/api'

export default {
  name: 'Reports',
  data() {
    const today = new Date()
    const firstDay = new Date(today.getFullYear(), today.getMonth(), 1)
    return {
      startDate: firstDay.toISOString().split('T')[0],
      endDate: today.toISOString().split('T')[0],
      analytics: null,
      loading: false
    }
  },
  mounted() {
    this.loadAnalytics()
  },
  methods: {
    async loadAnalytics() {
      this.loading = true
      try {
        const params = {
          startDate: this.startDate,
          endDate: this.endDate
        }
        const response = await analyticsService.getAnalytics(params)
        this.analytics = response.data
      } catch (error) {
        console.error('Error loading analytics:', error)
      } finally {
        this.loading = false
      }
    },
    formatCurrency(amount) {
      if (!amount) return '0.00'
      return parseFloat(amount).toFixed(2)
    },
    formatMonth(monthString) {
      const [year, month] = monthString.split('-')
      const date = new Date(year, month - 1, 1)
      return date.toLocaleDateString('en-US', { year: 'numeric', month: 'long' })
    }
  }
}
</script>

