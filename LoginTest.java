/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poepart1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    public LoginTest() {
    }

     @Test
    public void testCheckuserName_Valid() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "Jeff@1234", "+27714084460");
        assertTrue(instance.checkuserName(), "Username should be valid");
    }

    @Test
    public void testCheckuserName_Invalid() {
        Login instance = new Login("jephte", "fungafunga", "weakpass", "Jeff@1234", "+27714084460");
        assertFalse(instance.checkuserName(), "Username should be invalid (too long, no underscore at end)");
    }

    @Test
    public void testCheckpassword_Valid() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "Jeff@1234", "+27714084460");
        assertTrue(instance.checkpassword("Jeff@1234"), "Password should be valid");
    }

    @Test
    public void testCheckpassword_Invalid() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "weakpass", "+27714084460");
        assertFalse(instance.checkpassword("weakpass"), "Password should be invalid");
    }

    @Test
    public void testCheckcellphoneNumber_Valid() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "Jeff@1234", "+27714084460");
        assertTrue(instance.checkcellphoneNumber(), "Cellphone should be valid");
    }

    @Test
    public void testCheckcellphoneNumber_Invalid() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "Jeff@1234", "weakpass");
        assertFalse(instance.checkcellphoneNumber(), "Cellphone should be invalid without +27");
    }

    @Test
    public void testRegisterUser_Success() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "Jeff@1234", "+27714084460");
        String result = instance.registerUser();
        assertEquals("The user hasbeen registered successfully", result);
    }

    @Test
    public void testRegisterUser_InvalidUsername() {
        Login instance = new Login("jephte", "fungafunga", "weakpass", "Jeff@1234", "+27714084460");
        String result = instance.registerUser();
        assertEquals("The userName is incorrectly formatted", result);
    }

    @Test
    public void testRegisterUser_InvalidPassword() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "weakpass", "+27714084460");
        String result = instance.registerUser();
        assertEquals("The password does not meet the complexity requirements", result);
    }

    @Test
    public void testLoginUser() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "Jeff@1234", "+27714084460");
        assertTrue(instance.loginUser(), "Login should succeed with correct data");
    }

    @Test
    public void testReturnLoginStatus() {
        Login instance = new Login("jephte", "fungafunga", "jeff_", "Jeff@1234", "+27714084460");
        String result = instance.returnLoginStatus();
        assertTrue(result.contains("Welcome") || result.contains("incorrect"),
                "Login status should return a proper message");
    }
}