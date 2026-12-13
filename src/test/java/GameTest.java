import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game(new SecretWord("JAVA"));
    }

    @Test
    void constructor_shouldInitializeGameCorrectly() {
        assertEquals(0, game.getMistakesCount());
        assertEquals(0, game.getUsedLetters().size());
        assertFalse(game.isGameOver());
    }

    @Test
    void constructor_shouldThrowExceptionWhenSecretWordIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(null);
        });
    }

    @Test
    void makeGuess_shouldAddCorrectLetterToUsedLetters() {
        game.makeGuess('A');
        assertTrue(game.getUsedLetters().contains('A'));
    }

    @Test
    void makeGuess_shouldRevealCorrectLetterInSecretWord() {
        game.makeGuess('A');
        assertEquals("_A_A", game.getCensoredWord());
    }

    @Test
    void makeGuess_shouldIncrementMistakesForIncorrectLetter() {
        game.makeGuess('X');
        assertEquals(1, game.getMistakesCount());
    }

    @Test
    void makeGuess_shouldNotIncrementMistakesForCorrectLetter() {
        game.makeGuess('A');
        assertEquals(0, game.getMistakesCount());
    }

    @Test
    void makeGuess_shouldNotCountRepeatedLetterTwice() {
        game.makeGuess('X');
        game.makeGuess('X');
        assertEquals(1, game.getMistakesCount());
    }

    @Test
    void makeGuess_shouldNotAddRepeatedLetterAgain() {
        game.makeGuess('X');
        game.makeGuess('X');
        assertEquals(1, game.getUsedLetters().size());
    }

    @Test
    void makeGuess_shouldIgnoreGuessAfterWin() {
        game.makeGuess('J');
        game.makeGuess('A');
        game.makeGuess('V');
        game.makeGuess('X');
        assertEquals(0, game.getMistakesCount());
        assertFalse(game.getUsedLetters().contains('X'));
    }

    @Test
    void makeGuess_shouldIgnoreGuessAfterLoss() {
        game.makeGuess('Z');
        game.makeGuess('C');
        game.makeGuess('B');
        game.makeGuess('X');
        game.makeGuess('N');
        game.makeGuess('M');
        game.makeGuess('K');
        assertEquals(6, game.getMistakesCount());
        assertFalse(game.getUsedLetters().contains('K'));
    }

    @Test
    void makeGuess_shouldThrowExceptionForNonLetter() {
        assertThrows(IllegalArgumentException.class, () -> {
            game.makeGuess('1');
        });
        assertTrue(game.getUsedLetters().isEmpty());
    }

    @Test
    void isWon_shouldReturnFalseWhenWordIsNotFullyRevealed() {
        game.makeGuess('A');
        assertFalse(game.isWon());
    }

    @Test
    void isWon_shouldReturnTrueWhenAllLettersAreRevealed() {
        game.makeGuess('J');
        game.makeGuess('A');
        game.makeGuess('V');
        assertTrue(game.isWon());
    }

    @Test
    void isLost_shouldReturnFalseWhenMistakesAreLessThanSix() {
        game.makeGuess('Z');
        game.makeGuess('C');
        game.makeGuess('B');
        game.makeGuess('X');
        game.makeGuess('N');
        assertFalse(game.isLost());
    }

    @Test
    void isLost_shouldReturnTrueWhenMistakesReachSix() {
        game.makeGuess('Z');
        game.makeGuess('C');
        game.makeGuess('B');
        game.makeGuess('X');
        game.makeGuess('N');
        game.makeGuess('M');
        assertTrue(game.isLost());
    }

    @Test
    void isGameOver_shouldReturnFalseWhenGameIsInProgress() {
        game.makeGuess('A');
        assertFalse(game.isGameOver());
    }

    @Test
    void isGameOver_shouldReturnTrueWhenPlayerWins() {
        game.makeGuess('J');
        game.makeGuess('A');
        game.makeGuess('V');
        assertTrue(game.isWon());
        assertTrue(game.isGameOver());
    }

    @Test
    void isGameOver_shouldReturnTrueWhenPlayerLoses() {
        game.makeGuess('Z');
        game.makeGuess('C');
        game.makeGuess('B');
        game.makeGuess('X');
        game.makeGuess('N');
        game.makeGuess('M');
        assertTrue(game.isLost());
        assertTrue(game.isGameOver());
    }

    @Test
    void getUsedLetters_shouldReturnUsedLettersInInsertionOrder() {
        game.makeGuess('A');
        game.makeGuess('X');
        assertIterableEquals(List.of('A', 'X'), game.getUsedLetters());
    }

    @Test
    void getUsedLetters_shouldReturnUnmodifiableSet() {
        assertThrows(UnsupportedOperationException.class, () -> {
            game.getUsedLetters().clear();
        });
    }

    @Test
    void getUsedLetters_shouldReflectNewGuesses() {
        game.makeGuess('A');
        Set<Character> withOneLetter = game.getUsedLetters();
        game.makeGuess('X');
        assertTrue(withOneLetter.contains('X'));
    }

    @Test
    void getMistakesCount_shouldReturnZeroInitially() {
        assertEquals(0, game.getMistakesCount());
    }

    @Test
    void getMistakesCount_shouldReturnCorrectMistakesCount() {
        game.makeGuess('X');
        assertEquals(1, game.getMistakesCount());
    }

    @Test
    void getCensoredWord_shouldReturnFullyCensoredWordInitially() {
        assertEquals("____", game.getCensoredWord());
    }

    @Test
    void getCensoredWord_shouldReturnUpdatedWordAfterCorrectGuess() {
        game.makeGuess('A');
        assertEquals("_A_A", game.getCensoredWord());
    }

    @Test
    void makeGuess_shouldReturnTrueWhenLetterIsCorrect() {
        assertTrue(game.makeGuess('A'));
        assertTrue(game.getUsedLetters().contains('A'));
        assertEquals("_A_A", game.getCensoredWord());
    }

    @Test
    void makeGuess_shouldReturnTrueWhenLetterIsIncorrect() {
        assertTrue(game.makeGuess('B'));
        assertTrue(game.getUsedLetters().contains('B'));
        assertEquals("____", game.getCensoredWord());
        assertEquals(1, game.getMistakesCount());
    }

    @Test
    void makeGuess_shouldReturnFalseWhenLetterIsAlreadyUsed() {
        assertTrue(game.makeGuess('A'));
        assertFalse(game.makeGuess('A'));
        assertEquals(0, game.getMistakesCount());
        assertEquals(1, game.getUsedLetters().size());
    }

    @Test
    void makeGuess_shouldReturnFalseWhenGameIsOver() {
        assertTrue(game.makeGuess('J'));
        assertTrue(game.makeGuess('V'));
        assertTrue(game.makeGuess('A'));
        assertFalse(game.makeGuess('B'));
    }
}
