package com.hospital.ui;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;
import javax.swing.*;
import java.awt.*;

public class AddPatientPanel extends JPanel {
    private JTextField nameField, ageField, contactField, addressField, diseaseField;
    private JComboBox<String> genderCombo;
    private JButton addButton, clearButton;
    private PatientDAO patientDAO;
    
    public AddPatientPanel() {
        patientDAO = new PatientDAO();
        setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);
        
        formPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        formPanel.add(ageField);
        
        formPanel.add(new JLabel("Gender:"));
        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        formPanel.add(genderCombo);
        
        formPanel.add(new JLabel("Contact:"));
        contactField = new JTextField();
        formPanel.add(contactField);
        
        formPanel.add(new JLabel("Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);
        
        formPanel.add(new JLabel("Disease:"));
        diseaseField = new JTextField();
        formPanel.add(diseaseField);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Patient");
        clearButton = new JButton("Clear");
        
        addButton.addActionListener(e -> addPatient());
        clearButton.addActionListener(e -> clearFields());
        
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(new JLabel());
        formPanel.add(buttonPanel);
        
        add(formPanel, BorderLayout.CENTER);
    }
    
    private void addPatient() {
        try {
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String gender = (String) genderCombo.getSelectedItem();
            String contact = contactField.getText().trim();
            String address = addressField.getText().trim();
            String disease = diseaseField.getText().trim();
            
            if (name.isEmpty() || contact.isEmpty() || address.isEmpty() || disease.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Patient patient = new Patient(0, name, age, gender, contact, address, disease);
            
            if (patientDAO.addPatient(patient)) {
                JOptionPane.showMessageDialog(this, "Patient added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add patient!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid age!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() {
        nameField.setText("");
        ageField.setText("");
        genderCombo.setSelectedIndex(0);
        contactField.setText("");
        addressField.setText("");
        diseaseField.setText("");
    }
}
