package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import service.PhoneBookService;
import model.SearchResult;

import java.util.List;

public class PhoneBookServiceTest {

    @Test
    void testSearchNotNull() {
        PhoneBookService service = new PhoneBookService();

        List<SearchResult> result = service.search("101", "India");

        assertNotNull(result);
    }

    @Test
    void testSearchByEmpId() {
        PhoneBookService service = new PhoneBookService();

        List<SearchResult> result = service.search("101", "India");

        assertFalse(result.isEmpty());
        assertEquals(101, result.get(0).getEmpId());
    }

    @Test
    void testCaseInsensitiveSearch() {
        PhoneBookService service = new PhoneBookService();

        List<SearchResult> result = service.search("john", "India");

        assertFalse(result.isEmpty());
        assertEquals("John", result.get(0).getFirstName());
    }

    @Test
    void testIndiaPhoneFormat() {
        PhoneBookService service = new PhoneBookService();

        List<SearchResult> result = service.search("101", "India");

        String phone = result.get(0).getPhone();

        assertTrue(phone.startsWith("+91"));
    }

    @Test
    void testUSPhoneFormat() {
        PhoneBookService service = new PhoneBookService();

        List<SearchResult> result = service.search("101", "US");

        String phone = result.get(0).getPhone();

        assertTrue(phone.startsWith("+1"));
    }



    @Test
    void testNoResultFound() {
        PhoneBookService service = new PhoneBookService();

        List<SearchResult> result = service.search("9999", "India");

        assertTrue(result.isEmpty());
    }

    @Test
    void testEmptySearch() {
        PhoneBookService service = new PhoneBookService();

        List<SearchResult> result = service.search("", "India");

        assertFalse(result.isEmpty());
    }

    @Test
    void testNullSearch() {
        PhoneBookService service = new PhoneBookService();

        assertThrows(Exception.class, () -> {
            service.search(null, "India");
        });
    }
}