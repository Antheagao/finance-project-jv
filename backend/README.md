# Finance Tracker Backend

Spring Boot backend application for the Finance Tracker project.

## Environment Setup

### Option 1: Using .env file (Recommended)

1. Copy the example environment file:
   ```bash
   cp env.example .env
   ```

2. Edit `.env` file with your database credentials:
   ```properties
   DB_HOST=localhost
   DB_PORT=5432
   DB_NAME=finance_tracker
   DB_USERNAME=your_username
   DB_PASSWORD=your_password
   ```

3. The application will automatically load the `.env` file on startup.

### Option 2: Using System Environment Variables

Set the following environment variables in your system:

- `DB_HOST` (default: localhost)
- `DB_PORT` (default: 5432)
- `DB_NAME` (default: finance_tracker)
- `DB_USERNAME` (default: postgres)
- `DB_PASSWORD` (default: postgres)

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

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Security Notes

- **Never commit the `.env` file** to version control
- The `.env` file is already in `.gitignore`
- Use strong passwords for production databases
- Consider using a secrets management service for production deployments

