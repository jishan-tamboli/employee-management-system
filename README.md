#  Employee Management System

## 📌 Description

A Spring Boot REST API application to manage employees with full CRUD operations and department-based search.

---

## 🛠 Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Lombok
* Postman

---

## 📂 Features

* Add Employee
* View All Employees
* View Employee by ID
* Update Employee
* Delete Employee
* Search Employees by Department

---

## 🧱 Employee Fields

* id
* name
* email
* department

---

## 🌐 API Endpoints

### 🔹 1. Add Employee

**POST** `/api/employees`

#### Request Body:

```json
{
  "name": "Jishan",
  "email": "jishan@gmail.com",
  "department": "IT"
}
```

#### Response:

```json
{
  "id": 1,
  "name": "Jishan",
  "email": "jishan@gmail.com",
  "department": "IT"
}
```

---

### 🔹 2. Get All Employees

**GET** `/api/employees`

#### Response:

```json
[
  {
    "id": 1,
    "name": "Jishan",
    "email": "jishan@gmail.com",
    "department": "IT"
  }
]
```

---

### 🔹 3. Get Employee By ID

**GET** `/api/employees/{id}`

Example:

```
/api/employees/1
```

---

### 🔹 4. Update Employee

**PUT** `/api/employees/{id}`

#### Request Body:

```json
{
  "name": "Updated Name",
  "email": "updated@gmail.com",
  "department": "HR"
}
```

---

### 🔹 5. Delete Employee

**DELETE** `/api/employees/{id}`

---

### 🔹 6. Search by Department

**GET** `/api/employees/search?department=IT`

---

## ⚙️ Steps to Run

### 1. Clone repo

```
git clone https://github.com/jishan-tamboli/employee-management-system.git
```

### 2. Create database

```
CREATE DATABASE employee_db;
```

### 3. Configure `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### 4. Run project

```
mvn spring-boot:run
```

---

## 🧪 Testing

Import the Postman collection file:

```
Task.postman_collection.json
```

---

## ⚠️ Notes

* Validation used: `@Valid`, `@Email`
* Exception handling: `@ControllerAdvice`

---

## 👨‍💻 Author

Jishan Tamboli
