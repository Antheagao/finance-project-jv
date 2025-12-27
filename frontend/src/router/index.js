import { createRouter, createWebHistory } from 'vue-router'
import Expenses from '../views/Expenses.vue'
import Budgets from '../views/Budgets.vue'
import Categories from '../views/Categories.vue'
import Reports from '../views/Reports.vue'

const routes = [
  {
    path: '/',
    redirect: '/expenses'
  },
  {
    path: '/expenses',
    name: 'Expenses',
    component: Expenses
  },
  {
    path: '/budgets',
    name: 'Budgets',
    component: Budgets
  },
  {
    path: '/categories',
    name: 'Categories',
    component: Categories
  },
  {
    path: '/reports',
    name: 'Reports',
    component: Reports
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router

