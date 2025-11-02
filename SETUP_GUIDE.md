# Hospital Management System - Setup & Usage Guide

## 🎯 How to Run This Project on Your PC

### **Prerequisites:**
1. ✅ Java JDK 8 or higher installed
2. ✅ MySQL Server installed and running
3. ✅ MySQL Connector JAR file (already in `lib` folder)

### **Step-by-Step Setup:**

#### **Step 1: Setup MySQL Database**
1. Open MySQL Workbench or MySQL Command Line Client
2. Login with your MySQL credentials
3. Execute the SQL script:
   - Go to: `database/hospital_db.sql`
   - Run the entire script (it will create database, tables, and sample data)
   - Alternatively, in MySQL Command Line:
     ```sql
     source C:/Hospital-Management-System/database/hospital_db.sql
     ```

#### **Step 2: Configure Database Password**
1. Open: `src\com\hospital\database\DatabaseConnection.java`
2. Find this line:
   ```java
   private static final String PASSWORD = "raman";
   ```
3. Replace `"raman"` with your actual MySQL root password
4. Save the file

#### **Step 3: Run the Application**

**🚀 Easiest Method - Double-click:**
- Simply double-click `run.bat` file in the project root folder
- The application will compile and start automatically!

**OR use Command Line:**
```powershell
# Open PowerShell in the project directory
cd C:\Hospital-Management-System

# Run the batch file
.\run.bat
```

**OR Manual Compilation & Execution:**
```powershell
# Compile
javac -encoding UTF-8 -d bin -cp "lib\mysql-connector-j-9.5.0.jar" src\com\hospital\database\*.java src\com\hospital\model\*.java src\com\hospital\dao\*.java src\com\hospital\ui\*.java

# Run
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" com.hospital.ui.HospitalDashboard
```

#### **Step 4: Start Using!**
- The Hospital Management System window will open
- You'll see 6 tabs: Add Patient, View Patients, Add Doctor, View Doctors, Add Appointment, View Appointments
- Sample data is already loaded - check the "View" tabs!

---

## ✅ System Requirements
- Java JDK 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J (already in lib folder)

---

## 📁 Project Structure
```
Hospital-Management-System/
├── bin/                    # Compiled .class files
├── database/              # SQL scripts
│   └── hospital_db.sql   # Database setup script
├── lib/                   # External libraries
│   └── mysql-connector-j-9.5.0.jar
├── src/                   # Source code
│   └── com/hospital/
│       ├── database/     # Database connection
│       ├── model/        # Data models (Patient, Doctor, Appointment)
│       ├── dao/          # Data Access Objects
│       └── ui/           # Swing GUI panels
└── run.bat               # Quick start script
```

---

## 🚀 How to Run the Application

### Method 1: Using Batch File (Easiest)
1. Double-click `run.bat`
2. The application window will open automatically

### Method 2: Using Command Line
```powershell
cd c:\Hospital-Management-System
javac -encoding UTF-8 -d bin -cp "lib\mysql-connector-j-9.5.0.jar" src\com\hospital\database\*.java src\com\hospital\model\*.java src\com\hospital\dao\*.java src\com\hospital\ui\*.java
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" com.hospital.ui.HospitalDashboard
```

---

## 💾 Database Configuration

### Current Settings (in DatabaseConnection.java):
- **Database:** hospital_db
- **Host:** localhost:3306
- **Username:** root
- **Password:** raman

### To Change Database Password:
1. Open: `src\com\hospital\database\DatabaseConnection.java`
2. Find line: `private static final String PASSWORD = "raman";`
3. Change "raman" to your MySQL password
4. Recompile using `run.bat`

---

## 🏥 Application Features

### 1. Patient Management
- **Add Patient Tab:**
  - Add new patient records
  - Fields: Name, Age, Gender, Contact, Address, Disease
  
- **View Patients Tab:**
  - View all patient records in a table
  - Delete selected patient
  - Refresh data from database

### 2. Doctor Management
- **Add Doctor Tab:**
  - Register new doctors
  - Fields: Name, Specialization, Contact, Email
  
- **View Doctors Tab:**
  - View all doctor records
  - Delete selected doctor
  - Refresh data

### 3. Appointment Management
- **Add Appointment Tab:**
  - Schedule appointments
  - Fields: Patient ID, Doctor ID, Date (YYYY-MM-DD), Time (HH:MM), Status
  - Status options: Scheduled, Completed, Cancelled
  
- **View Appointments Tab:**
  - View all appointments
  - Delete appointments
  - Refresh data

---

## 📊 Database Tables

### patients table
- id (Primary Key, Auto-increment)
- name
- age
- gender
- contact
- address
- disease

### doctors table
- id (Primary Key, Auto-increment)
- name
- specialization
- contact
- email

### appointments table
- id (Primary Key, Auto-increment)
- patient_id (Foreign Key → patients)
- doctor_id (Foreign Key → doctors)
- appointment_date
- appointment_time
- status

---

## 🔧 Troubleshooting Common Issues

### ❌ Problem: "Connection failed!" or "Access denied for user 'root'@'localhost'"
**Solutions:**
1. ✅ Make sure MySQL server is running
   - Windows: Check Services → MySQL should be "Running"
   - Or start it: `net start MySQL80` (adjust version number)
2. ✅ Verify database 'hospital_db' exists
   - Open MySQL Workbench and check the database list
