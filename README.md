# Employee Banking Management System (EBMS)

A simple Spring Boot + Thymeleaf + SQL Server project that implements the features from your plan/proposal/design.

## Prereqs
- JDK 17
- IntelliJ IDEA
- SQL Server (SSMS)
- Maven (or use IntelliJ's bundled Maven)

## Quick Start
1) In SSMS, create DB (once):
   - Open `ebms.sql` and run it to create `EmployeeBankDB` (or create manually).

2) Open this folder in IntelliJ.
3) Update `src/main/resources/application.properties` with your SQL Server username/password if needed.
4) Run the app:
   - Maven panel → Lifecycle → `clean` then `install`
   - Run `EmployeeBankingSystemApplication`
5) Login:
   - Username: `employee`
   - Password: `password`

## Modules
- Dashboard: totals for customers/accounts/loans/fraud
- Customers: add/delete customers
- Accounts: open/modify/close
- Loans: apply, change status
- Cards: apply, lock, replace
- Fraud: report, resolve

> Notes:
> - Authentication uses in-memory user for simplicity. Swap to DB users later if desired.
> - Entities create tables automatically (`spring.jpa.hibernate.ddl-auto=update`).
