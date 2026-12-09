import java.util.List;
import java.util.Set;

public class HangmanRenderer {

    private final List<String> hangmanStages = List.of(
            """
                      +---+
                      |   |
                          |
                          |
                          |
                          |
                    =========
                    """,
            """
                      +---+
                      |   |
                      O   |
                          |
                          |
                          |
                    =========
                    """,
            """
                      +---+
                      |   |
                      O   |
                      |   |
                          |
                          |
                    =========
                    """,
            """
                      +---+
                      |   |
                      O   |
                     /|   |
                          |
                          |
                    =========
                    """,
            """
                      +---+
                      |   |
                      O   |
                     /|\\  |
                          |
                          |
                    =========
                    """,
            """
                      +---+
                      |   |
                      O   |
                     /|\\  |
                     /    |
                          |
                    =========
                    """,
            """
                      +---+
                      |   |
                      O   |
                     /|\\  |
                     / \\  |
                          |
                    =========
                    """
    );

    public String renderHangman(int mistakes) {
        if (mistakes < 0 || mistakes > 6) {
            throw new IllegalArgumentException("Invalid mistakes count");
        }
        return hangmanStages.get(mistakes);
    }

    public String renderWord(String censoredWord) {
        if (censoredWord == null) {
            throw new IllegalArgumentException("Word cannot be null");
        }
        return censoredWord;
    }

    public String renderUsedLetters(Set<Character> usedLetters) {
        if (usedLetters == null) {
            throw new IllegalArgumentException("Letters set cannot be null");
        }
        if (usedLetters.isEmpty()) {
            return "";
        }
        StringBuilder letters = new StringBuilder();
        for (Character letter : usedLetters) {
            letters.append(letter);
        }
        return letters.toString();
    }
}
