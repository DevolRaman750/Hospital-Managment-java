package com.hospital.ui;

import com.hospital.dao.DoctorDAO;
import com.hospital.model.Doctor;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewDoctorsPanel extends JPanel {
    private JTable doctorTable;
    private DefaultTableModel tableModel;
    private DoctorDAO doctorDAO;
    private JButton refreshButton, deleteButton;
    
    public ViewDoctorsPanel() {
        doctorDAO = new DoctorDAO();
        setLayout(new BorderLayout());
        
        String[] columns = {"ID", "Name", "Specialization", "Contact", "Email"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        doctorTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(doctorTable);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        refreshButton = new JButton("Refresh");
        deleteButton = new JButton("Delete Selected");
        
        refreshButton.addActionListener(e -> loadDoctors());
        deleteButton.addActionListener(e -> deleteDoctor());
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);
        
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        try {
            loadDoctors();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading doctors: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadDoctors() {
        tableModel.setRowCount(0);
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        
        if (doctors == null) {
            JOptionPane.showMessageDialog(this, "Failed to load doctors from database!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        for (Doctor doctor : doctors) {
            Object[] row = {
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getContact(),
                doctor.getEmail()
            };
            tableModel.addRow(row);
        }
    }
    
    private void deleteDoctor() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a doctor to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this doctor?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            if (doctorDAO.deleteDoctor(id)) {
                JOptionPane.showMessageDialog(this, "Doctor deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadDoctors();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete doctor!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
