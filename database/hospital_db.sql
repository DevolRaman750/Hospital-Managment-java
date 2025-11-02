-- Create Database
CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

-- Create Patients Table
CREATE TABLE IF NOT EXISTS patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(10) NOT NULL,
    contact VARCHAR(15) NOT NULL,
    address VARCHAR(200) NOT NULL,
    disease VARCHAR(100) NOT NULL
);

-- Create Doctors Table
CREATE TABLE IF NOT EXISTS doctors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    contact VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL
);

-- Create Appointments Table
CREATE TABLE IF NOT EXISTS appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time VARCHAR(10) NOT NULL,
    status VARCHAR(20) NOT NULL,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);

-- Insert Sample Data for Patients
INSERT INTO patients (name, age, gender, contact, address, disease) VALUES
('John Doe', 35, 'Male', '1234567890', '123 Main St, City', 'Fever'),
('Jane Smith', 28, 'Female', '9876543210', '456 Oak Ave, Town', 'Cold'),
('Mike Johnson', 45, 'Male', '5551234567', '789 Pine Rd, Village', 'Diabetes');

-- Insert Sample Data for Doctors
INSERT INTO doctors (name, specialization, contact, email) VALUES
('Dr. Sarah Wilson', 'Cardiologist', '1112223333', 'sarah.wilson@hospital.com'),
('Dr. Robert Brown', 'General Physician', '4445556666', 'robert.brown@hospital.com'),
('Dr. Emily Davis', 'Pediatrician', '7778889999', 'emily.davis@hospital.com');

-- Insert Sample Data for Appointments
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) VALUES
(1, 2, '2025-11-05', '10:00', 'Scheduled'),
(2, 3, '2025-11-06', '14:30', 'Scheduled'),
(3, 1, '2025-11-07', '09:00', 'Scheduled');
