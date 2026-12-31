# 🏥 Patient Card Management System

## About the Project

The **Patient Card Management System** is a web-based application developed to simplify patient registration, digital patient card generation, and medical appointment scheduling.

The system allows patients to register by providing their personal information, select a medical specialty, and choose their preferred appointment date. After registration, the system automatically assigns an available appointment time and generates a unique patient card number.

Patients can log in again whenever they need to view their patient cards and appointment information. The system also provides a receptionist login to view scheduled appointments.

## Features

- **Patient Registration:** Register new patients and save their personal information.
- **Digital Patient Card:** Automatically generate a unique patient card number.
- **Medical Specialty Selection:** Choose from available medical specialties.
- **Appointment Scheduling:** Select an appointment date and receive an automatically assigned available time.
- **Patient Login:** Log in using the patient card number and registered phone number.
- **Patient Card Access:** View patient information and appointment details after login.
- **Receptionist Login:** Allow receptionists to access the appointment list.
- **Appointment Management:** Display scheduled appointments in date and time order.

## Technologies Used

- **Java:** Backend programming.
- **Java Servlets:** Handle HTTP requests and application logic.
- **HTML:** Structure the web pages and registration forms.
- **CSS:** Style the user interface.
- **MySQL:** Store patient and appointment information.
- **JDBC:** Connect Java applications to the MySQL database.
- **Apache Maven:** Manage project dependencies and build the application.
- **Apache Tomcat:** Run the web application.

## System Workflow

1. A new patient opens the application.
2. The patient completes the registration form.
3. The patient selects a medical specialty and appointment date.
4. The backend validates the submitted information.
5. The system checks available appointment times.
6. Patient and appointment information are saved in MySQL.
7. A unique patient card number is generated.
8. The patient views their digital card and appointment details.
9. The patient can log in again to access their information.
10. The receptionist can log in to view scheduled appointments.

## Database Structure

The application uses a MySQL database named `patientcard`.

It contains three main tables:

- **users:** Stores receptionist login information.
- **patients:** Stores patient personal information.
- **appointments:** Stores appointment details and connects appointments to patients through a foreign key.

## Project Structure

```text
Patient-Card/
│
├── database/
│   └── schema.sql
│
├── src/
│   └── main/
│       ├── java/
│       │   └── app/
│       │       ├── CardServlet.java
│       │       ├── DBUtil.java
│       │       ├── ListServlet.java
│       │       ├── LoginServlet.java
│       │       ├── LogoutServlet.java
│       │       ├── PatientDao.java
│       │       └── RegisterServlet.java
│       │
│       └── webapp/
│           ├── index.html
│           ├── login.html
│           ├── register.html
│           └── style.css
│
├── pom.xml
└── README.md
```

## Installation and Setup

### Requirements

- JDK 17 or later
- Apache Tomcat 10.1
- MySQL Server
- Apache Maven
- An IDE such as NetBeans

### Setup Steps

**1. Clone the repository**

```bash
git clone https://github.com/fenumule/Patient-Card.git
```

**2. Create the database**

Open MySQL Workbench and execute the SQL script:

```text
database/schema.sql
```

**3. Configure database access**

Set the `DB_PASSWORD` environment variable to your MySQL password.

The application connects to the local MySQL database named `patientcard`.

**4. Open the project**

Open the cloned project in NetBeans or another Java IDE that supports Maven.

**5. Configure Tomcat**

Add Apache Tomcat 10.1 as the application server.

**6. Run the application**

Build the Maven project, deploy the generated WAR file to Tomcat, and open the application in your browser.

## Future Improvements

- Individual doctor selection.
- Doctor dashboard.
- Appointment cancellation and rescheduling.
- Improved patient authentication and password security.
- Appointment confirmation and notifications.
- Enhanced patient information management.

## Project Purpose

This project demonstrates how Java web technologies and database management can be used to simplify patient registration, digital patient card generation, and medical appointment scheduling.

---

*Patient Card Management System — Making patient registration and appointment scheduling easier through technology.*
