# 💰 Finance Tracker Application

A comprehensive full-stack finance tracking application built with Java Spring Boot backend, PostgreSQL database, and Vue.js frontend. Track your expenses, manage budgets, organize categories, and analyze your spending patterns with detailed reports and analytics.

![Finance Tracker](docs/images/dashboard.png)

## ✨ Features

### 📊 Expense Tracking
Track all your expenses with detailed information including description, amount, category, and date. Filter expenses by category and view totals.

![Create Expense](docs/images/create-expense.png)
*Add new expenses with category assignment*

![View Expenses](docs/images/view-expenses.png)
*View all expenses with filtering options*

![Update Expense](docs/images/update-expense.png)
*Edit expense details*

![Delete Expense](docs/images/delete-expense.png)
*Remove expenses with confirmation*

### 💵 Budget Management
Set budgets for categories with specific date ranges. Monitor your spending against budgets and track remaining budget amounts.

![Create Budget](docs/images/create-budget.png)
*Set budgets for categories with date ranges*

![View Budgets](docs/images/view-budgets.png)
*View all budgets with active/inactive status*

![Update Budget](docs/images/update-budget.png)
*Modify budget amounts and date ranges*

![Delete Budget](docs/images/delete-budget.png)
*Remove budgets when no longer needed*

### 🏷️ Category Management
Organize your expenses with custom categories. Full CRUD operations for category management.

![Create Category](docs/images/create-category.png)
*Create new expense categories*

![View Categories](docs/images/view-categories.png)
*View all categories*

![Update Category](docs/images/update-category.png)
*Edit category names and descriptions*

![Delete Category](docs/images/delete-category.png)
*Remove categories*

### 📈 Reports & Analytics
Comprehensive analytics dashboard showing:
- Total expenses and budgets
- Remaining budget calculations
- Expenses breakdown by category
- Monthly spending trends
- Category-wise budget vs expenses comparison

![Reports Dashboard](docs/images/reports-dashboard.png)
*Analytics dashboard with spending insights*

![Category Analytics](docs/images/category-analytics.png)
*Detailed category-wise expense analysis*

![Monthly Trends](docs/images/monthly-trends.png)
*Monthly spending trends visualization*

## 🛠️ Tech Stack

### Backend
- **Java 17** - Modern Java features and performance
- **Spring Boot 3.2.0** - Rapid application development framework
- **Spring Data JPA** - Data persistence layer
- **PostgreSQL** - Robust relational database
- **Maven** - Dependency management and build tool
- **Lombok** - Reduces boilerplate code
- **Dotenv Java** - Environment variable management

