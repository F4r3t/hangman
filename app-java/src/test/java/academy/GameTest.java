package academy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Обновленные тесты с учетом новых функций
 */
public class GameTest {

    private GameEngine game;
    private WordCategory category;
    private Difficulty difficulty;

    @BeforeEach
    void setUp() {
        category = WordCategory.ANIMALS;
        difficulty = Difficulty.MEDIUM;
        String testWord = "кот";
        game = new GameEngine(testWord, difficulty, category);
    }

    @Test
    void game_shouldInitializeWithCategoryAndDifficulty() {
        // Arrange
        String word = "собака";
        WordCategory category = WordCategory.ANIMALS;
        Difficulty difficulty = Difficulty.HARD;

        // Act
        GameEngine newGame = new GameEngine(word, difficulty, category);

        // Assert
        assertThat(newGame.getWord()).isEqualTo(word.toLowerCase());
        assertThat(newGame.getCategory()).isEqualTo(category);
        assertThat(newGame.getDifficulty()).isEqualTo(difficulty);
        assertThat(newGame.getMaxAttempts()).isEqualTo(difficulty.getMaxAttempts());
    }

    @Test
    void usedLetters_shouldTrackAllGuessedLetters() {
        // Arrange
        char letter1 = 'к';
        char letter2 = 'о';
        char wrongLetter = 'я';

        // Act
        game.guess(letter1);
        game.guess(letter2);
        game.guess(wrongLetter);
        String usedLetters = game.getUsedLetters();

        // Assert
        assertThat(usedLetters).contains("к", "о", "я");
    }

    @Test
    void unusedLetters_shouldShowAvailableLetters() {
        // Arrange
        char letter = 'к';

        // Act
        game.guess(letter);
        String unusedLetters = game.getUnusedLetters();

        // Assert
        assertThat(unusedLetters).doesNotContain("к");
        assertThat(unusedLetters).contains("а", "б", "в");
    }

    @Test
    void difficulty_shouldAffectMaxAttempts() {
        // Arrange
        String word = "тест";

        // Act
        GameEngine easyGame = new GameEngine(word, Difficulty.EASY, WordCategory.ANIMALS);
        GameEngine hardGame = new GameEngine(word, Difficulty.HARD, WordCategory.ANIMALS);

        // Assert
        assertThat(easyGame.getMaxAttempts()).isEqualTo(8);
        assertThat(hardGame.getMaxAttempts()).isEqualTo(4);
        assertThat(easyGame.getMaxAttempts()).isGreaterThan(hardGame.getMaxAttempts());
    }

    @Test
    void wordCategories_shouldHaveValidWords() {
        // Arrange
        WordCategory[] categories = WordCategory.values();

        // Assert
        for (WordCategory category : categories) {
            assertThat(category.getWords().length).isGreaterThan(0);
            for (String word : category.getWords()) {
                assertThat(word).isNotBlank();
                assertThat(word).isLowerCase();
            }
        }
    }
}
