package com.hospital.ui;

import com.hospital.dao.AppointmentDAO;
import com.hospital.model.Appointment;
import javax.swing.*;
import java.awt.*;

public class AddAppointmentPanel extends JPanel {
    private JTextField patientIdField, doctorIdField, dateField, timeField;
    private JComboBox<String> statusCombo;
    private JButton addButton, clearButton;
    private AppointmentDAO appointmentDAO;
    
    public AddAppointmentPanel() {
        appointmentDAO = new AppointmentDAO();
        setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        formPanel.add(new JLabel("Patient ID:"));
        patientIdField = new JTextField();
        formPanel.add(patientIdField);
        
        formPanel.add(new JLabel("Doctor ID:"));
        doctorIdField = new JTextField();
        formPanel.add(doctorIdField);
        
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        formPanel.add(dateField);
        
        formPanel.add(new JLabel("Time (HH:MM):"));
        timeField = new JTextField();
        formPanel.add(timeField);
        
        formPanel.add(new JLabel("Status:"));
        statusCombo = new JComboBox<>(new String[]{"Scheduled", "Completed", "Cancelled"});
        formPanel.add(statusCombo);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Appointment");
        clearButton = new JButton("Clear");
        
        addButton.addActionListener(e -> addAppointment());
        clearButton.addActionListener(e -> clearFields());
        
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(new JLabel());
        formPanel.add(buttonPanel);
        
        add(formPanel, BorderLayout.CENTER);
    }
    
    private void addAppointment() {
        try {
            int patientId = Integer.parseInt(patientIdField.getText().trim());
            int doctorId = Integer.parseInt(doctorIdField.getText().trim());
            String date = dateField.getText().trim();
            String time = timeField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();
            
            if (date.isEmpty() || time.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Appointment appointment = new Appointment(0, patientId, doctorId, date, time, status);
            
            if (appointmentDAO.addAppointment(appointment)) {
                JOptionPane.showMessageDialog(this, "Appointment added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add appointment!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid Patient ID and Doctor ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() {
        patientIdField.setText("");
        doctorIdField.setText("");
        dateField.setText("");
        timeField.setText("");
        statusCombo.setSelectedIndex(0);
    }
}
