
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Tests the ContactService class requirements.
public class ContactServiceTest {

    private ContactService service;

    // Creates a new service before each test.
    @BeforeEach
    public void setUp() {
        service = new ContactService();
    }

    // Tests adding a contact.
    @Test
    public void testAddContact() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        service.addContact(contact);

        assertDoesNotThrow(() ->
            service.updateFirstName("12345", "Chris")
        );
    }

    // Tests that duplicate contact IDs are rejected.
    @Test
    public void testDuplicateContactID() {
        Contact contact1 = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        Contact contact2 = new Contact(
            "12345", "Chris", "Smith",
            "3051234567", "456 Oak Street"
        );

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(contact2)
        );
    }

    // Tests deleting a contact.
    @Test
    public void testDeleteContact() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("12345", "Chris")
        );
    }

    // Tests deleting a contact that does not exist.
    @Test
    public void testDeleteMissingContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteContact("99999")
        );
    }

    // Tests updating the first name.
    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        service.addContact(contact);
        service.updateFirstName("12345", "Chris");

        assertEquals("Chris", contact.getFirstName());
    }

    // Tests updating the last name.
    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        service.addContact(contact);
        service.updateLastName("12345", "Smith");

        assertEquals("Smith", contact.getLastName());
    }

    // Tests updating the phone number.
    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        service.addContact(contact);
        service.updatePhone("12345", "3051234567");

        assertEquals("3051234567", contact.getPhone());
    }

    // Tests updating the address.
    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact(
            "12345", "Kristina", "Pagan",
            "9541234567", "123 Main Street"
        );

        service.addContact(contact);
        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street", contact.getAddress());
    }

    // Tests updating a contact that does not exist.
    @Test
    public void testUpdateMissingContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("99999", "Chris")
        );
    }
}