
import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a new contact with a unique ID
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact by ID
    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact not found");
        }
    }

    // Find a contact by ID
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Update contact information by ID
    public void updateContact(String contactId, String firstName,
                              String lastName, String phone, String address) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        // Validate all fields before making changes
        if (firstName == null || firstName.length() > 10 ||
            lastName == null || lastName.length() > 10 ||
            phone == null || !phone.matches("[0-9]{10}") ||
            address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid contact information");
        }

        contact.setFirstName(firstName);
        contact.setLastName(lastName);
        contact.setPhone(phone);
        contact.setAddress(address);
    }
}
