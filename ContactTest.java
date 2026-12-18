
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

// Tests the Contact class requirements.
public class ContactTest {

    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        assertEquals("12345", contact.getContactID());
        assertEquals("Kristina", contact.getFirstName());
        assertEquals("Pagan", contact.getLastName());
        assertEquals("9541234567", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testInvalidContactID() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Kristina", "Pagan",
                "9541234567", "123 Main Street")
        );
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Christopher", "Pagan",
                "9541234567", "123 Main Street")
        );
    }

    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Kristina", "Richardson",
                "9541234567", "123 Main Street")
        );
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Kristina", "Pagan",
                "12345", "123 Main Street")
        );
    }

    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Kristina", "Pagan",
                "9541234567",
                "1234567890123456789012345678901")
        );
    }

    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        contact.setFirstName("Chris");

        assertEquals("Chris", contact.getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        contact.setLastName("Smith");

        assertEquals("Smith", contact.getLastName());
    }

    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        contact.setPhone("3051234567");

        assertEquals("3051234567", contact.getPhone());
    }

    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        contact.setAddress("456 Oak Street");

        assertEquals("456 Oak Street", contact.getAddress());
    }
}