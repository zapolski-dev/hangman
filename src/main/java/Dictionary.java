import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class Dictionary {

    private final List<String> loadedWords;
    private static final Random RANDOM = new Random();

    public Dictionary() {
        this("/words.txt");
    }

    public Dictionary(String resourceName) {
        if (resourceName == null || resourceName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }

        loadedWords = new ArrayList<>();

        InputStream inputStream = getClass().getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new IllegalStateException(resourceName + " not found");
        }

        try (
                InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
                BufferedReader bufferedReader = new BufferedReader(reader)
                ) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                loadedWords.add(line.strip().toUpperCase(Locale.ROOT));
            }

            if (loadedWords.isEmpty()) {
                throw new IllegalStateException(resourceName + " has no correct words");
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load dictionary", e);
        }
    }

    public String getRandomWord() {
        int randomIndex = RANDOM.nextInt(loadedWords.size());
        return loadedWords.get(randomIndex);
    }
}
