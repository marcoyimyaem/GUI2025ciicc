package com.ciicc.lawnapp;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    private JPanel mainPanel;
    private JButton button1;
    private JButton button2;
    private JLabel numTextLabel;
    private JLabel firstNameTextLabel;
    private JLabel LastNameTextLabel;
    private JLabel idTextLabel;

    public Dashboard(Users loggedIn) {
        setTitle(String.format("Welcome %s",loggedIn.getFirstName()));
        setContentPane(mainPanel);
        setSize(500,500);
        setVisible(true);
        numTextLabel.setText(loggedIn.getMobileNumber());
        firstNameTextLabel.setText(loggedIn.getFirstName());
        LastNameTextLabel.setText(loggedIn.getLastName());
        idTextLabel.setText(String.valueOf(loggedIn.getId()));
    }
}