### Frontend
- **Vue.js 3** - Progressive JavaScript framework
- **Vue Router** - Client-side routing
- **Axios** - HTTP client for API calls
- **Vite** - Next-generation frontend build tool
- **Modern CSS** - Beautiful gradient design and responsive UI

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17** or higher ([Download](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html))
- **Maven 3.6+** ([Download](https://maven.apache.org/download.cgi))
- **PostgreSQL 12+** ([Download](https://www.postgresql.org/download/))
- **Node.js 16+** and npm ([Download](https://nodejs.org/))

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/yourusername/finance-project-jv.git
cd finance-project-jv
```

### Step 2: Database Setup

1. **Create PostgreSQL Database:**
   ```sql
   CREATE DATABASE finance_tracker;
   ```

2. **Configure Database Credentials:**

   **Option A: Using .env file (Recommended)**
   ```bash
   cd backend
   cp env.example .env
   ```
   
   Edit `.env` file with your database credentials:
   ```properties
   DB_HOST=localhost
   DB_PORT=5432
   DB_NAME=finance_tracker
   DB_USERNAME=your_username
   DB_PASSWORD=your_password
   ```

   **Option B: Using System Environment Variables**
   
   **Windows (PowerShell):**
   ```powershell
   $env:DB_HOST="localhost"
   $env:DB_PORT="5432"
   $env:DB_NAME="finance_tracker"
   $env:DB_USERNAME="your_username"
   $env:DB_PASSWORD="your_password"
   ```
   
   **Linux/Mac:**
   ```bash
   export DB_HOST=localhost
   export DB_PORT=5432
   export DB_NAME=finance_tracker
   export DB_USERNAME=your_username
   export DB_PASSWORD=your_password
   ```

### Step 3: Backend Setup

1. **Navigate to backend directory:**
   ```bash
   cd backend
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the Spring Boot application:**
   ```bash
   mvn spring-boot:run
   ```

   The backend API will be available at `http://localhost:8080`

### Step 4: Frontend Setup

1. **Navigate to frontend directory (in a new terminal):**
   ```bash
   cd frontend
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Start the development server:**
   ```bash
   npm run dev
   ```

   The frontend will be available at `http://localhost:5173`

### Step 5: Access the Application

Open your browser and navigate to:
```
http://localhost:5173
```

## 📚 CRUD Operations

### Categories

| Operation | Endpoint | Description |
|-----------|----------|-------------|
| **Create** | `POST /api/categories` | Create a new category |
| **Read** | `GET /api/categories` | Get all categories |
| **Read** | `GET /api/categories/{id}` | Get category by ID |
| **Update** | `PUT /api/categories/{id}` | Update category |
| **Delete** | `DELETE /api/categories/{id}` | Delete category |

**Request Body Example (Create/Update):**
```json
{
  "name": "Food & Dining",
  "description": "Restaurants, groceries, and food delivery"
}
```

### Expenses

| Operation | Endpoint | Description |
|-----------|----------|-------------|
| **Create** | `POST /api/expenses` | Create a new expense |
| **Read** | `GET /api/expenses` | Get all expenses |
| **Read** | `GET /api/expenses?categoryId={id}` | Get expenses by category |
| **Read** | `GET /api/expenses?startDate={date}&endDate={date}` | Get expenses by date range |
| **Read** | `GET /api/expenses/{id}` | Get expense by ID |
| **Update** | `PUT /api/expenses/{id}` | Update expense |
| **Delete** | `DELETE /api/expenses/{id}` | Delete expense |

**Request Body Example (Create/Update):**
```json
{
  "description": "Grocery shopping",
  "amount": 125.50,
  "categoryId": 1,
  "date": "2024-01-15"
}
```

### Budgets

| Operation | Endpoint | Description |
|-----------|----------|-------------|
| **Create** | `POST /api/budgets` | Create a new budget |
| **Read** | `GET /api/budgets` | Get all budgets |
| **Read** | `GET /api/budgets?categoryId={id}` | Get budgets by category |
| **Read** | `GET /api/budgets/{id}` | Get budget by ID |
| **Update** | `PUT /api/budgets/{id}` | Update budget |
| **Delete** | `DELETE /api/budgets/{id}` | Delete budget |

**Request Body Example (Create/Update):**
```json
{
  "amount": 500.00,
  "categoryId": 1,
  "startDate": "2024-01-01",
  "endDate": "2024-01-31"
}
```

### Analytics

| Operation | Endpoint | Description |
|-----------|----------|-------------|
| **Read** | `GET /api/analytics` | Get analytics (defaults to current month) |
| **Read** | `GET /api/analytics?startDate={date}&endDate={date}` | Get analytics for date range |

**Response Example:**
```json
{
  "totalExpenses": 1250.50,
  "totalBudget": 2000.00,
  "remainingBudget": 749.50,
  "expensesByCategory": [
    {
      "categoryName": "Food & Dining",
      "totalAmount": 800.00,
      "expenseCount": 12
    }
  ],
  "budgetsByCategory": [
    {
      "categoryName": "Food & Dining",
      "categoryId": 1,
      "budgetAmount": 1000.00,
      "expenseAmount": 800.00,
      "remainingBudget": 200.00
    }
  ],
  "monthlyExpenses": {
    "2024-01": 1250.50
  }
}
```

## 📁 Project Structure

```
finance-project-jv/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/financetracker/
│   │   │   │   ├── model/          # JPA entities (Category, Expense, Budget)
│   │   │   │   ├── repository/     # Data access layer (JPA repositories)
│   │   │   │   ├── service/        # Business logic layer
│   │   │   │   ├── controller/     # REST API controllers
│   │   │   │   ├── dto/            # Data transfer objects
│   │   │   │   └── config/         # Configuration (CORS, etc.)
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/                   # Unit tests
│   ├── pom.xml                     # Maven dependencies
│   ├── env.example                 # Environment variables template
│   └── README.md                   # Backend-specific documentation
│
├── frontend/
│   ├── src/
│   │   ├── views/                  # Vue page components
│   │   │   ├── Categories.vue
│   │   │   ├── Expenses.vue
│   │   │   ├── Budgets.vue
│   │   │   └── Reports.vue
│   │   ├── services/               # API service layer
│   │   │   └── api.js
│   │   ├── router/                 # Vue Router configuration
│   │   │   └── index.js
│   │   ├── App.vue                 # Root component
│   │   ├── main.js                 # Application entry point
│   │   └── style.css               # Global styles
│   ├── package.json                # npm dependencies
│   ├── vite.config.js             # Vite configuration
│   └── index.html                  # HTML template
│
├── docs/
│   └── images/                     # Screenshots and documentation images
│
├── .gitignore                      # Git ignore rules
└── README.md                       # This file
```

## 🎯 Usage Guide

### Getting Started

1. **Create Categories First**
   - Navigate to the Categories page
   - Click "Add Category"
   - Enter category name and description
   - Save the category

2. **Add Expenses**
   - Go to the Expenses page
   - Click "Add Expense"
   - Fill in description, amount, select category, and date
   - Save the expense

3. **Set Budgets**
   - Navigate to the Budgets page
   - Click "Add Budget"
   - Select category, enter amount, and set date range
   - Save the budget

4. **View Reports**
   - Go to the Reports page
   - Select date range (defaults to current month)
   - View analytics including:
     - Total expenses vs budgets
     - Remaining budget
     - Expenses by category
     - Monthly spending trends

### Features in Detail

#### Expense Tracking
- **Filter by Category**: Use the dropdown to filter expenses by category
- **View Totals**: See total expenses at the bottom of the expenses table
- **Date-based Filtering**: Filter expenses by date range via API

#### Budget Management
- **Active/Inactive Status**: Budgets show as active if current date falls within their date range
- **Category-specific**: Each budget is tied to a specific category
- **Date Range Validation**: Start date must be before end date

#### Analytics & Reports
- **Real-time Calculations**: Budgets and expenses are calculated based on selected date range
- **Category Breakdown**: See spending per category with counts and averages
- **Monthly Trends**: View spending patterns over time
- **Remaining Budget**: Automatically calculates remaining budget per category

## 🔒 Security Features

- **Environment Variables**: Database credentials stored in `.env` file (not committed to git)
- **Input Validation**: Server-side validation for all inputs
- **CORS Configuration**: Configured to allow requests from frontend only
- **SQL Injection Protection**: Using JPA/Hibernate parameterized queries

## 🧪 Testing

### Backend Testing
```bash
cd backend
mvn test
```

### Frontend Testing
```bash
cd frontend
npm run test
```

## 📝 Notes

- The database schema is automatically created by Hibernate on first run (`spring.jpa.hibernate.ddl-auto=update`)
- CORS is configured to allow requests from `http://localhost:5173`
- All dates are handled in ISO format (YYYY-MM-DD)
- The `.env` file is gitignored - never commit database credentials
- Budget calculations consider overlapping date ranges correctly

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👤 Author

Your Name - [GitHub](https://github.com/yourusername)

## 🙏 Acknowledgments

- Spring Boot community
- Vue.js team
- PostgreSQL community
- All open-source contributors

---

**Note**: Screenshots in the `docs/images/` directory should be added to showcase the application features. Replace the image paths with your actual screenshots.
