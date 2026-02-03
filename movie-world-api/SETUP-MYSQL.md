# MySQL Setup Guide for MovieWorld API

This guide will help you set up MySQL for the MovieWorld Spring Boot application.

## Option 1: Using Docker (Recommended - Easiest)

### Step 1: Install Docker Desktop

1. Download Docker Desktop for Windows from: https://www.docker.com/products/docker-desktop/
2. Run the installer and follow the setup wizard
3. Restart your computer if prompted
4. Launch Docker Desktop and wait for it to start (whale icon in system tray)

### Step 2: Start MySQL Container

Open PowerShell in the `movie-world-api` directory and run:

```powershell
docker-compose up -d mysql
```

This will:
- Download MySQL 8.0 image (first time only)
- Start MySQL container on port 3306
- Create database `moviedb`
- Set up user `movieuser` with password `moviepass`
- Set root password to `rootpassword`

### Step 3: Verify MySQL is Running

```powershell
docker ps
```

You should see a container named `movie-world-mysql` running.

### Step 4: Start the Application

```powershell
.\start-app-with-mysql.ps1
```

Or manually:

```powershell
$env:JAVA_HOME="c:\Users\yuktaa\Desktop\cursur\.tools\jdk-17\jdk-17.0.17+10"
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
.\mvnw.cmd spring-boot:run
```

## Option 2: Install MySQL Locally

### Step 1: Download MySQL

1. Download MySQL Community Server from: https://dev.mysql.com/downloads/mysql/
2. Choose "Windows (x86, 64-bit), ZIP Archive" or use the MySQL Installer

### Step 2: Install and Configure

1. Extract MySQL to a folder (e.g., `C:\mysql`)
2. Create `my.ini` configuration file:
   ```ini
   [mysqld]
   port=3306
   datadir=C:/mysql/data
   ```
3. Initialize MySQL:
   ```powershell
   cd C:\mysql\bin
   .\mysqld --initialize-insecure --datadir=C:/mysql/data
   ```
4. Start MySQL:
   ```powershell
   .\mysqld --console
   ```

### Step 3: Create Database and User

In a new PowerShell window:

```powershell
cd C:\mysql\bin
.\mysql -u root
```

Then run:
```sql
CREATE DATABASE moviedb;
CREATE USER 'movieuser'@'localhost' IDENTIFIED BY 'moviepass';
GRANT ALL PRIVILEGES ON moviedb.* TO 'movieuser'@'localhost';
ALTER USER 'root'@'localhost' IDENTIFIED BY 'rootpassword';
FLUSH PRIVILEGES;
EXIT;
```

### Step 4: Start the Application

```powershell
cd c:\Users\yuktaa\Desktop\cursur\movie-world-api
$env:JAVA_HOME="c:\Users\yuktaa\Desktop\cursur\.tools\jdk-17\jdk-17.0.17+10"
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
.\mvnw.cmd spring-boot:run
```

## Verification Steps

Once the application starts, you should see:

1. **Successful MySQL Connection**:
   ```
   HikariPool-1 - Start completed
   ```

2. **JPA/Hibernate Table Creation**:
   ```
   Hibernate: create table movies (...)
   ```

3. **Application Started**:
   ```
   Started MovieWorldApiApplication in X.XXX seconds
   ```

4. **No Schema Errors**: Check logs for any Hibernate/JPA errors

## Database Configuration

The application uses these default settings (configurable via environment variables):

- **Host**: localhost
- **Port**: 3306
- **Database**: moviedb
- **Username**: root (or movieuser)
- **Password**: rootpassword (or moviepass)

You can override these using environment variables:
```powershell
$env:MYSQL_HOST="localhost"
$env:MYSQL_PORT="3306"
$env:MYSQL_DB="moviedb"
$env:MYSQL_USER="root"
$env:MYSQL_PASSWORD="rootpassword"
```

## Troubleshooting

### Port 3306 Already in Use
If MySQL port is already in use:
```powershell
# Find process using port 3306
netstat -ano | findstr :3306
# Stop the process or change MySQL port in docker-compose.yml
```

### Connection Refused
- Ensure MySQL is running: `docker ps` or check MySQL service
- Verify port 3306 is accessible: `Test-NetConnection localhost -Port 3306`
- Check firewall settings

### Authentication Failed
- Verify username/password match your MySQL setup
- For Docker: root password is `rootpassword`
- Check `application.properties` or environment variables

## Stopping MySQL (Docker)

```powershell
docker-compose down
```

To remove data volumes:
```powershell
docker-compose down -v
```
