package org.example.EmailAccountApp.TestEmail;
import org.example.EmailAccountApp.AfterEmail.AfterEmailBackProgram;
import org.example.EmailAccountApp.AfterEmail.IDepartmentChooser;
import org.example.EmailAccountApp.AfterEmail.IPasswordGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmailTest {
    private IDepartmentChooser mockDepartmentChooser;
    private IPasswordGenerator mockPasswordGenerator;

    @BeforeEach
    void setup() {
        mockDepartmentChooser = () -> "Java";
        mockPasswordGenerator = length -> "password@123";
    }

    @Test
    void testConstructorInitialisationIsCorrect() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("James", "Bond", mockDepartmentChooser, mockPasswordGenerator);

        assertEquals("password@123", program.getPassword());
        assertEquals("james.bond@java.xyzemail.com", program.getEmail());
        assertEquals(500, program.getMailboxCapacity());
        assertNull(program.getAlternateEmail());
    }

    @Test
    void testSetMailboxCapacity() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("Ross", "Hinnigan", mockDepartmentChooser, mockPasswordGenerator);
        program.setMailboxCapacity(1000);
        assertEquals(1000, program.getMailboxCapacity());
    }

    @Test
    void testSetAlternateEmail() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("Ross", "Hinnigan", mockDepartmentChooser, mockPasswordGenerator);
        program.setAlternateEmail("anotherEmail@example.com");
        assertEquals("anotherEmail@example.com", program.getAlternateEmail());
    }

    @Test
    void testChangePassword() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("Ross", "Hinnigan", mockDepartmentChooser, mockPasswordGenerator);
        program.changePassword("BetterSecuredPassword?");
        assertEquals("BetterSecuredPassword?", program.getPassword());
    }

    @Test
    void testGetEmail() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("Homer", "Simpson", mockDepartmentChooser, mockPasswordGenerator);
        assertEquals("homer.simpson@java.xyzemail.com", program.getEmail());
    }

    @Test
    void testGetMailboxCapacity() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("George", "Loftus", mockDepartmentChooser, mockPasswordGenerator);
        assertEquals(500, program.getMailboxCapacity());
    }

    @Test
    void testGetAlternateEmailInitiallyNull() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("Leona", "Faire", mockDepartmentChooser, mockPasswordGenerator);
        assertNull(program.getAlternateEmail());
    }

    @Test
    void testShowInfoReturnsFormattedString() {
        AfterEmailBackProgram program = new AfterEmailBackProgram("Gale", "Spice", mockDepartmentChooser, mockPasswordGenerator);
        String info = program.showInfo();

        assertTrue(info.contains("Display Name: Gale Spice"));
        assertTrue(info.contains("Company Email: gale.spice@java.xyzemail.com"));
        assertTrue(info.contains("Mailbox Capacity: 500mb"));
    }

    @Test
    void testEmptyDepartmentResultsInEmailWithoutPrefix() {
        IDepartmentChooser emptyDeptChooser = () -> "";
        AfterEmailBackProgram program = new AfterEmailBackProgram("Grace", "Hopper", emptyDeptChooser, mockPasswordGenerator);

        assertEquals("grace.hopper@xyzemail.com", program.getEmail());
    }

    @Test
    void testPasswordLengthConstraint() {
        IPasswordGenerator shortPasswordGen = length -> "123";
        AfterEmailBackProgram program = new AfterEmailBackProgram("Henry", "Ford", mockDepartmentChooser, shortPasswordGen);

        assertEquals("123", program.getPassword());
    }
}
