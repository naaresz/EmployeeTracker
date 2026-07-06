package com.rfid.employeetracker;

import com.rfid.employeetracker.gui.LoginPage;

public class EmployeeTracker {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable(){
            public void run(){
                new LoginPage().setVisible(true);
            }
        });
    }
}
