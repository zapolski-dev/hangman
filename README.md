# Hangman Game

A console-based Hangman game written in Java.

The player tries to guess a hidden word by entering letters one at a time. Each incorrect guess brings the player closer to losing the game.

## Features

- Random word selection from a dictionary.
- Input validation (letters only).
- Support for uppercase and lowercase letters.
- Support for English and Russian letters.
- Tracking of previously used letters.
- Prevention of repeated guesses.
- Visual Hangman stages.
- Win and lose conditions.
- Unit tests using JUnit 5.

## Technologies

- **Java 21**
- **Maven**
- **JUnit 5**
- **Git**

## Project Structure

```text
hangman-game/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Main.java
│   │   │   ├── Game.java
│   │   │   ├── Dictionary.java
│   │   │   ├── SecretWord.java
│   │   │   ├── ConsoleReader.java
│   │   │   └── HangmanRenderer.java
│   │   └── resources/
│   │       └── words.txt
│   └── test/
│       ├── java/
│       │   ├── GameTest.java
│       │   ├── DictionaryTest.java
│       │   ├── SecretWordTest.java
│       │   ├── ConsoleReaderTest.java
│       │   └── HangmanRenderTest.java
│       └── resources/
├── pom.xml
└── README.md
```

## How to Run

### Requirements
- Java 21 or later
- Maven 3.8 or later

### Run Tests

```bash
mvn clean test
```

### Start the Game

```bash
mvn exec:java -Dexec.mainClass="Main"
```

## How to Play

1. Start the application.
2. The game randomly selects a word from the dictionary.
3. Enter one letter at a time.
4. Correct guesses reveal the letter in the hidden word.
5. Incorrect guesses increase the mistake counter.
6. Previously used letters cannot be guessed again. The game notifies the player about repeated guesses.
7. Guess the entire word before reaching 6 mistakes to win.

## Game Rules

- Maximum number of incorrect guesses: **6**.
- Only letters are accepted.
- Previously used letters cannot be guessed again.
- Repeated guesses do not increase the mistake counter.
- The game ends when all letters are revealed or the maximum number of mistakes is reached.

## Architecture

The project follows a simple separation of responsibilities:

| Class | Responsibility |
|---|---|
| `Main` | Application entry point and component integration |
| `Game` | Game state and business logic |
| `Dictionary` | Loading words and selecting a random word |
| `SecretWord` | Managing the hidden word and revealed letters |
| `ConsoleReader` | Reading and validating user input |
| `HangmanRenderer` | Rendering the Hangman stages and game state |

## Testing

The project uses JUnit 5 to test individual components.

Tests cover:

- Word selection and dictionary loading.
- Letter guessing and word revealing.
- Game state transitions.
- Input validation.
- Hangman rendering.

---

## Project Origin

This project was developed as a learning project based on the Hangman assignment from [Sergey Zhukov's Java Backend Learning Course](https://zhukovsd.github.io/java-backend-learning-course/projects/hangman/).

The implementation, class structure, game logic, and unit tests were written independently.

**Author:** [zapolski-dev](https://github.com/zapolski-dev)