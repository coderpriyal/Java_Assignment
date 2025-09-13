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

| HTTP Method | Endpoint                       | Description                     |
| ----------- | ------------------------------ | ------------------------------- |
| POST        | `/employees`                   | Add a new employee              |
| GET         | `/employees`                   | Get all employees               |
| GET         | `/employees/{id}`              | Get employee by ID              |
| PUT         | `/employees/{id}`              | Update an employee              |
| DELETE      | `/employees/{id}`              | Delete an employee              |
| GET         | `/employees/department/{dept}` | Get employees by department     |
| GET         | `/employees/salary/{min}`      | Get employees with salary > min |
| GET         | `/employees/search/{name}`     | Search employees by name        |
| GET         | `/employees/emails`            | Get list of employee emails     |
| GET         | `/employees/average-salary`    | Get average salary of employees |



Screenshots


<img width="1777" height="710" alt="image" src="https://github.com/user-attachments/assets/b3951be2-49f4-41c5-84a8-a8d8fb2df7a6" />

a) Adding an Employee

<img width="1272" height="211" alt="image" src="https://github.com/user-attachments/assets/1e78c653-3f83-45e7-a3aa-8f5cb73b992a" />

<img width="1316" height="122" alt="image" src="https://github.com/user-attachments/assets/317cdbe9-6d82-4f61-b737-b83632f3f1e2" />

b) Getting Employee By department

<img width="1372" height="107" alt="image" src="https://github.com/user-attachments/assets/41759667-9eb0-4164-909b-812aacaab950" />

c) Getting Average Salary

<img width="661" height="82" alt="image" src="https://github.com/user-attachments/assets/6cf3245f-05cb-43f4-b839-2c3432b69718" />

d) Getting Emails

<img width="621" height="80" alt="image" src="https://github.com/user-attachments/assets/143a5dda-7892-408a-a759-527897923113" />





