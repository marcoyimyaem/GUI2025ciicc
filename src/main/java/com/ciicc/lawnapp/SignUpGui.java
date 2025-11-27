package com.ciicc.lawnapp;

import javax.swing.*;
import java.awt.event.*;

public class SignUpGui extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTextField textField1mobile;
    private JTextField textField2firstname;
    private JTextField textField3lastname;
    private JPasswordField passwordField1mpin1;
    private JPasswordField passwordField2mpin2;

    public SignUpGui() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }

    private void onOK() {
        // add your code here
        String mbumber = textField1mobile.getText();
        String first = textField2firstname.getText();
        String last = textField3lastname.getText();
        String mpin1 = String.copyValueOf(passwordField1mpin1.getPassword());
        String mpin2 = String.copyValueOf(passwordField2mpin2.getPassword());


        if((!first.isEmpty() && !last.isEmpty() && !mbumber.isEmpty() && !mpin1.isEmpty()&& !mpin2.isEmpty()) && mpin1.equals(mpin2)){
            int newID = UserData.getUserss().stream()
                    .mapToInt(Users::getId)
                    .max()
                    .orElse(0) + 1;
            System.out.println("new ID"+newID);
            UserData.addUserss(new Users(newID,first,last,mbumber,mpin1));
            System.out.println(UserData.getUserss());
            dispose();
        }
        else {
            System.out.println("user not added");
            GenericDialog gd =new GenericDialog("Invalid input");
            gd.pack();
            gd.setVisible(true);
            System.exit(0);
        }


    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        SignUpGui dialog = new SignUpGui();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
