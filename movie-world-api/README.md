# Movie World API

A Java Spring Boot REST API for CRUD operations on movies.

## Movie Fields

| Field        | Type    | Description                    |
|-------------|---------|--------------------------------|
| id          | Long    | Auto-generated unique ID       |
| title       | String  | Movie title                    |
| releaseYear | Integer | Year of release (1800–2100)    |
| rating      | Double  | Rating from 0 to 10            |

## Endpoints

| Method | Endpoint          | Description        |
|--------|-------------------|--------------------|
| GET    | /api/movies       | List all movies    |
| GET    | /api/movies/{id}  | Get movie by ID    |
| POST   | /api/movies       | Create a movie     |
| PUT    | /api/movies/{id}  | Update a movie     |
| DELETE | /api/movies/{id}  | Delete a movie     |

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher installed and running on localhost
- Maven 3.6+ (or use Maven Wrapper)

## Database Setup

1. **Install MySQL** (if not already installed):
   - Download from [MySQL Downloads](https://dev.mysql.com/downloads/mysql/)
   - Or use a package manager: `brew install mysql` (macOS), `apt-get install mysql-server` (Linux)

2. **Start MySQL Server**:
   ```bash
   # Windows (if installed as service, it should be running automatically)
   # Or start manually from Services
   
   # macOS/Linux
   sudo systemctl start mysql
   # or
   brew services start mysql
   ```

3. **Create Database** (optional - the application will create it automatically):
   ```sql
   CREATE DATABASE moviedb;
   ```

4. **Update Database Credentials** (if needed):
   - Edit `src/main/resources/application.properties`
   - Update `spring.datasource.username` and `spring.datasource.password` if your MySQL root password is not empty

## Run the Application

```bash
cd movie-world-api
./mvnw spring-boot:run
```

On Windows:

```bash
cd movie-world-api
mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080`.

## Running Tests

```bash
mvn test
```

On Windows (if Maven is not on `PATH`, use the full path to `mvn.cmd` or run from your IDE).

## Verifying MySQL Connection and CRUD Operations

### Step 1: Verify MySQL is Running

Run the verification script:
```powershell
.\verify-mysql-connection.ps1
```

Or manually check:
```powershell
Test-NetConnection -ComputerName localhost -Port 3306
```

### Step 2: Start the Application

```bash
mvn spring-boot:run
```

Watch for these log messages indicating successful connection:
- `HikariPool-1 - Start completed`
- `Initialized JPA EntityManagerFactory`
- `Started MovieWorldApiApplication`

### Step 3: Test CRUD Operations

Run the automated test script:
```powershell
.\test-crud-operations.ps1
```

Or test manually using curl:

**CREATE:**
```bash
curl -X POST http://localhost:8080/api/movies \
  -H "Content-Type: application/json" \
  -d '{"title":"Inception","releaseYear":2010,"rating":8.8}'
```

**READ ALL:**
```bash
curl http://localhost:8080/api/movies
```

**READ BY ID:**
```bash
curl http://localhost:8080/api/movies/1
```

**UPDATE:**
```bash
curl -X PUT http://localhost:8080/api/movies/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Inception","releaseYear":2010,"rating":9.0}'
```

**DELETE:**
```bash
curl -X DELETE http://localhost:8080/api/movies/1
```

### Step 4: Verify Database Tables

Connect to MySQL and check:
```sql
USE moviedb;
SHOW TABLES;
SELECT * FROM movies;
```

## Example Requests

**Create a movie (POST /api/movies):**
```json
{
  "title": "Inception",
  "releaseYear": 2010,
  "rating": 8.8
}
```

**Update a movie (PUT /api/movies/1):**
```json
{
  "title": "Inception",
  "releaseYear": 2010,
  "rating": 9.0
}
```

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- MySQL 8.0+
- Bean Validation
