package academy;

import java.util.HashSet;
import java.util.Set;

/**
 * Улучшенный класс игры с поддержкой сложности, категорий, отслеживания букв и подсказок
 */
public class GameEngine {
    private final String word;
    private final Set<Character> guessedLetters;
    private final Set<Character> allGuessedLetters;
    private final Difficulty difficulty;
    private final WordCategoryAndDictionary category;
    private int failedAttempts;
    private boolean hintUsed = false;

    public GameEngine(String word, Difficulty difficulty, WordCategoryAndDictionary category) {
        validateWord(word);
        this.word = word.toLowerCase();
        this.difficulty = difficulty;
        this.category = category;
        this.guessedLetters = new HashSet<>();
        this.allGuessedLetters = new HashSet<>();
        this.failedAttempts = 0;
    }

    // Старый конструктор для обратной совместимости
    public GameEngine(String word, int maxAttempts) {
        this(word, Difficulty.MEDIUM, WordCategoryAndDictionary.ANIMALS);
    }

    private void validateWord(String word) {
        if (word == null || word.trim().isEmpty()) {
            throw new IllegalArgumentException("Слово не может быть пустым");
        }
        if (word.length() < 2 || word.length() > 20) {
            throw new IllegalArgumentException("Длина слова должна быть от 2 до 20 символов");
        }
        if (!word.matches("[а-яёА-ЯЁ]+")) {
            throw new IllegalArgumentException("Слово должно содержать только русские буквы");
        }
    }

    public GuessResult guess(char letter) {
        letter = Character.toLowerCase(letter);
        allGuessedLetters.add(letter);

        if (guessedLetters.contains(letter)) {
            return GuessResult.ALREADY_GUESSED;
        }

        guessedLetters.add(letter);

        if (word.indexOf(letter) >= 0) {
            if (isWordGuessed()) {
                return GuessResult.WORD_GUESSED;
            }
            return GuessResult.CORRECT;
        } else {
            failedAttempts++;
            if (failedAttempts >= difficulty.getMaxAttempts()) {
                return GuessResult.GAME_OVER;
            }
            return GuessResult.INCORRECT;
        }
    }

    public boolean isWordGuessed() {
        for (char c : word.toCharArray()) {
            if (!guessedLetters.contains(c)) {
                return false;
            }
        }
        return true;
    }

    public String getWord() {
        return word;
    }

    public String getCurrentState() {
        StringBuilder sb = new StringBuilder();
        for (char c : word.toCharArray()) {
            if (guessedLetters.contains(c)) {
                sb.append(c);
            } else {
                sb.append('*');
            }
        }
        return sb.toString();
    }

    public int getRemainingAttempts() {
        return difficulty.getMaxAttempts() - failedAttempts;
    }

    public int getMaxAttempts() {
        return difficulty.getMaxAttempts();
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public WordCategoryAndDictionary getCategory() {
        return category;
    }


    /**
     * Возвращает строку с использованными буквами русского алфавита
     */
    public String getUsedLetters() {
        StringBuilder used = new StringBuilder();
        String russianAlphabet = "абвгдежзийклмнопрстуфхцчшщъыьэюя";

        for (char c : russianAlphabet.toCharArray()) {
            if (allGuessedLetters.contains(c)) {
                if (!used.isEmpty()) used.append(", ");
                used.append(c);
            }
        }

        return used.toString();
    }

    /**
     * Возвращает строку с неиспользованными буквами русского алфавита
     */
    public String getUnusedLetters() {
        StringBuilder unused = new StringBuilder();
        String russianAlphabet = "абвгдежзийклмнопрстуфхцчшщъыьэюя";

        for (char c : russianAlphabet.toCharArray()) {
            if (!allGuessedLetters.contains(c)) {
                if (!unused.isEmpty()) unused.append(", ");
                unused.append(c);
            }
        }
        return unused.toString();
    }

    /**
     * Использовать подсказку для текущего слова
     */
    public String useHint() {
        if (hintUsed) {
            return "Вы уже использовали подсказку в этой игре!";
        }
        hintUsed = true;
        return HintSystem.getHint(word);
    }

    /**
     * Проверяет, использовалась ли уже подсказка
     */
    public boolean isHintUsed() {
        return hintUsed;
    }

    /**
     * Проверяет, доступна ли подсказка для текущего слова
     */
    public boolean isHintAvailable() {
        return HintSystem.hasHint(word);
    }

    public enum GuessResult {
        CORRECT, INCORRECT, ALREADY_GUESSED, WORD_GUESSED, GAME_OVER
    }
}
