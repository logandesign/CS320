public class Contact {

    // Stores the contact ID.
    // The final keyword keeps the ID from being changed later.
    private final String contactId;

    // Stores the rest of the contact information.
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    // Creates a new contact.
    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {

        // Contact ID is required and can be no longer than 10 characters.
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }

        // First name is required and can be no longer than 10 characters.
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }

        // Last name is required and can be no longer than 10 characters.
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }

        // Phone number is required and must be exactly 10 digits.
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        // Check each character to make sure the phone number only has digits.
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new IllegalArgumentException("Invalid phone number");
            }
        }

        // Address is required and can be no longer than 30 characters.
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }

        // Save the contact information after all checks pass.
        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    // Returns the contact ID.
    public String getContactId() {
        return contactId;
    }

    // Returns the first name.
    public String getFirstName() {
        return firstName;
    }

    // Returns the last name.
    public String getLastName() {
        return lastName;
    }

    // Returns the phone number.
    public String getPhone() {
        return phone;
    }

    // Returns the address.
    public String getAddress() {
        return address;
    }

    // Updates the first name.
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }

        this.firstName = firstName;
    }

    // Updates the last name.
    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }

        this.lastName = lastName;
    }

    // Updates the phone number.
    public void setPhone(String phone) {
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        // Make sure the new phone number only contains digits.
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new IllegalArgumentException("Invalid phone number");
            }
        }

        this.phone = phone;
    }

    // Updates the address.
    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }

        this.address = address;
    }
}