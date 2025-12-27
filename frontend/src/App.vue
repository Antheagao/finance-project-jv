<template>
  <div id="app">
    <nav class="navbar">
      <div class="navbar-content">
        <div class="navbar-brand">💰 Finance Tracker</div>
        <div class="navbar-nav">
          <router-link to="/expenses" class="nav-link">Expenses</router-link>
          <router-link to="/budgets" class="nav-link">Budgets</router-link>
          <router-link to="/categories" class="nav-link">Categories</router-link>
          <router-link to="/reports" class="nav-link">Reports</router-link>
        </div>
      </div>
    </nav>
    <div class="container">
      <router-view />
    </div>
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>

