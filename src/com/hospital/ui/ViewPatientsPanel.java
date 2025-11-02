package com.hospital.ui;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewPatientsPanel extends JPanel {
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private PatientDAO patientDAO;
    private JButton refreshButton, deleteButton;
    
    public ViewPatientsPanel() {
        patientDAO = new PatientDAO();
        setLayout(new BorderLayout());
        
        String[] columns = {"ID", "Name", "Age", "Gender", "Contact", "Address", "Disease"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        patientTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(patientTable);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        refreshButton = new JButton("Refresh");
        deleteButton = new JButton("Delete Selected");
        
        refreshButton.addActionListener(e -> loadPatients());
        deleteButton.addActionListener(e -> deletePatient());
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);
        
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        try {
            loadPatients();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading patients: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadPatients() {
        tableModel.setRowCount(0);
        List<Patient> patients = patientDAO.getAllPatients();
        
        if (patients == null) {
            JOptionPane.showMessageDialog(this, "Failed to load patients from database!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getId(),
                patient.getName(),
                patient.getAge(),
                patient.getGender(),
                patient.getContact(),
                patient.getAddress(),
                patient.getDisease()
            };
            tableModel.addRow(row);
        }
    }
    
    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a patient to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this patient?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            if (patientDAO.deletePatient(id)) {
                JOptionPane.showMessageDialog(this, "Patient deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadPatients();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete patient!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
