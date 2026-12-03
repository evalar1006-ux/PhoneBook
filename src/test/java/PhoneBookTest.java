// PhoneBookTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.PhoneBook;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {
    private PhoneBook phoneBook;

    @BeforeEach
    void setUp() {
        phoneBook = new PhoneBook();
    }

    @Test
    void addReturnsOneForFirstContact() {
        assertEquals(1, phoneBook.add("Alice", "123"));
    }

    @Test
    void addReturnsUpdatedCount() {
        phoneBook.add("Alice", "123");
        phoneBook.add("Bob", "456");
        assertEquals(3, phoneBook.add("Carol", "789"));
    }

    @Test
    void addDoesNotDuplicateNames() {
        phoneBook.add("Alice", "123");
        assertEquals(1, phoneBook.add("Alice", "999"));
    }
    // добавляем в PhoneBookTest
    @Test
    void findByNumberReturnsName() {
        phoneBook.add("Alice", "123");
        assertEquals("Alice", phoneBook.findByNumber("123"));
    }

    @Test
    void findByNumberReturnsNullForUnknownNumber() {
        assertNull(phoneBook.findByNumber("000"));
    }
    @Test
    void findByNameReturnsNumber() {
        phoneBook.add("Alice", "123");
        assertEquals("123", phoneBook.findByName("Alice"));
    }

    @Test
    void findByNameReturnsNullForUnknownName() {
        assertNull(phoneBook.findByName("Unknown"));
    }
    @Test
    void printAllNamesPrintsInAlphabeticalOrder() {
        phoneBook.add("Carol", "3");
        phoneBook.add("Alice", "1");
        phoneBook.add("Bob", "2");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        phoneBook.printAllNames();
        System.setOut(System.out);

        String result = out.toString().replace("\r\n", "\n").trim();
        assertEquals("Alice\nBob\nCarol", result);
    }
}