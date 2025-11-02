# 🏥 Hospital Management System

A comprehensive Hospital Management System built with Java Swing GUI and MySQL database. This desktop application helps manage patients, doctors, and appointments efficiently.

## 📋 Features

- **Patient Management**
  - Add new patient records
  - View all patients in a table
  - Delete patient records
  - Store patient information (Name, Age, Gender, Contact, Address, Disease)

- **Doctor Management**
  - Register new doctors
  - View all doctors with their specializations
  - Delete doctor records
  - Store doctor information (Name, Specialization, Contact, Email)

- **Appointment Management**
  - Schedule appointments between patients and doctors
  - View all scheduled appointments
  - Update appointment status (Scheduled, Completed, Cancelled)
  - Delete appointments

## 🛠️ Technologies Used

- **Frontend:** Java Swing (GUI)
- **Backend:** Java (JDBC)
- **Database:** MySQL
- **JDBC Driver:** MySQL Connector/J 9.5.0

## 📦 Prerequisites

Before running this project, make sure you have:

- Java JDK 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J (included in `lib` folder)

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone https://github.com/YOUR_USERNAME/Hospital-Management-System.git
cd Hospital-Management-System
```

### 2. Setup MySQL Database
- Open MySQL Workbench or MySQL Command Line
- Run the SQL script: `database/hospital_db.sql`
- This will create the database, tables, and sample data

### 3. Configure Database Connection
- Open `src/com/hospital/database/DatabaseConnection.java`
- Update the MySQL password:
```java
private static final String PASSWORD = "your_mysql_password";
```

### 4. Run the Application
**Windows:**
```bash
run.bat
```

**Manual Compilation:**
```bash
javac -encoding UTF-8 -d bin -cp "lib/mysql-connector-j-9.5.0.jar" src/com/hospital/database/*.java src/com/hospital/model/*.java src/com/hospital/dao/*.java src/com/hospital/ui/*.java

java -cp "bin;lib/mysql-connector-j-9.5.0.jar" com.hospital.ui.HospitalDashboard
```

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
│       ├── model/        # Data models
│       ├── dao/          # Data Access Objects
│       └── ui/           # Swing GUI panels
├── run.bat               # Quick start script
├── SETUP_GUIDE.md        # Detailed setup instructions
└── README.md             # This file
```

## 🗄️ Database Schema

### Tables:
- **patients** - Stores patient information
- **doctors** - Stores doctor information
- **appointments** - Stores appointment details with foreign keys to patients and doctors

## 📸 Screenshots

*(Add screenshots of your application here)*

## 🎓 Usage

1. Launch the application using `run.bat`
2. The main window opens with 6 tabs
3. Use "Add Patient" to register new patients
4. Use "Add Doctor" to register new doctors
5. Use "Add Appointment" to schedule appointments
6. View tabs show all records in tabular format
7. Select any record and click "Delete" to remove it

## 🔧 Troubleshooting

### Connection Failed Error
- Ensure MySQL server is running
- Verify database 'hospital_db' exists
- Check username and password in DatabaseConnection.java

### JDBC Driver Not Found
- Verify mysql-connector-j-9.5.0.jar is in the lib folder

For more detailed troubleshooting, see [SETUP_GUIDE.md](SETUP_GUIDE.md)

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**Your Name**
- GitHub: [@Raman Tripathi](https://github.com/DevolRaman750)

## 🙏 Acknowledgments

- Java Swing Documentation
- MySQL Documentation
- Sample data for testing purposes

## 📞 Contact

For any queries or support, please open an issue in the GitHub repository.

---

**⭐ If you find this project useful, please consider giving it a star!**

**Project Status:** ✅ Active & Maintained
**Last Updated:** November 2, 2025
