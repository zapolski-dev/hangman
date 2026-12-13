import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class Game {

    private final SecretWord secretWord;
    private final Set<Character> usedLetters;
    private int mistakesCount;

    public Game(SecretWord secretWord) {
        if (secretWord == null) {
            throw new IllegalArgumentException("Secret word cannot be null");
        }
        this.secretWord = secretWord;
        usedLetters = new LinkedHashSet<>();
        mistakesCount = 0;
    }

    public boolean makeGuess(char letter) {
        if (isGameOver() || usedLetters.contains(letter)) {
            return false;
        }

        if (!Character.isLetter(letter)) {
            throw new IllegalArgumentException("Invalid letter");
        }

        usedLetters.add(letter);

        if (!secretWord.guessLetter(letter)) {
            mistakesCount++;
        }
        return true;
    }

    public boolean isWon() {
        return secretWord.isAllLettersOpen();
    }

    public boolean isLost() {
        return mistakesCount >= 6;
    }

    public boolean isGameOver() {
        return isWon() || isLost();
    }

    public Set<Character> getUsedLetters() {
        Set<Character> unmodifiableUsedLetters = Collections
                .unmodifiableSet(usedLetters);
        return unmodifiableUsedLetters;
    }

    public int getMistakesCount() {
        return mistakesCount;
    }

    public String getCensoredWord() {
        return secretWord.getCensoredWord();
    }
}
