package com.hospital.ui;

import com.hospital.dao.DoctorDAO;
import com.hospital.model.Doctor;
import javax.swing.*;
import java.awt.*;

public class AddDoctorPanel extends JPanel {
    private JTextField nameField, specializationField, contactField, emailField;
    private JButton addButton, clearButton;
    private DoctorDAO doctorDAO;
    
    public AddDoctorPanel() {
        doctorDAO = new DoctorDAO();
        setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);
        
        formPanel.add(new JLabel("Specialization:"));
        specializationField = new JTextField();
        formPanel.add(specializationField);
        
        formPanel.add(new JLabel("Contact:"));
        contactField = new JTextField();
        formPanel.add(contactField);
        
        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Doctor");
        clearButton = new JButton("Clear");
        
        addButton.addActionListener(e -> addDoctor());
        clearButton.addActionListener(e -> clearFields());
        
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(new JLabel());
        formPanel.add(buttonPanel);
        
        add(formPanel, BorderLayout.CENTER);
    }
    
    private void addDoctor() {
        String name = nameField.getText().trim();
        String specialization = specializationField.getText().trim();
        String contact = contactField.getText().trim();
        String email = emailField.getText().trim();
        
        if (name.isEmpty() || specialization.isEmpty() || contact.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Doctor doctor = new Doctor(0, name, specialization, contact, email);
        
        if (doctorDAO.addDoctor(doctor)) {
            JOptionPane.showMessageDialog(this, "Doctor added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add doctor!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() {
        nameField.setText("");
        specializationField.setText("");
        contactField.setText("");
        emailField.setText("");
    }
}
