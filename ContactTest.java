import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ContactTest {

    // Tests that a valid contact is created correctly.
    @Test
    public void testValidContact() {
        Contact contact = new Contact(
                "12345",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5205551234", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // Tests that the contact ID cannot be null.
    @Test
    public void testNullContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    null,
                    "John",
                    "Smith",
                    "5205551234",
                    "123 Main Street");
        });
    }

    // Tests that the contact ID cannot be longer than 10 characters.
    @Test
    public void testLongContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345678901",
                    "John",
                    "Smith",
                    "5205551234",
                    "123 Main Street");
        });
    }

    // Tests that the first name cannot be null.
    @Test
    public void testNullFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    null,
                    "Smith",
                    "5205551234",
                    "123 Main Street");
        });
    }

    // Tests that the first name cannot be longer than 10 characters.
    @Test
    public void testLongFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Christopher",
                    "Smith",
                    "5205551234",
                    "123 Main Street");
        });
    }

    // Tests that the last name cannot be null.
    @Test
    public void testNullLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "John",
                    null,
                    "5205551234",
                    "123 Main Street");
        });
    }

    // Tests that the last name cannot be longer than 10 characters.
    @Test
    public void testLongLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "John",
                    "Washingtons",
                    "5205551234",
                    "123 Main Street");
        });
    }

    // Tests that the phone number cannot be null.
    @Test
    public void testNullPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "John",
                    "Smith",
                    null,
                    "123 Main Street");
        });
    }

    // Tests that the phone number must have exactly 10 digits.
    @Test
    public void testShortPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "John",
                    "Smith",
                    "12345",
                    "123 Main Street");
        });
    }

    // Tests that the phone number cannot contain letters.
    @Test
    public void testPhoneWithLetters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "John",
                    "Smith",
                    "52055A1234",
                    "123 Main Street");
        });
    }

    // Tests that the address cannot be null.
    @Test
    public void testNullAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "John",
                    "Smith",
                    "5205551234",
                    null);
        });
    }

    // Tests that the address cannot be longer than 30 characters.
    @Test
    public void testLongAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "John",
                    "Smith",
                    "5205551234",
                    "1234567890123456789012345678901");
        });
    }

    // Tests that the fields can be updated.
    @Test
    public void testUpdateFields() {
        Contact contact = new Contact(
                "12345",
                "John",
                "Smith",
                "5205551234",
                "123 Main Street");

        contact.setFirstName("Jane");
        contact.setLastName("Jones");
        contact.setPhone("5201112222");
        contact.setAddress("456 Oak Avenue");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Jones", contact.getLastName());
        assertEquals("5201112222", contact.getPhone());
        assertEquals("456 Oak Avenue", contact.getAddress());
    }
}