import java.util.Locale;
import java.util.Scanner;

public class ConsoleReader {

    private final Scanner scanner;

    public ConsoleReader(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null");
        }
        this.scanner = scanner;
    }

    public char readLetter() {

        boolean isValid = false;
        char validLetter = 0;
        

        while (!isValid) {
            String input = scanner.nextLine().strip().toUpperCase(Locale.ROOT);

            if (input.length() != 1) {
                System.out.println("Only one letter");
                continue;
            }

            char letter = input.charAt(0);

            if (!Character.isLetter(letter)) {
                System.out.println("Input must be letter");
                continue;
            }
            
            validLetter = letter;
            isValid = true;
        }
        
        return validLetter;
    }
}
