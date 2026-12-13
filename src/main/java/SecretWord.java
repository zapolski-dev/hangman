import java.util.HashSet;
import java.util.Set;

public class SecretWord {

    private final String word;
    private final Set<Character> openLetters = new HashSet<>();

    public SecretWord(String word) {
        if (word == null || word.isBlank()) {
            throw new IllegalArgumentException("Word cannot be null or blank");
        }
        this.word = word.toUpperCase();
    }

    public String getCensoredWord() {
        StringBuilder censoredWord = new StringBuilder(word.length());
        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);
            if (openLetters.contains(Character.toUpperCase(letter))) {
                censoredWord.append(letter);
            } else {
                censoredWord.append("_");
            }
        }
        return censoredWord.toString();
    }

    public boolean isAllLettersOpen() {
        return !getCensoredWord().contains("_");
    }

    public boolean guessLetter(Character letter) {
        if (letter == null || !Character.isLetter(letter)) {
            throw new IllegalArgumentException("Invalid letter");
        }
        if (word.contains(letter.toString().toUpperCase())) {
            openLetters.add(Character.toUpperCase(letter));
            return true;
        }
        return false;
    }
}
