/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

/**
 *
 * @author Tumelo Mahape st10464247
 */
public class Login {
     public static boolean isValidUsername(String userN) {
        return userN.length() <= 5 && userN.contains("_");
    }

    public static boolean isValidPassword(String password) {
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
        boolean lengthValid = password.length() >= 8;

        return hasUpper && hasDigit && hasSpecial && lengthValid;
    }

    public static boolean isValidPhone(String phoneNum) {
        String countryCode = "+27";
        boolean hasCorrectCode = phoneNum.startsWith(countryCode);
        int numberPartLength = phoneNum.length() - countryCode.length();
        boolean lengthValid = numberPartLength > 0 && numberPartLength <= 9;

        return hasCorrectCode && lengthValid;
    }

    public static boolean login(String inputUser, String inputPass, String storedUser, String storedPass) {
        return inputUser.equals(storedUser) && inputPass.equals(storedPass);
    }
    
}
