package com.ciicc.lawnapp;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class LoginForm extends JFrame {
    private JPanel mainPanel;
    private JTextField textField1mobileNumber;
    private JPasswordField passwordField1mpin;
    private JButton signInButton;
    private JButton signUpButton;

    public LoginForm() {
        setTitle("Lawn Shark App");
        setContentPane(mainPanel);
        setSize(500,500);
        setVisible(true);
//        icon1.setVisible(true);

        signInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                signInMethod();
            }
        });
        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SignUpGui dialog = new SignUpGui();
                dialog.pack();
                dialog.setVisible(true);
            }
        });
    }

    private void signInMethod() {
//        System.out.println(UserData.getUserss());
        System.out.println("this button is clicked");
        String mnum = textField1mobileNumber.getText();
        String mpin = String.copyValueOf(passwordField1mpin.getPassword());
//        String mpin = Arrays.toString(passwordField1mpin.getPassword());
        System.out.printf("mnum: %s \nmpin: %s%n",mnum,mpin);
        AuthFunction login1 = (mobnum, mobpin) ->
                UserData.getUserss().stream()
                        .filter(u -> u.getMobileNumber().equals(mobnum) &&
                                u.getMpin().equals(mobpin))
                        .findFirst()
                        .orElse(null);   // returns null if not found
        System.out.println(mpin);
        Users loggedIn = login1.authenticate(mnum, mpin);
        System.out.println(loggedIn);

        if (loggedIn != null) {
            new Dashboard(loggedIn);
            mainPanel.setVisible(false);
            loggedIn = null;
            mnum = null;
            mpin = null;
            textField1mobileNumber.setText("");
            passwordField1mpin.setText("");
            dispose();

        }
        else{
            GenericDialog dialog = new GenericDialog("Wrong Mobile number or MPin");
            dialog.pack();
            dialog.setVisible(true);
        }

    }


    public static void main(String[] args) {
        new LoginForm();
    }
}
