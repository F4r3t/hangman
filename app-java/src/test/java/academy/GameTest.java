package academy;

import academy.engine.HangmanGame;
import org.junit.jupiter.api.Test;
import org.instancio.Instancio;
import org.junit.jupiter.api.BeforeEach;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Тесты для игры "Виселица" с использованием Instancio и AssertJ
 * Соответствуют шаблону из SampleTest.java
 */
public class GameTest {

    private HangmanGame game;
    private String testWord;
    private int maxAttempts;

    /**
     * Инициализация перед каждым тестом
     * Создает случайные тестовые данные с помощью Instancio
     */
    @BeforeEach
    void setUp() {
        // Генерируем случайное слово длиной от 3 до 8 букв
        testWord = Instancio.create(String.class);
        // Ограничиваем длину слова для тестов
        testWord = testWord.replaceAll("[^a-zA-Zа-яА-Я]", "").toLowerCase();
        if (testWord.length() < 3) testWord = "тест";
        if (testWord.length() > 8) testWord = testWord.substring(0, 8);

        // Генерируем случайное количество попыток от 3 до 10
        maxAttempts = Instancio.create(int.class);
        maxAttempts = Math.abs(maxAttempts % 8) + 3; // Ограничиваем от 3 до 10

        game = new HangmanGame(testWord, maxAttempts);
    }

    @Test
    void game_shouldInitializeWithCorrectState() {
        // Arrange
        String word = "компьютер";
        int attempts = 6;

        // Act
        HangmanGame newGame = new HangmanGame(word, attempts);

        // Assert
        assertThat(newGame.getWord()).isEqualTo(word.toLowerCase());
        assertThat(newGame.getMaxAttempts()).isEqualTo(attempts);
        assertThat(newGame.getRemainingAttempts()).isEqualTo(attempts);
        assertThat(newGame.getCurrentState()).isEqualTo("*".repeat(word.length()));
        assertThat(newGame.isWordGuessed()).isFalse();
    }

    @Test
    void correctGuess_shouldReturnCorrectResult() {
        // Arrange
        char firstLetter = testWord.charAt(0);

        // Act
        HangmanGame.GuessResult result = game.guess(firstLetter);

        // Assert
        assertThat(result).isEqualTo(HangmanGame.GuessResult.CORRECT);
        assertThat(game.getCurrentState()).contains(String.valueOf(firstLetter));
        assertThat(game.getRemainingAttempts()).isEqualTo(maxAttempts);
    }

    @Test
    void incorrectGuess_shouldReturnIncorrectResultAndDecreaseAttempts() {
        // Arrange
        char wrongLetter = 'ъ'; // Буква, которой скорее всего нет в слове

        // Act
        HangmanGame.GuessResult result = game.guess(wrongLetter);

        // Assert
        assertThat(result).isEqualTo(HangmanGame.GuessResult.INCORRECT);
        assertThat(game.getRemainingAttempts()).isEqualTo(maxAttempts - 1);
        assertThat(game.getCurrentState()).doesNotContain(String.valueOf(wrongLetter));
    }

    @Test
    void alreadyGuessedLetter_shouldReturnAlreadyGuessedResult() {
        // Arrange
        char letter = testWord.charAt(0);
        game.guess(letter); // Первое угадывание

        // Act
        HangmanGame.GuessResult result = game.guess(letter); // Повторное угадывание

        // Assert
        assertThat(result).isEqualTo(HangmanGame.GuessResult.ALREADY_GUESSED);
        assertThat(game.getRemainingAttempts()).isEqualTo(maxAttempts);
    }

    @Test
    void guessingAllLetters_shouldReturnWordGuessedResult() {
        // Arrange & Act
        HangmanGame.GuessResult finalResult = null;
        for (char c : testWord.toCharArray()) {
            finalResult = game.guess(c);
        }

        // Assert
        assertThat(finalResult).isEqualTo(HangmanGame.GuessResult.WORD_GUESSED);
        assertThat(game.isWordGuessed()).isTrue();
        assertThat(game.getCurrentState()).isEqualTo(testWord);
    }

    @Test
    void exceedingMaxAttempts_shouldReturnGameOverResult() {
        // Arrange
        char wrongLetter = 'ъ';

        // Act
        HangmanGame.GuessResult finalResult = null;
        for (int i = 0; i < maxAttempts; i++) {
            finalResult = game.guess(wrongLetter);
        }

        // Assert
        assertThat(finalResult).isEqualTo(HangmanGame.GuessResult.GAME_OVER);
        assertThat(game.getRemainingAttempts()).isZero();
        assertThat(game.isWordGuessed()).isFalse();
    }

    @Test
    void caseInsensitiveGuess_shouldWorkCorrectly() {
        // Arrange
        char lowerCaseLetter = testWord.charAt(0);
        char upperCaseLetter = Character.toUpperCase(lowerCaseLetter);

        // Act
        HangmanGame.GuessResult result1 = game.guess(lowerCaseLetter);
        HangmanGame newGame = new HangmanGame(testWord, maxAttempts);
        HangmanGame.GuessResult result2 = newGame.guess(upperCaseLetter);

        // Assert
        assertThat(result1).isEqualTo(HangmanGame.GuessResult.CORRECT);
        assertThat(result2).isEqualTo(HangmanGame.GuessResult.CORRECT);
        assertThat(game.getCurrentState()).isEqualTo(newGame.getCurrentState());
    }

    @Test
    void currentState_shouldMaskUnguessedLetters() {
        // Arrange
        char firstLetter = testWord.charAt(0);
        int wordLength = testWord.length();

        // Act
        game.guess(firstLetter);
        String currentState = game.getCurrentState();

        // Assert
        assertThat(currentState).hasSize(wordLength);
        assertThat(currentState.charAt(0)).isEqualTo(firstLetter);
        // Проверяем, что остальные буквы заменены на '*'
        for (int i = 1; i < wordLength; i++) {
            if (testWord.charAt(i) != firstLetter) {
                assertThat(currentState.charAt(i)).isEqualTo('*');
            }
        }
    }

    @Test
    void game_shouldHandleDifferentWordLengths() {
        // Arrange
        String[] words = {"я", "он", "дом", "тесто", "программа", "виселица"};

        for (String word : words) {
            // Act
            HangmanGame wordGame = new HangmanGame(word, 6);

            // Assert
            assertThat(wordGame.getCurrentState()).hasSize(word.length());
            assertThat(wordGame.getCurrentState()).isEqualTo("*".repeat(word.length()));
        }
    }
}
