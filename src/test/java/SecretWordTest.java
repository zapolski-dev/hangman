import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SecretWordTest {

    private SecretWord word;

    @BeforeEach
    void setUp() {
        word = new SecretWord("JAVA");
    }

    @Test
    void constructor_shouldRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new SecretWord(null);
        });
    }

    @Test
    void constructor_shouldRejectBlank() {
        assertThrows(IllegalArgumentException.class, () -> {
            new SecretWord(" ");
        });
    }

    @Test
    void constructor_shouldRejectEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new SecretWord("");
        });
    }

    @Test
    void getCensoredWord_returnCensoredWord() {
        assertEquals("____", word.getCensoredWord());
    }

    @Test
    void getCensoredWord_returnCensoredWordAfterGuessUpperCaseLetter() {
        word.guessLetter('A');
        assertEquals("_A_A", word.getCensoredWord());
    }

    @Test
    void getCensoredWord_returnCensoredWordAfterGuessUpperCaseLetterAgain() {
        word.guessLetter('A');
        word.guessLetter('A');
        assertEquals("_A_A", word.getCensoredWord());
    }

    @Test
    void getCensoredWord_returnCensoredWordAfterGuessLowerCaseLetter() {
        word.guessLetter('a');
        assertEquals("_A_A", word.getCensoredWord());
    }

    @Test
    void getCensoredWord_returnCensoredWordAfterGuessAbsentLetter() {
        word.guessLetter('Z');
        assertEquals("____", word.getCensoredWord());
    }

    @Test
    void isAllLettersOpen_returnTrue() {
        word.guessLetter('J');
        word.guessLetter('A');
        word.guessLetter('V');
        assertTrue(word.isAllLettersOpen());
    }

    @Test
    void isAllLettersOpen_returnFalse() {
        word.guessLetter('J');
        word.guessLetter('V');
        assertFalse(word.isAllLettersOpen());
    }

    @Test
    void guessLetter_shouldRejectBlank() {
        assertThrows(IllegalArgumentException.class, () -> {
            word.guessLetter(' ');
        });
    }

    @Test
    void guessLetter_shouldRejectNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            word.guessLetter('1');
        });
    }

    @Test
    void guessLetter_shouldRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            word.guessLetter(null);
        });
    }

    @Test
    void guessLetter_shouldReturnTrueIfLetterInWord() {
        assertTrue(word.guessLetter('A'));
        assertEquals("_A_A", word.getCensoredWord());
    }

    @Test
    void guessLetter_shouldReturnFalseIfLetterNotInWord() {
        assertFalse(word.guessLetter('X'));
        assertEquals("____", word.getCensoredWord());
    }
}
