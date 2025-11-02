package com.hospital.ui;

import javax.swing.*;

public class HospitalDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    
    public HospitalDashboard() {
        setTitle("Hospital Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        tabbedPane = new JTabbedPane();
        
        tabbedPane.addTab("Add Patient", new AddPatientPanel());
        tabbedPane.addTab("View Patients", new ViewPatientsPanel());
        tabbedPane.addTab("Add Doctor", new AddDoctorPanel());
        tabbedPane.addTab("View Doctors", new ViewDoctorsPanel());
        tabbedPane.addTab("Add Appointment", new AddAppointmentPanel());
        tabbedPane.addTab("View Appointments", new ViewAppointmentsPanel());
        
        add(tabbedPane);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HospitalDashboard dashboard = new HospitalDashboard();
            dashboard.setVisible(true);
        });
    }
}
