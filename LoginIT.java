/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.assignment1;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class LoginIT {
    


    @Test
    void testValidUsername() {
        assertTrue(Assignment1.isValidUserN("kyl_1"));
    }

    @Test
    void testInvalidUsername() {
        assertFalse(Assignment1.isValidUserN("kyle!!!!!!!!"));
    }

    @Test
    void testValidPassword() {
        assertTrue(Assignment1.isValidPassword("Ch&&sec@ke99!"));
    }

    @Test
    void testInvalidPassword() {
        assertFalse(Assignment1.isValidPassword("password"));
    }

    @Test
    void testValidPhone() {
        assertTrue(Assignment1.isValidPhone("+27838968976"));
    }

    @Test
    void testLoginSuccess() {
        assertTrue(Assignment1.login("kyl_1","Ch&&sec@ke99!", "kyl_1", "kyl_1"));
    }
}


