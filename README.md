# 🏥 ChronicTrack Backend API

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-REST_API-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Security](https://img.shields.io/badge/Spring_Security-JWT-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)](https://spring.io/projects/spring-security)
[![MongoDB](https://img.shields.io/badge/MongoDB-NoSQL_Document_Store-47A248?style=for-the-badge&logo=mongodb&logoColor=white)](https://www.mongodb.com/)
[![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)

**ChronicTrack** is a healthcare backend service built with **Java** and **Spring Boot** for longitudinal chronic condition management, clinical consultations, patient symptom logging, and automated treatment adherence alerts.

---

## 🌟 Core Capabilities

- **Role-Based JWT Authentication**: Stateless security layer (`JwtFilter`, `JwtUtil`, `SecurityConfig`, `CustomUserDetailsService`) protecting clinical endpoints across patient and physician workflows.
- **Clinical & Longitudinal Patient Tracking**: Dedicated domain modules for Patients, Doctors, Chronic Conditions, Medical Records, Consultations, Treatments, Appointments, and daily Symptom Logs.
- **Automated Health Alerts & Scheduled Notifications**: Background schedulers (`NotificationScheduler`, `ScheduledAlertSender`, `HealthAlertService`) with Gmail SMTP integration (`EmailService`) for medication and appointment reminders.
- **Reporting & Exports**: Dedicated `ReportController` and `ReminderExportService` for generating structured clinical summaries.
- **Centralized Exception Handling**: Unified `GlobalExceptionHandler` returning clean, predictable HTTP error payloads.

---

## 🏛️ Package Architecture

```text
ChronicTrackBackend/
└── src/
    ├── main/
    │   ├── java/com/chronicktrack/chronictrack/
    │   │   ├── config/                # Spring Security & CORS configuration
    │   │   ├── controller/            # 12 REST Controllers (Auth, Patient, Doctor, Alerts...)
    │   │   ├── dto/                   # AuthRequest, AuthResponse, RegisterRequest
    │   │   ├── entity/                # Domain models (Patient, Doctor, Treatment, SymptomLog...)
    │   │   ├── exception/             # GlobalExceptionHandler
    │   │   ├── notification/          # NotificationScheduler background jobs
    │   │   ├── repository/            # Spring Data MongoDB repositories
    │   │   ├── service/               # Business logic, HealthAlertService, EmailService
    │   │   ├── util/                  # JwtFilter & JwtUtil token providers
    │   │   └── ChronictrackApplication.java
    │   └── resources/
    │       └── application.properties # Environment-driven MongoDB & SMTP settings
    └── test/
        └── java/com/chronicktrack/chronictrack/
            └── ChronictrackApplicationTests.java
```

---

## 🔌 REST Controllers Overview

| Controller | Responsibility |
| :--- | :--- |
| `AuthController` | User registration, login, and JWT token issuance |
| `PatientController` | Patient demographics and clinical profile CRUD |
| `DoctorController` | Healthcare provider directory and assignments |
| `ChronicConditionController` | Chronic disease catalog and patient condition linking |
| `MedicalRecordController` | Longitudinal electronic medical records |
| `ConsultationController` | Physician consultation notes and follow-ups |
| `TreatmentController` | Prescribed medication regimens and dosages |
| `SymptomLogController` | Patient-reported symptom severity and daily tracking |
| `AppointmentController` | Clinical appointment scheduling and status management |
| `ReminderController` | Medication & appointment reminder schedules |
| `HealthAlertControler` | Threshold-based clinical health alerts |
| `ReportController` | Clinical summary reports and reminder exports |

---

## 🚀 Configuration & Execution

### Prerequisites
- **Java 17+**
- **Maven 3.9+**
- **MongoDB** (local instance or MongoDB Atlas cluster)

### Environment Variables
Configure the following environment variables before starting the service (no credentials are hardcoded in `application.properties`):

```bash
export MONGODB_URI="mongodb+srv://<user>:<password>@<cluster>.mongodb.net/chronictrack?retryWrites=true&w=majority"
export MAIL_USERNAME="your_email@gmail.com"
export MAIL_PASSWORD="your_gmail_app_password"
```

### Run
```bash
git clone https://github.com/jeyfreck/ChronicTrackBackend.git
cd ChronicTrackBackend
mvn spring-boot:run
```

The API listens on `http://localhost:8080`.

---

## 👤 Author

**Alexander Freckleton** ([@jeyfreck](https://github.com/jeyfreck))

## 📄 License

Licensed under the [MIT License](LICENSE).
