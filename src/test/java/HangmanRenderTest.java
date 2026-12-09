import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class HangmanRenderTest {

    private HangmanRenderer hangmanRenderer;

    @BeforeEach
    void setUp() {
        hangmanRenderer = new HangmanRenderer();
    }

    @Test
    void renderHangman_shouldRejectLessThanZero() {
        assertThrows(IllegalArgumentException.class, () -> {hangmanRenderer.renderHangman(-1);
        });
    }

    @Test
    void renderHangman_shouldRejectMoreThanSix() {
        assertThrows(IllegalArgumentException.class, () -> {hangmanRenderer.renderHangman(7);
        });
    }

    @Test
    void renderHangman_returnArtByIndexZero() {
        assertFalse(hangmanRenderer.renderHangman(0).isEmpty());
    }

    @Test
    void renderHangman_returnArtByIndexSix() {
        assertFalse(hangmanRenderer.renderHangman(6).isEmpty());
    }

    @Test
    void renderHangman_returnDiffByDiffIndex() {
        assertNotEquals(hangmanRenderer.renderHangman(0),
                        hangmanRenderer.renderHangman(6));
    }

    @Test
    void renderWord_returnOpenLetters() {
        assertEquals("JAVA", hangmanRenderer.renderWord("JAVA"));
    }

    @Test
    void renderWord_returnOpenAndClosedLetters() {
        assertEquals("J_V_", hangmanRenderer.renderWord("J_V_"));
    }

    @Test
    void renderWord_ShouldRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            hangmanRenderer.renderWord(null);
        });
    }

    @Test
    void renderUsedLetters_ShouldRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            hangmanRenderer.renderUsedLetters(null);
        });
    }

    @Test
    void renderUsedLetters_ReturnBlankIfSetIsEmpty() {
        assertEquals("", hangmanRenderer.renderUsedLetters(new HashSet<>()));
    }

    @Test
    void renderUsedLetters_ReturnLettersInString() {
        Set<Character> letters = new LinkedHashSet<>();
        letters.add('A');
        letters.add('B');
        letters.add('C');
        assertEquals("ABC", hangmanRenderer.renderUsedLetters(letters));
    }

    @Test
    void renderUsedLetters_ReturnOneLetter() {
        Set<Character> letters = new LinkedHashSet<>();
        letters.add('A');
        assertEquals("A", hangmanRenderer.renderUsedLetters(letters));
    }
}
