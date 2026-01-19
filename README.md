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

🏥 Patient Management System – Frontend

A modern, user-friendly frontend for the Patient Management System (PMS) designed to provide patients with a smooth, calming, and intuitive experience.
This frontend is built using pure HTML, CSS, and JavaScript and integrates seamlessly with a Spring Boot + MySQL backend.

📌 Project Overview

The PMS Frontend allows patients to:

Understand the system through a clean Home page

View health insights and statistics on a Dashboard

Learn about common diseases and treatments

Explore doctors, their specialties, experience, and hospitals

Register themselves as a patient via a secure form

Book appointments easily

Receive motivational support and reassurance

The UI is designed with hospital-grade aesthetics to make patients feel comfortable, confident, and supported.

🛠️ Tech Stack

HTML5 – Semantic and accessible markup

CSS3 – Advanced styling with:

Glassmorphism

Gradients

Animations & transitions

Flexbox & Grid layouts

JavaScript (ES6) –

DOM manipulation

Fetch API integration

Form validation

Dashboard animations & charts

Chart.js – Animated data visualization

No frontend frameworks are used — everything is built from scratch.

📂 Project Structure
pms-frontend/
├── index.html            # Home page
├── dashboard.html        # Dashboard with stats & charts
├── diseases.html         # Disease awareness & care
├── doctors.html          # Doctor details & booking
├── add-patient.html      # Patient registration form
├── success.html          # Registration success page
├── credits.html          # Motivation & credits
├── css/
│   └── style.css         # Global styles
└── js/
    └── app.js            # JS logic, animations, API calls

🔗 Backend Integration

The frontend connects to a Spring Boot backend running at:

http://localhost:8081

Example API Used

POST /patients → Register a new patient

GET /patients → Fetch all patients (backend verified working)

All data sent from the frontend exactly matches backend fields:

{
  "name": "John Doe",
  "age": 35,
  "gender": "Male",
  "disease": "Diabetes",
  "phone": "9876543210"
}

✨ Key Features
🏠 Home Page

Hero section with trust-building messaging

Clean navigation and calming visuals

📊 Dashboard

Animated counters

Doughnut chart showing common diseases

Responsive and visually balanced layout

🦠 Diseases Page

Modern disease cards

Icons, animations, and informative content

Focus on awareness and prevention

👨‍⚕️ Doctors Page

Doctor profiles with:

Specialization

Experience

Hospital location

“Book Appointment” flow

📝 Add Patient

User-friendly registration form

Client-side validation

Direct backend integration

Successful submission confirmation

🌈 Design Philosophy

Patient-first UX

Calm color palette (blue, teal, white)

Smooth animations

Fully responsive

▶️ How to Run

Ensure backend is running on port 8081

Open index.html in a browser
(or use Live Server in VS Code for best experience)

Navigate through pages and register a patient

🚀 Future Enhancements

Authentication & role-based access

Appointment scheduling system

Doctor availability calendar

Backend-driven dashboard data

Deployment (Netlify / GitHub Pages)
