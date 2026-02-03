# Movie World API - MySQL Verification Guide

## Current Status

✅ **Configuration Complete:**
- Application is configured to use MySQL
- `pom.xml` includes MySQL connector dependency
- `application.properties` is set for MySQL connection
- Application compiles successfully

⚠️ **MySQL Not Running:**
- MySQL server is not currently running on localhost:3306
- You need to start MySQL before running the application

## Quick Start Verification

### Option 1: Using Docker (Recommended)

If you have Docker installed:

```bash
docker-compose up -d
```

This will start MySQL with:
- Database: `moviedb`
- Username: `root`
- Password: `rootpassword` (update `application.properties` if using this)

### Option 2: Local MySQL Installation

1. **Install MySQL:**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Or use: `choco install mysql` (Windows with Chocolatey)

2. **Start MySQL Service:**
   ```powershell
   # Windows
   net start MySQL80
   
   # Or check Services app
   ```

3. **Update Credentials** (if needed):
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.password=your_password
   ```

## Verification Steps

### Step 1: Check MySQL Connection

```powershell
.\verify-mysql-connection.ps1
```

This script will:
- ✅ Check if MySQL is running on port 3306
- ✅ Verify application configuration
- ✅ Compile the application
- ✅ Provide next steps

### Step 2: Start the Application

```bash
mvn spring-boot:run
```

**Expected Success Logs:**
```
HikariPool-1 - Start completed
HHH000204: Processing PersistenceUnitInfo
Initialized JPA EntityManagerFactory
Started MovieWorldApiApplication
```

**If Connection Fails:**
- Check MySQL is running: `Test-NetConnection localhost -Port 3306`
- Verify credentials in `application.properties`
- Check MySQL logs for errors

### Step 3: Verify Table Creation

The application will automatically:
- Create the `moviedb` database (if it doesn't exist)
- Create the `movies` table with schema:
  - `id` (BIGINT, AUTO_INCREMENT, PRIMARY KEY)
  - `title` (VARCHAR(255))
  - `release_year` (INTEGER)
  - `rating` (DOUBLE)

**Check in MySQL:**
```sql
USE moviedb;
SHOW TABLES;
DESCRIBE movies;
```

### Step 4: Test CRUD Operations

Run the automated test:
```powershell
.\test-crud-operations.ps1
```

This will test:
1. ✅ **CREATE** - Add a new movie
2. ✅ **READ ALL** - Get all movies
3. ✅ **READ BY ID** - Get a specific movie
4. ✅ **UPDATE** - Update a movie
5. ✅ **DELETE** - Delete a movie
6. ✅ **VERIFY** - Confirm deletion

## Manual Testing

### Using PowerShell

**Create Movie:**
```powershell
$body = @{title="Inception"; releaseYear=2010; rating=8.8} | ConvertTo-Json
Invoke-RestMethod -Uri "http://localhost:8080/api/movies" -Method Post -Body $body -ContentType "application/json"
```

**Get All Movies:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/movies" -Method Get
```

**Get Movie by ID:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/movies/1" -Method Get
```

**Update Movie:**
```powershell
$body = @{title="Inception"; releaseYear=2010; rating=9.0} | ConvertTo-Json
Invoke-RestMethod -Uri "http://localhost:8080/api/movies/1" -Method Put -Body $body -ContentType "application/json"
```

**Delete Movie:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/movies/1" -Method Delete
```

## Troubleshooting

### Connection Refused
- **Error:** `Communications link failure`
- **Solution:** Start MySQL server or check if it's running on port 3306

### Authentication Failed
- **Error:** `Access denied for user 'root'@'localhost'`
- **Solution:** Update password in `application.properties`

### Database Doesn't Exist
- **Error:** `Unknown database 'moviedb'`
- **Solution:** The app should auto-create it, but you can manually create:
  ```sql
  CREATE DATABASE moviedb;
  ```

### Table Creation Issues
- Check `spring.jpa.hibernate.ddl-auto=update` is set
- Verify MySQL user has CREATE privileges
- Check application logs for Hibernate errors

## Expected Database Schema

```sql
CREATE TABLE movies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    release_year INTEGER NOT NULL,
    rating DOUBLE NOT NULL
);
```

## Success Indicators

✅ Application starts without errors
✅ Logs show "HikariPool-1 - Start completed"
✅ Logs show "Initialized JPA EntityManagerFactory"
✅ Can create movies via POST request
✅ Can retrieve movies via GET request
✅ Can update movies via PUT request
✅ Can delete movies via DELETE request
✅ Database persists data between restarts

## Next Steps

Once verified:
1. ✅ MySQL connection works
2. ✅ Tables are created automatically
3. ✅ CRUD operations function correctly
4. ✅ Data persists in MySQL database

The application is ready for use! 🎬
