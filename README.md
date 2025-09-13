# Employee Management System (EMS)

A Spring Boot-based Employee Management System (EMS) with PostgreSQL, implementing CRUD operations and custom JPQL queries.

## Project Description

This EMS project allows you to manage employees in a company.  
Features include:

- Add, update, delete, and fetch employees
- Search employees by department, salary, and partial name
- Fetch all employee emails
- Calculate average salary of employees
- Follows layered architecture (Entity → Repository → Service → Controller)

---

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 3.5.5
- **Database:** PostgreSQL
- **Build Tool:** Gradle
- **Validation:** Jakarta Validation API

API Endpoints
HTTP Method	Endpoint	Description
POST	/employees	Add a new employee
GET	/employees	Get all employees
GET	/employees/{id}	Get employee by ID
PUT	/employees/{id}	Update an employee
DELETE	/employees/{id}	Delete an employee
GET	/employees/department/{dept}	Get employees by department
GET	/employees/salary/{min}	Get employees with salary > min
GET	/employees/search/{name}	Search employees by name
GET	/employees/emails	Get list of employee emails
GET	/employees/average-salary	Get average salary of employees



