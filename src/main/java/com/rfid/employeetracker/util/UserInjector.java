package com.rfid.employeetracker.util;

import com.rfid.employeetracker.service.AuthService;

/**
 *
 * @author LenovoIdeapad
 */
public class UserInjector {
    public static void main(String[] args) {
        AuthService userService = new AuthService();
        userService.registerUser("M. Nishom", "uhn", "123"); 
    }
}
