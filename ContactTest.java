
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street"
        );

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith",
                        "1234567890", "123 Main Street"));
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", null, "Smith",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Christopher", "Smith",
                        "1234567890", "123 Main Street"));
    }

    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", null,
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Longlastname",
                        "1234567890", "123 Main Street"));
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith",
                        null, "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith",
                        "12345", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith",
                        "12345abcde", "123 Main Street"));
    }

    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith",
                        "1234567890", null));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith",
                        "1234567890",
                        "1234567890123456789012345678901"));
    }

    @Test
    public void testUpdateFields() {
        Contact contact = new Contact(
            "123", "John", "Smith",
            "1234567890", "123 Main Street"
        );

        contact.setFirstName("Jane");
        contact.setLastName("Doe");
        contact.setPhone("0987654321");
        contact.setAddress("456 Oak Street");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());
        assertEquals("123", contact.getContactId());
    }
}
