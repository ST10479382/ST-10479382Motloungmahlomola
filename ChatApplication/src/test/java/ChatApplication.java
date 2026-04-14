package com.mycompany.chatapplication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ChatApplicationTest {
    
    private ChatApplication chatApp;
    
    @BeforeEach
    void setUp() {
        chatApp = new ChatApplication();
    }
    
    // ========== TEST CHECK USERNAME METHOD ==========
    
    @Test
    @Order(1)
    @DisplayName("Test valid username with underscore and exactly 5 characters")
    void testValidUserName_Exactly5Chars() {
        assertTrue(chatApp.checkUserName("john_"), "Username 'john_' should be valid");
        assertTrue(chatApp.checkUserName("a_b_c"), "Username 'a_b_c' should be valid");
    }
    
    @Test
    @Order(2)
    @DisplayName("Test valid username with underscore and less than 5 characters")
    void testValidUserName_LessThan5Chars() {
        assertTrue(chatApp.checkUserName("j_"), "Username 'j_' should be valid");
        assertTrue(chatApp.checkUserName("ab_"), "Username 'ab_' should be valid");
        assertTrue(chatApp.checkUserName("_abc"), "Username '_abc' should be valid");
    }
    
    @Test
    @Order(3)
    @DisplayName("Test invalid username - missing underscore")
    void testInvalidUserName_NoUnderscore() {
        assertFalse(chatApp.checkUserName("john"), "Username without underscore should be invalid");
        assertFalse(chatApp.checkUserName("john123"), "Username without underscore should be invalid");
    }
    
    @Test
    @Order(4)
    @DisplayName("Test invalid username - more than 5 characters")
    void testInvalidUserName_MoreThan5Chars() {
        assertFalse(chatApp.checkUserName("john_doe"), "Username longer than 5 chars should be invalid");
        assertFalse(chatApp.checkUserName("abc_def"), "Username longer than 5 chars should be invalid");
    }
    
    @Test
    @Order(5)
    @DisplayName("Test invalid username - both conditions violated")
    void testInvalidUserName_BothConditionsViolated() {
        assertFalse(chatApp.checkUserName("johndoe"), "Username missing underscore and too long");
        assertFalse(chatApp.checkUserName("johnd"), "Username missing underscore");
    }
    
    // ========== TEST CHECK PASSWORD COMPLEXITY METHOD ==========
    
    @Test
    @Order(6)
    @DisplayName("Test valid password with all requirements")
    void testValidPassword() {
        assertTrue(chatApp.checkPasswordComplexity("Password1!"), "Password should meet all requirements");
        assertTrue(chatApp.checkPasswordComplexity("Hello@123"), "Password should meet all requirements");
        assertTrue(chatApp.checkPasswordComplexity("Test#4567"), "Password should meet all requirements");
        assertTrue(chatApp.checkPasswordComplexity("MyPass$99"), "Password should meet all requirements");
    }
    
    @Test
    @Order(7)
    @DisplayName("Test invalid password - less than 8 characters")
    void testInvalidPassword_TooShort() {
        assertFalse(chatApp.checkPasswordComplexity("Pass1!"), "Password too short (6 chars)");
        assertFalse(chatApp.checkPasswordComplexity("P1!a"), "Password too short (4 chars)");
        assertFalse(chatApp.checkPasswordComplexity("Abc123!"), "Password too short (7 chars)");
    }
    
    @Test
    @Order(8)
    @DisplayName("Test invalid password - missing capital letter")
    void testInvalidPassword_NoCapital() {
        assertFalse(chatApp.checkPasswordComplexity("password1!"), "Missing capital letter");
        assertFalse(chatApp.checkPasswordComplexity("hello@123"), "Missing capital letter");
    }
    
    @Test
    @Order(9)
    @DisplayName("Test invalid password - missing number")
    void testInvalidPassword_NoNumber() {
        assertFalse(chatApp.checkPasswordComplexity("Password!"), "Missing number");
        assertFalse(chatApp.checkPasswordComplexity("HelloWorld@"), "Missing number");
    }
    
    @Test
    @Order(10)
    @DisplayName("Test invalid password - missing special character")
    void testInvalidPassword_NoSpecialChar() {
        assertFalse(chatApp.checkPasswordComplexity("Password1"), "Missing special character");
        assertFalse(chatApp.checkPasswordComplexity("Hello123"), "Missing special character");
    }
    
    @Test
    @Order(11)
    @DisplayName("Test invalid password - multiple requirements missing")
    void testInvalidPassword_MultipleIssues() {
        assertFalse(chatApp.checkPasswordComplexity("pass"), "Too short, no capital, no number, no special");
        assertFalse(chatApp.checkPasswordComplexity("password"), "No capital, no number, no special");
        assertFalse(chatApp.checkPasswordComplexity("PASSWORD1"), "No special character");
    }
    
    // ========== TEST CHECK CELL PHONE NUMBER METHOD ==========
    
    @Test
    @Order(12)
    @DisplayName("Test valid SA cell phone numbers")
    void testValidCellPhoneNumber() {
        assertTrue(chatApp.checkCellPhoneNumber("+27123456789"), "Valid SA cell number");
        assertTrue(chatApp.checkCellPhoneNumber("+27876543210"), "Valid SA cell number");
        assertTrue(chatApp.checkCellPhoneNumber("+27999999999"), "Valid SA cell number");
        assertTrue(chatApp.checkCellPhoneNumber("+27111111111"), "Valid SA cell number");
    }
    
    @Test
    @Order(13)
    @DisplayName("Test invalid cell phone numbers - wrong format")
    void testInvalidCellPhoneNumber_WrongFormat() {
        assertFalse(chatApp.checkCellPhoneNumber("1234567890"), "Missing +27 prefix");
        assertFalse(chatApp.checkCellPhoneNumber("27123456789"), "Missing + sign");
        assertFalse(chatApp.checkCellPhoneNumber("+2712345678"), "Too short (8 digits after +27)");
        assertFalse(chatApp.checkCellPhoneNumber("+271234567890"), "Too long (10 digits after +27)");
    }
    
    @Test
    @Order(14)
    @DisplayName("Test invalid cell phone numbers - first digit after +27 is zero")
    void testInvalidCellPhoneNumber_FirstDigitZero() {
        assertFalse(chatApp.checkCellPhoneNumber("+27012345678"), "First digit cannot be 0");
        assertFalse(chatApp.checkCellPhoneNumber("+27000000000"), "First digit cannot be 0");
    }
    
    @Test
    @Order(15)
    @DisplayName("Test invalid cell phone numbers - contains letters")
    void testInvalidCellPhoneNumber_ContainsLetters() {
        assertFalse(chatApp.checkCellPhoneNumber("+27abc123456"), "Contains letters");
        assertFalse(chatApp.checkCellPhoneNumber("+2712345678a"), "Contains letter at end");
    }
    
    // ========== TEST REGISTER USER METHOD ==========
    
    @Test
    @Order(16)
    @DisplayName("Test successful user registration")
    void testSuccessfulRegistration() {
        String result = chatApp.registerUser("John", "Doe", "john_", "Password1!", "+27123456789");
        assertEquals("User registered successfully!", result);
    }
    
    @Test
    @Order(17)
    @DisplayName("Test registration with invalid username")
    void testRegistrationInvalidUsername() {
        String result = chatApp.registerUser("John", "Doe", "johndoe", "Password1!", "+27123456789");
        assertEquals("Username is incorrectly formatted. Must contain '_' and be 5 characters or less.", result);
    }
    
    @Test
    @Order(18)
    @DisplayName("Test registration with invalid password")
    void testRegistrationInvalidPassword() {
        String result = chatApp.registerUser("John", "Doe", "john_", "weakpass", "+27123456789");
        assertEquals("Password is incorrectly formatted. Must be 8+ characters with one capital, one number, and one special character.", result);
    }
    
    @Test
    @Order(19)
    @DisplayName("Test registration with invalid cell phone")
    void testRegistrationInvalidCellPhone() {
        String result = chatApp.registerUser("John", "Doe", "john_", "Password1!", "1234567890");
        assertEquals("Cell phone number is incorrectly formatted. Must start with +27 followed by 9 digits.", result);
    }
    
    // ========== TEST LOGIN METHODS ==========
    
    @Test
    @Order(20)
    @DisplayName("Test successful login after registration")
    void testSuccessfulLogin() {
        // First register
        chatApp.registerUser("Jane", "Smith", "jane_", "SecurePass1!", "+27876543210");
        
        // Then login
        assertTrue(chatApp.loginUser("jane_", "SecurePass1!"));
    }
    
    @Test
    @Order(21)
    @DisplayName("Test login with incorrect username")
    void testLoginIncorrectUsername() {
        chatApp.registerUser("Jane", "Smith", "jane_", "SecurePass1!", "+27876543210");
        assertFalse(chatApp.loginUser("wronguser", "SecurePass1!"));
    }
    
    @Test
    @Order(22)
    @DisplayName("Test login with incorrect password")
    void testLoginIncorrectPassword() {
        chatApp.registerUser("Jane", "Smith", "jane_", "SecurePass1!", "+27876543210");
        assertFalse(chatApp.loginUser("jane_", "WrongPass123!"));
    }
    
    @Test
    @Order(23)
    @DisplayName("Test login before any registration")
    void testLoginWithoutRegistration() {
        assertFalse(chatApp.loginUser("anyuser", "anypass"));
    }
    
    // ========== TEST RETURN LOGIN STATUS METHOD ==========
    
    @Test
    @Order(24)
    @DisplayName("Test return login status - successful login")
    void testReturnLoginStatus_Success() {
        chatApp.registerUser("John", "Doe", "john_", "Password1!", "+27123456789");
        String status = chatApp.returnLoginStatus("john_", "Password1!");
        assertEquals("Welcome John Doe, it's great to see you.", status);
    }
    
    @Test
    @Order(25)
    @DisplayName("Test return login status - failed login")
    void testReturnLoginStatus_Failure() {
        chatApp.registerUser("John", "Doe", "john_", "Password1!", "+27123456789");
        String status = chatApp.returnLoginStatus("john_", "WrongPass");
        assertEquals("Username or password incorrect, please try again.", status);
    }
    
    @Test
    @Order(26)
    @DisplayName("Test return login status - no user registered")
    void testReturnLoginStatus_NoUser() {
        String status = chatApp.returnLoginStatus("anyuser", "anypass");
        assertEquals("Username or password incorrect, please try again.", status);
    }
    
    // ========== INTEGRATION TESTS ==========
    
    @Test
    @Order(27)
    @DisplayName("Integration test - complete registration and login flow")
    void testCompleteRegistrationAndLoginFlow() {
        // Register
        String regResult = chatApp.registerUser("Alice", "Wonder", "ali_", "AlicePass1!", "+27111234567");
        assertEquals("User registered successfully!", regResult);
        
        // Try incorrect login
        String wrongLogin = chatApp.returnLoginStatus("ali_", "WrongPass");
        assertEquals("Username or password incorrect, please try again.", wrongLogin);
        
        // Successful login
        String correctLogin = chatApp.returnLoginStatus("ali_", "AlicePass1!");
        assertEquals("Welcome Alice Wonder, it's great to see you.", correctLogin);
        
        // Verify login method also returns true
        assertTrue(chatApp.loginUser("ali_", "AlicePass1!"));
    }
    
    @Test
    @Order(28)
    @DisplayName("Test multiple registration attempts")
    void testMultipleRegistrations() {
        // First registration
        chatApp.registerUser("User1", "Test", "user_", "UserPass1!", "+27111111111");
        
        // Second registration should overwrite
        String result = chatApp.registerUser("User2", "Demo", "user2_", "DemoPass2@", "+27222222222");
        assertEquals("User registered successfully!", result);
        
        // Should be able to login with new credentials
        assertTrue(chatApp.loginUser("user2_", "DemoPass2@"));
        
        // Old credentials should not work
        assertFalse(chatApp.loginUser("user_", "UserPass1!"));
    }
}