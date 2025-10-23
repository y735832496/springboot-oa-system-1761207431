import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.test.context.support.WithMockUser;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test class for AuthenticationController.
 */
@SpringBootTest
public class AuthenticationControllerTest {

    @Autowired
    private AuthenticationController authenticationController;

    /**
     * Setup method to initialize objects before each test.
     */
    @BeforeEach
    public void setUp() {
        // Initialization if needed
    }

    /**
     * Test method for login.
     */
    @Test
    @WithMockUser(username = "user", password = "password")
    public void testLogin() {
        ResponseEntity<String> response = authenticationController.login("user", "password");
        assertEquals("Login successful", response.getBody());
    }

    /**
     * Test method for login with wrong credentials.
     */
    @Test
    public void testLoginWithWrongCredentials() {
        ResponseEntity<String> response = authenticationController.login("wrongUser", "wrongPassword");
        assertEquals("Login failed", response.getBody());
    }

    /**
     * Test method for registration.
     */
    @Test
    public void testRegister() {
        String username = "newUser";
        String password = "newPassword";
        ResponseEntity<String> response = authenticationController.register(username, password);
        assertEquals("Registration successful", response.getBody());
    }
}