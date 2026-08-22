import java.util.HashMap;

public class ContactService {

    // Stores contacts in memory.
    // The contact ID is used as the key.
    private final HashMap<String, Contact> contacts;

    // Creates an empty contact service.
    public ContactService() {
        contacts = new HashMap<String, Contact>();
    }

    // Adds a new contact.
    public void addContact(Contact contact) {

        // Do not allow a null contact.
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        // Do not allow two contacts with the same ID.
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.put(contact.getContactId(), contact);
    }

    // Deletes a contact using its ID.
    public void deleteContact(String contactId) {

        // Make sure the contact exists before deleting it.
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact was not found");
        }

        contacts.remove(contactId);
    }

    // Updates a contact's first name.
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContact(contactId);
        contact.setFirstName(firstName);
    }

    // Updates a contact's last name.
    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContact(contactId);
        contact.setLastName(lastName);
    }

    // Updates a contact's phone number.
    public void updatePhone(String contactId, String phone) {
        Contact contact = getContact(contactId);
        contact.setPhone(phone);
    }

    // Updates a contact's address.
    public void updateAddress(String contactId, String address) {
        Contact contact = getContact(contactId);
        contact.setAddress(address);
    }

    // Finds and returns a contact using its ID.
    public Contact getContact(String contactId) {

        // Throw an exception if the contact does not exist.
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact was not found");
        }

        return contacts.get(contactId);
    }
}