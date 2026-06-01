-- ==========================================
-- 🚀 Startup SQL Setup Script
-- Creates database + user if they don't exist
-- ==========================================

-- 1️⃣ Create the database if missing
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = N'EmployeeBankDB')
    BEGIN
        PRINT '⚙️ Creating new database: EmployeeBankDB...';
        CREATE DATABASE EmployeeBankDB;
    END
ELSE
    BEGIN
        PRINT '✅ Database already exists: EmployeeBankDB';
    END
GO

-- 2️⃣ Create login for SQL Server Authentication
IF NOT EXISTS (SELECT name FROM master.sys.server_principals WHERE name = N'employee_user')
    BEGIN
        PRINT '⚙️ Creating SQL Login: employee_user...';
        CREATE LOGIN employee_user WITH PASSWORD = 'employee@123';
    END
ELSE
    BEGIN
        PRINT '✅ Login already exists: employee_user';
    END
GO

-- 3️⃣ Switch to target database
USE EmployeeBankDB;
GO

-- 4️⃣ Create user inside the database
IF NOT EXISTS (SELECT name FROM sys.database_principals WHERE name = N'employee_user')
    BEGIN
        PRINT '⚙️ Creating database user: employee_user...';
        CREATE USER employee_user FOR LOGIN employee_user;
        ALTER ROLE db_owner ADD MEMBER employee_user;
    END
ELSE
    BEGIN
        PRINT '✅ Database user already exists: employee_user';
    END
GO
