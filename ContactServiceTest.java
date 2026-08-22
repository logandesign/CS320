import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    // Tests that a contact can be added.
    @Test
    public void testAddContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        service.addContact(contact);

        assertEquals(contact, service.getContact("1001"));
    }

    // Tests that duplicate contact IDs are not allowed.
    @Test
    public void testDuplicateContactId() {
        ContactService service = new ContactService();

        Contact firstContact = new Contact(
                "1001",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        Contact secondContact = new Contact(
                "1001",
                "Jane",
                "Jones",
                "5205555678",
                "456 Oak Avenue");

        service.addContact(firstContact);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(secondContact);
        });
    }

    // Tests that a contact can be deleted.
    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        service.addContact(contact);
        service.deleteContact("1001");

        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("1001");
        });
    }

    // Tests that the first name can be updated.
    @Test
    public void testUpdateFirstName() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        service.addContact(contact);
        service.updateFirstName("1001", "James");

        assertEquals("James", service.getContact("1001").getFirstName());
    }

    // Tests that the last name can be updated.
    @Test
    public void testUpdateLastName() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        service.addContact(contact);
        service.updateLastName("1001", "Jones");

        assertEquals("Jones", service.getContact("1001").getLastName());
    }

    // Tests that the phone number can be updated.
    @Test
    public void testUpdatePhone() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        service.addContact(contact);
        service.updatePhone("1001", "5201112222");

        assertEquals("5201112222", service.getContact("1001").getPhone());
    }

    // Tests that the address can be updated.
    @Test
    public void testUpdateAddress() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        service.addContact(contact);
        service.updateAddress("1001", "456 Oak Avenue");

        assertEquals("456 Oak Avenue", service.getContact("1001").getAddress());
    }

    // Tests that a missing contact cannot be updated.
    @Test
    public void testUpdateMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("9999", "James");
        });
    }
}