CREATE DATABASE patientcard CHARACTER SET utf8mb4;
USE patientcard;

CREATE TABLE users (
  username VARCHAR(50) PRIMARY KEY,
  password VARCHAR(100) NOT NULL
);

CREATE TABLE patients (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  age INT NOT NULL,
  phone VARCHAR(20) NOT NULL
);

CREATE TABLE appointments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  patient_id INT NOT NULL,
  specialist VARCHAR(40) NOT NULL,
  visit_date DATE NOT NULL,
  visit_time TIME NOT NULL,
  FOREIGN KEY (patient_id) REFERENCES patients(id),
  UNIQUE (specialist, visit_date, visit_time)
);

INSERT INTO users VALUES ('reception', '1234');