import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class ConsoleReaderTest {

    @Test
    void readLetter_shouldReturnUppercaseLetter() {
        Scanner scanner = new Scanner("a");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldReturnUppercaseLetterWhenInputIsAlreadyUppercase() {
        Scanner scanner = new Scanner("A");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldTrimWhitespace() {
        Scanner scanner = new Scanner(" A ");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldReturnRussianLetter() {
        Scanner scanner = new Scanner("я");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('Я', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldRetryWhenInputIsEmpty() {
        Scanner scanner = new Scanner("\nA");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldRetryWhenInputContainsOnlyWhitespace() {
        Scanner scanner = new Scanner("   \nA");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldRetryWhenInputContainsMultipleLetters() {
        Scanner scanner = new Scanner("JAVA\nA");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldRetryWhenInputContainsLetterAndDigit() {
        Scanner scanner = new Scanner("A1\nB");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('B', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldRetryWhenInputIsDigit() {
        Scanner scanner = new Scanner("5\nA");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldRetryWhenInputIsSpecialCharacter() {
        Scanner scanner = new Scanner("@\nA");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void readLetter_shouldRetryWhenInputIsPunctuation() {
        Scanner scanner = new Scanner("!\nA");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
    }

    @Test
    void constructor_shouldThrowExceptionWhenScannerIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            ConsoleReader consoleReader = new ConsoleReader(null);
        });
    }

    @Test
    void readLetter_shouldReadNextInputAfterPreviousRead() {
        Scanner scanner = new Scanner("a\nb");
        ConsoleReader consoleReader = new ConsoleReader(scanner);
        assertEquals('A', consoleReader.readLetter());
        assertEquals('B', consoleReader.readLetter());
    }
}
