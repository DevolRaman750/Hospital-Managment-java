package com.hospital.ui;

import com.hospital.dao.AppointmentDAO;
import com.hospital.model.Appointment;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewAppointmentsPanel extends JPanel {
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    private AppointmentDAO appointmentDAO;
    private JButton refreshButton, deleteButton;
    
    public ViewAppointmentsPanel() {
        appointmentDAO = new AppointmentDAO();
        setLayout(new BorderLayout());
        
        String[] columns = {"ID", "Patient ID", "Doctor ID", "Date", "Time", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        appointmentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        refreshButton = new JButton("Refresh");
        deleteButton = new JButton("Delete Selected");
        
        refreshButton.addActionListener(e -> loadAppointments());
        deleteButton.addActionListener(e -> deleteAppointment());
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);
        
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        try {
            loadAppointments();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading appointments: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadAppointments() {
        tableModel.setRowCount(0);
        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        
        if (appointments == null) {
            JOptionPane.showMessageDialog(this, "Failed to load appointments from database!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        for (Appointment appointment : appointments) {
            Object[] row = {
                appointment.getId(),
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                appointment.getStatus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void deleteAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this appointment?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            if (appointmentDAO.deleteAppointment(id)) {
                JOptionPane.showMessageDialog(this, "Appointment deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadAppointments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete appointment!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
