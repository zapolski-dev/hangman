import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ConsoleReader consoleReader = new ConsoleReader(scanner);

        Dictionary dictionary = new Dictionary();
        String word = dictionary.getRandomWord();

        SecretWord secretWord = new SecretWord(word);

        Game game = new Game(secretWord);

        HangmanRenderer hangmanRenderer = new HangmanRenderer();

        while (!game.isGameOver()) {

            System.out.println(hangmanRenderer.renderHangman(game.getMistakesCount()));
            System.out.println(hangmanRenderer.renderWord(game.getCensoredWord()));
            System.out.println("Used letters: " + hangmanRenderer.renderUsedLetters(game.getUsedLetters()));

            System.out.println("Enter a letter:");

            if (!game.makeGuess(consoleReader.readLetter())) {
                System.out.println("You have already used this letter!");
            }
        }

        System.out.println(hangmanRenderer.renderHangman(game.getMistakesCount()));
        System.out.println("Used letters: " + hangmanRenderer.renderUsedLetters(game.getUsedLetters()));
        System.out.println("Word: " + word);
        if (game.isWon()) {
            System.out.println("WIN!");
        } else if (game.isLost()) {
            System.out.println("LOSE!");
        }
    }
}
