# Maternal Health Monitoring System

A real-time prenatal health monitoring platform built for high-risk and remote pregnancies. Combines a wearable ESP32 IoT device, an Android mobile app, a Spring Boot REST backend, and a live doctor web portal into a single connected system.

---

## Overview

This project addresses a genuine gap in prenatal care: the lack of continuous, remote monitoring for pregnant patients between clinic visits. The system streams biometric data from a wearable sensor to both the patient's phone and the attending doctor's dashboard, with automatic emergency detection and AI-assisted nutrition guidance.

Built as a Final Year B.E. Project — Computer Science & Engineering, Dhanalakshmi Srinivasan College of Engineering and Technology.

---

## What It Does

**For the Patient (Android App)**
- Registers with a unique Patient ID and logs in securely
- Views live vitals synced from the wearable device
- Sets medicine reminders with push notification alerts
- Scans food by barcode or name to receive AI-generated nutritional analysis tailored for pregnancy
- Triggers an SOS alert that broadcasts GPS location to the doctor
- Requests and joins video consultations with the assigned doctor

**For the Doctor (Web Portal)**
- Monitors all registered patients from a single sidebar dashboard
- Views live heart rate, SpO₂, and temperature with animated Chart.js graphs
- Receives emergency alerts (audio + visual) when fall detection fires or vitals cross thresholds
- Schedules appointments and sends notifications directly from the portal
- Initiates or accepts Jit.si video calls with patients
- Gets a Google Maps link with the patient's live GPS coordinates during emergencies

**IoT Wearable (ESP32)**
- Reads heart rate and SpO₂ via MAX30102, body temperature via DS18B20/MLX90614
- Detects falls using accelerometer threshold logic and flags `isFallDetected: true`
- Counts steps and streams all data via HTTP POST over Wi-Fi

---

## System Architecture

```
ESP32 Wearable
      │  HTTP POST
      ▼
Spring Boot REST API  ──── MySQL (maternal_health_db)
      │                         │
      ├── Android Mobile App    └── Google Gemini AI (nutrition analysis)
      │
      └── Doctor Web Portal ── Jit.si (video calls)
```

**Backend controllers:** HealthData, Appointment, Nutrition, Notification, Location  
**AI:** Google Gemini API for nutrition, HRV-based stress classification, BP estimation via regression

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 21, Spring Boot 4.0.1, Spring Data JPA |
| Database | MySQL 8.0 (Hibernate, auto DDL) |
| AI | Google Gemini API (`google-genai 1.0.0`) |
| IoT | ESP32, MAX30102, DS18B20/MLX90614, Accelerometer |
| Mobile | Android (Java/Kotlin) |
| Doctor Portal | HTML5, CSS3, Vanilla JS, Chart.js, Font Awesome |
| Video | Jit.si Meet External API |
| Build | Apache Maven, Lombok |

---

## Project Structure

```
maternal-health-tracker/
├── src/main/java/com/example/demo/
│   ├── config/CorsConfig.java
│   ├── controller/
│   │   ├── HealthDataController.java
│   │   ├── AppointmentController.java
│   │   ├── NutritionController.java
│   │   ├── NotificationController.java
│   │   └── LocationController.java
│   ├── model/
│   │   ├── HealthMetrics.java
│   │   ├── Appointment.java
│   │   ├── MedicineReminder.java
│   │   ├── Notification.java
│   │   ├── NutritionData.java
│   │   └── PatientLocation.java
│   ├── repository/
│   ├── service/
│   │   ├── HealthService.java
│   │   ├── NutritionService.java
│   │   └── NotificationService.java
│   └── dto/HealthDataRequest.java
├── src/main/resources/application.properties
└── Doctor_Portal/Hospital.html
```

---

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+
- MySQL 8.0
- Android Studio (mobile app)
- Arduino IDE or PlatformIO (ESP32 firmware)

### 1. Create the database

```sql
CREATE DATABASE maternal_health_db;
```

### 2. Configure the backend

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/maternal_health_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> Do not commit real credentials. Use environment variables in any deployed environment.

### 3. Run the backend

```bash
./mvnw spring-boot:run
```

API runs at `http://localhost:8080`.

### 4. Open the Doctor Portal

Open `Doctor_Portal/Hospital.html` in a browser and set the server IP:

```javascript
const IP = "YOUR_SERVER_IP"; // e.g., 192.168.1.12
```

### 5. Flash the ESP32

Set your Wi-Fi credentials and server IP in the firmware, then flash. The device sends data to:

```
POST http://<SERVER_IP>:8080/api/health/update
```

---

## API Reference

### Patients

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/health/register?name={name}` | Register patient, returns Patient ID |
| `POST` | `/api/health/login?name={name}&patientId={id}` | Validate patient credentials |
| `GET` | `/api/health/all-patients` | List all patients (doctor portal) |

### Health Data

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/health/update` | Submit vitals from ESP32 or app |
| `GET` | `/api/health/latest/{patientId}` | Fetch latest record for a patient |

### Appointments

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/health/appointments/add` | Create appointment |
| `GET` | `/api/health/appointments/{patientId}` | Fetch patient's latest appointment |

### Medicine Reminders

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/health/reminders/add` | Add reminder |
| `GET` | `/api/health/reminders/{patientId}` | Fetch all reminders for patient |

### Nutrition (AI)

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/health/recognize-food-text` | Analyze food item via Gemini AI |

### Notifications & Location

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/health/notifications/latest` | Fetch unread alerts |
| `POST` | `/api/health/location/update` | Update GPS coordinates during emergency |

---

## Security Notes

This project is in an academic/development state. Before any real-world deployment:

- Replace `allowedOrigins("*")` in `CorsConfig.java` with specific domains
- Migrate from name+ID authentication to JWT or OAuth2
- Move database credentials to environment variables or a secrets manager
- Add HTTPS/TLS to all endpoints

---

## Author

**RAJKUMAR R**  
B.E. Computer Science and Engineering  
Dhanalakshmi Srinivasan College of Engineering and Technology  
[rajkumarramar37@gmail.com](mailto:rajkumarramar37@gmail.com) · [LinkedIn](https://www.linkedin.com/in/rajzz03)
