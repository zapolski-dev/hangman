import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DictionaryTest {

    @Test
    void getRandomWord_shouldReturnWordFromLoadedDictionary() {
        Dictionary dictionary = new Dictionary("/dictionary-test.txt");
        List<String> testWords = List.of("JAVA", "PYTHON", "GOLANG");
        String randomWord = dictionary.getRandomWord();
        assertTrue(testWords.contains(randomWord));
    }

    @Test
    void constructor_shouldThrowExceptionWhenResourceDoesNotExist() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> new Dictionary("/missing-dictionary.txt")
        );
        assertTrue(exception.getMessage().contains("/missing-dictionary.txt"));
    }

    @Test
    void constructor_shouldThrowExceptionWhenDictionaryIsEmpty() {
        assertThrows(IllegalStateException.class, () -> {
            new Dictionary("/empty-dictionary.txt");
        });
    }

    @Test
    void constructor_shouldThrowExceptionWhenDictionaryContainsOnlyBlankLines() {
        assertThrows(IllegalStateException.class, () -> {
            new Dictionary("/blank-dictionary.txt");
        });
    }

    @Test
    void getRandomWord_shouldReturnTheOnlyWordWhenDictionaryContainsOneWord() {
        Dictionary dictionary = new Dictionary("/single-word.txt");
        String firstTry = dictionary.getRandomWord();
        String secondTry = dictionary.getRandomWord();
        assertEquals("JAVA", firstTry);
        assertEquals("JAVA", secondTry);
    }

    @Test
    void constructor_shouldThrowExceptionWhenResourceNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Dictionary(null);
        });
    }

    @Test
    void constructor_shouldThrowExceptionWhenResourceNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Dictionary("");
        });
    }

    @Test
    void constructor_shouldThrowExceptionWhenResourceNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Dictionary("  ");
        });
    }
}
