package ui;

import javax.swing.*;
import java.awt.*;
import dao.EventDAO;
import model.Event;

public class EventForm extends JFrame {

    // UI Fields
    private JTextField txtEventName;
    private JTextField txtLocation;
    private JTextField txtDate;       // YYYY-MM-DD
    private JTextField txtTime;       // HH:MM:SS
    private JTextArea txtDescription;

    public EventForm() {

        setTitle("Create Event");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Event Name
        panel.add(new JLabel("Event Name:"));
        txtEventName = new JTextField();
        panel.add(txtEventName);

        // Event Date
        panel.add(new JLabel("Event Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        panel.add(txtDate);

        // Event Time
        panel.add(new JLabel("Event Time (HH:MM:SS):"));
        txtTime = new JTextField();
        panel.add(txtTime);

        // Location
        panel.add(new JLabel("Location:"));
        txtLocation = new JTextField();
        panel.add(txtLocation);

        // Description
        panel.add(new JLabel("Description:"));
        txtDescription = new JTextArea(3, 20);
        panel.add(new JScrollPane(txtDescription));

        // Buttons
        JButton btnSave = new JButton("Save Event");
        JButton btnBack = new JButton("Back");

        panel.add(btnSave);
        panel.add(btnBack);

        add(panel);

        // Button Actions
        btnSave.addActionListener(e -> saveEvent());

        btnBack.addActionListener(e -> {
            new DashboardFrame(); // make sure this class exists
            dispose();
        });

        setVisible(true);
    }

    private void saveEvent() {

        try {
            // Read input values
            String eventName = txtEventName.getText().trim();
            String location = txtLocation.getText().trim();
            String dateText = txtDate.getText().trim();   // YYYY-MM-DD
            String timeText = txtTime.getText().trim();   // HH:MM:SS
            String description = txtDescription.getText().trim();

            // Simple validation
            if (eventName.isEmpty() || dateText.isEmpty() || timeText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Event Name, Date and Time are required");
                return;
            }

            // Create Event object
            Event event = new Event();
            event.setName(eventName);
            event.setLocation(location);
            event.setDate(java.sql.Date.valueOf(dateText));
            event.setTime(java.sql.Time.valueOf(timeText));
            event.setDescription(description);

            // Save using DAO
            EventDAO dao = new EventDAO();

            if (dao.addEvent(event)) {
                JOptionPane.showMessageDialog(this, "Event created successfully");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create event");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid Date or Time format!\n" + e.getMessage());
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtEventName.setText("");
        txtLocation.setText("");
        txtDate.setText("");
        txtTime.setText("");
        txtDescription.setText("");
    }
}
