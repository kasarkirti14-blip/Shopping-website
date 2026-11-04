# 🛒 Shopping Website

A full-stack e-commerce web application built using **Spring Boot**, **React (Vite)**, and **PostgreSQL**. The application allows users to browse products, manage their shopping cart, and place orders through a simple and responsive interface.

---

## 🚀 Features

- 👤 User Registration & Login
- 🛍️ Browse Products
- 🔍 Search Products
- 🛒 Add to Cart
- ➕ Update Cart Quantity
- ❌ Remove Items from Cart
- 📦 Place Orders
- 💾 PostgreSQL Database Integration
- 🌐 RESTful APIs
- 📱 Responsive User Interface

---

## 🛠️ Tech Stack

### Backend
- Java 21 / 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Maven

### Frontend
- React (Vite)
- HTML5
- CSS3
- JavaScript
- Axios

### Database
- PostgreSQL

### Tools
- Git
- GitHub
- IntelliJ IDEA
- VS Code
- Postman

---

## 📂 Project Structure

Shopping-Website/
│
├── backend/
│ ├── controller/
│ ├── service/
│ ├── repository/
│ ├── entity/
│ └── config/
│
├── frontend/
│ ├── src/
│ ├── components/
│ ├── pages/
│ └── assets/
│
└── README.md

---

## 📸 Screenshots

> Add screenshots of:
- Home Page
- <img width="1897" height="968" alt="image" src="https://github.com/user-attachments/assets/a570f57f-9966-4a3a-a030-09d066ee8336" />
- Order Management
- <img width="1900" height="942" alt="image" src="https://github.com/user-attachments/assets/71878d6d-9145-412a-b3da-99f7a69fc8a7" />
- Product Details
- <img width="1898" height="823" alt="image" src="https://github.com/user-attachments/assets/6f6281c8-6be3-442f-85c8-c7809541aafa" />
- Shopping Cart
- <img width="1497" height="593" alt="image" src="https://github.com/user-attachments/assets/f9623cb0-ec34-4999-92b2-527cf896bf4d" />
- Add product
- <img width="1897" height="971" alt="image" src="https://github.com/user-attachments/assets/341cd5c7-f744-43ff-a2b2-096d87ac370a" />


---

## ⚙️ Installation
### Prerequisites
Before running the application, make sure you have:
* **Java 17 / 21** or higher installed
* **Maven** installed
* **PostgreSQL** database setup
* **Docker Desktop** (optional, for running via Docker)

### Clone Repository

```bash
git clone https://github.com/kasarkirti14-blip/shopping-website.git
```

### Backend

```bash
cd backend
mvn spring-boot:run
```

### Frontend

```bash
cd frontend
npm install
npm run dev
```

---

## 🗄️ Database Configuration

spring.application.name=Springecom1


spring.datasource.url=jdbc:postgresql://localhost:5432/telusko
spring.datasource.username=postgres
spring.datasource.password=admin1234
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.datasource.hikari.auto-commit=false

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/products | Get All Products |
| GET | /api/products/{id} | Get Product By ID |
| POST | /api/products | Add Product |
| PUT | /api/products/{id} | Update Product |
| DELETE | /api/products/{id} | Delete Product |

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Building REST APIs using Spring Boot
- Database integration with PostgreSQL
- React component-based development
- CRUD operations
- Full-stack application development
- Git and GitHub version control

---

## 🔮 Future Enhancements

- JWT Authentication
- Spring Security
- Payment Gateway Integration
- Order History
- Admin Dashboard
- Product Reviews
- Wishlist Feature
- Email Notifications

---

## 👨‍💻 Author

**Kirti Kasar**

- LinkedIn: https://www.linkedin.com/in/kirti-kasar-bb7525291/
- GitHub: git clone https://github.com/kasarkirti14-blip/shopping-website.git

---

