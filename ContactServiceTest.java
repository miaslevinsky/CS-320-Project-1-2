
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street"
        );
    }

    @Test
    public void testAddContact() {
        service.addContact(contact);

        assertEquals(contact, service.getContact("12345"));
    }

    @Test
    public void testDuplicateContactId() {
        service.addContact(contact);

        Contact duplicate = new Contact(
            "12345", "Jane", "Doe",
            "0987654321", "456 Oak Street"
        );

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(duplicate));
    }

    @Test
    public void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("12345");

        assertNull(service.getContact("12345"));
    }

    @Test
    public void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteContact("99999"));
    }

    @Test
    public void testUpdateContact() {
        service.addContact(contact);

        service.updateContact(
            "12345", "Jane", "Doe",
            "0987654321", "456 Oak Street"
        );

        Contact updated = service.getContact("12345");

        assertEquals("Jane", updated.getFirstName());
        assertEquals("Doe", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Street", updated.getAddress());
        assertEquals("12345", updated.getContactId());
    }

    @Test
    public void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateContact(
                "99999", "Jane", "Doe",
                "0987654321", "456 Oak Street"));
    }

    @Test
    public void testInvalidContactUpdate() {
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () ->
            service.updateContact(
                "12345", "NameTooLong", "Doe",
                "0987654321", "456 Oak Street"));

        // Verify original information remains unchanged
        assertEquals("John", service.getContact("12345").getFirstName());
    }
}