3. ✅ Update password in `DatabaseConnection.java` to match your MySQL password
4. ✅ If still failing, grant permissions in MySQL:
   ```sql
   GRANT ALL PRIVILEGES ON hospital_db.* TO 'root'@'localhost';
   FLUSH PRIVILEGES;
   ```

### ❌ Problem: "MySQL JDBC Driver not found!"
**Solution:**
- ✅ Verify `mysql-connector-j-9.5.0.jar` exists in the `lib` folder
- ✅ If missing, download from: https://dev.mysql.com/downloads/connector/j/
- ✅ Place the JAR file in the `lib` folder

### ❌ Problem: Application window doesn't appear
**Solutions:**
1. ✅ Check terminal for error messages
2. ✅ Verify Java is installed: `java -version`
3. ✅ Make sure compilation succeeded (no error messages when running `run.bat`)
4. ✅ Try running manually from PowerShell to see detailed errors

### ❌ Problem: "javac is not recognized as a command"
**Solution:**
- ✅ Java JDK is not installed or not in PATH
- ✅ Download and install JDK from: https://www.oracle.com/java/technologies/downloads/
- ✅ Add Java bin folder to System PATH environment variable

### ❌ Problem: Compilation errors
**Solution:**
1. ✅ Make sure all source files are present in `src/com/hospital/` folders
2. ✅ Delete `bin` folder and recompile
3. ✅ Check that MySQL connector JAR is in the classpath

---

## 🎓 First Time Setup Checklist

Use this checklist to ensure everything is set up correctly:

- [ ] Java JDK installed (verify: `java -version`)
- [ ] MySQL Server installed and running
- [ ] MySQL root password known
- [ ] Ran `database/hospital_db.sql` script in MySQL
- [ ] Updated password in `DatabaseConnection.java`
- [ ] MySQL connector JAR file in `lib` folder
- [ ] Run `run.bat` - Application opens successfully!

---

## 📝 Sample Data
The SQL script includes sample data:
- 3 Patients: John Doe, Jane Smith, Mike Johnson
- 3 Doctors: Dr. Sarah Wilson, Dr. Robert Brown, Dr. Emily Davis
- 3 Appointments scheduled for November 2025

---

## 🎓 Usage Tips

1. **Before adding appointments:**
   - First add patients and doctors
   - Note their ID numbers from the "View" tabs
   - Use these IDs when creating appointments

2. **Date Format:**
   - Use: YYYY-MM-DD (e.g., 2025-11-15)

3. **Time Format:**
   - Use: HH:MM (e.g., 14:30 for 2:30 PM)

4. **Deleting Records:**
   - Deleting a patient/doctor will also delete their appointments (CASCADE)

---

## 📞 System Information
- **Project Name:** Hospital Management System
- **Version:** 1.0
- **Technology Stack:** Java Swing, MySQL, JDBC
- **Date Created:** November 2, 2025

---

## 🎬 Quick Start Summary

**For someone new to this project:**

1. **Install Java JDK** (if not already installed)
2. **Install MySQL Server** (if not already installed)
3. **Start MySQL Server**
4. **Run the SQL script** from `database/hospital_db.sql`
5. **Update MySQL password** in `src\com\hospital\database\DatabaseConnection.java`
6. **Double-click `run.bat`** to start the application
7. **Start managing** patients, doctors, and appointments!

---

## 📺 Video Tutorial Steps (For Complete Beginners)

### If This is Your First Time Running a Java Project:

1. **Download & Install Java JDK:**
   - Visit: https://www.oracle.com/java/technologies/downloads/
   - Download JDK for Windows
   - Run installer with default settings
   - Verify: Open PowerShell and type `java -version`

2. **Download & Install MySQL:**
   - Visit: https://dev.mysql.com/downloads/mysql/
   - Download MySQL Community Server
   - During installation, set a root password (remember this!)
   - Choose "Standard Configuration"
   - Start MySQL Server

3. **Setup Database:**
   - Open MySQL Workbench (comes with MySQL)
   - Click "Local instance MySQL"
   - Enter your root password
   - Go to File → Open SQL Script
   - Navigate to: `C:\Hospital-Management-System\database\hospital_db.sql`
   - Click Execute (Lightning bolt icon)
   - You should see "hospital_db" database created

4. **Configure Project:**
   - Open `src\com\hospital\database\DatabaseConnection.java` in any text editor
   - Change line 7: `private static final String PASSWORD = "your_password";`
   - Replace `your_password` with your actual MySQL root password
   - Save the file

5. **Run Application:**
   - Navigate to project folder: `C:\Hospital-Management-System`
   - Double-click `run.bat`
   - Wait for compilation (takes 5-10 seconds)
   - Application window will open automatically!

---

## ✨ Next Steps
1. Make sure MySQL is running
2. Run `run.bat` to start the application
3. Use the tabs to manage patients, doctors, and appointments
4. All data is automatically saved to the MySQL database

---

## 📞 Support & Contact
If you encounter any issues:
1. Check the "Troubleshooting" section above
2. Verify all steps in "First Time Setup Checklist"
3. Make sure MySQL server is running
4. Check that the password in DatabaseConnection.java is correct

---

**Enjoy using the Hospital Management System!** 🏥

**Project Status:** ✅ Working & Tested
**Last Updated:** November 2, 2025
