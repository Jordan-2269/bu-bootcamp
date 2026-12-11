import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void constructor_validInput_createsContact() {
        assertNotNull(contact);
    }

    @Test
    void getName_returnsNameFromConstructor() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void getPhone_returnsPhoneFromConstructor() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void toString_formatsAsNamePipePhone() {
        assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());
    }

    @Test
    void differentContacts_haveDifferentNames() {
        Contact other = new Contact("Grace Hopper", "+1 617 555 0102");
        assertNotEquals(contact.getName(), other.getName());
    }

    @Test
    void sameName_differentContacts_keepTheirOwnPhone() {
        Contact work = new Contact("Ada Lovelace", "+1 617 555 0199");
        assertNotSame(contact, work);
        assertEquals("+1 617 555 0101", contact.getPhone());
        assertEquals("+1 617 555 0199", work.getPhone());
    }
}
