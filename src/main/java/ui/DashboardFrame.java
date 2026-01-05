package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("Event Management System");
        setSize(500, 400);
        setLocationRelativeTo(null); // center screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Buttons
        JButton btnCreateEvent = new JButton("Create Event");
        JButton btnManageAttendees = new JButton("Manage Attendees");
        JButton btnViewSchedule = new JButton("View Schedule");
        JButton btnExit = new JButton("Exit");

        // Add buttons
        panel.add(btnCreateEvent);
        panel.add(btnManageAttendees);
        panel.add(btnViewSchedule);
        panel.add(btnExit);

        add(panel);

        // Button Actions
        btnCreateEvent.addActionListener(e -> {
            new EventForm();
            dispose();
        });

        btnManageAttendees.addActionListener(e -> {
            new AttendeeForm();
            dispose();
        });

        btnViewSchedule.addActionListener(e -> {
            new ScheduleFrame();
            dispose();
        });

        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}
