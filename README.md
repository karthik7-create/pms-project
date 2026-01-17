# PMS Project – Backend

Patient Management System (PMS) backend built using **Spring Boot**, **Spring Data JPA**, and **MySQL**.  
This project exposes REST APIs to manage patient records and demonstrates a real-world backend architecture.

---

## 🛠 Tech Stack

- Java 25
- Spring Boot 4.x
- Spring Data JPA (Hibernate)
- MySQL 8+
- Maven
- Apache Tomcat (embedded)
- Git & GitHub

---

## 📂 Project Structure

pms-project
└── pms-backend
└── Pms
├── src
│ ├── main
│ │ ├── java
│ │ │ └── com.example.Pms
│ │ │ ├── controller
│ │ │ ├── service
│ │ │ ├── repository
│ │ │ ├── model
│ │ │ └── PmsApplication.java
│ │ └── resources
│ │ └── application.properties
│ └── test
├── pom.xml
├── mvnw / mvnw.cmd
└── .gitignore

📌 API Endpoints
➕ Create Patient
POST /patients

➕ Bulk Insert Patients
POST /patients/bulk

📄 Get All Patients
GET /patients

🔍 Search by Name
GET /patients/search?name=John

🔍 Search by Disease
GET /patients/search?disease=Fever

✏️ Update Patient (by ID)
PUT /patients/{id}

❌ Delete Patient
DELETE /patients/{id}

Author

Karthik
Instrumentation Engineering Student
Backend Developer (Spring Boot+mysql+JPA)
