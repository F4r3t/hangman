package academy.engine;

import java.util.HashSet;
import java.util.Set;

/**
 * Класс, содержащий основную логику игры "Виселица"
 * Управляет состоянием игры, проверяет догадки, отслеживает прогресс
 */
public class HangmanGame {
    private final String word;           // Загаданное слово
    private final Set<Character> guessedLetters;  // Множество угаданных букв
    private final int maxAttempts;       // Максимальное количество попыток
    private int failedAttempts;          // Количество неудачных попыток

    /**
     * Конструктор игры
     *
     * @param word        - загаданное слово
     * @param maxAttempts - максимальное количество попыток
     */
    public HangmanGame(String word, int maxAttempts) {
        this.word = word.toLowerCase();  // Приводим слово к нижнему регистру
        this.maxAttempts = maxAttempts;
        this.guessedLetters = new HashSet<>();
        this.failedAttempts = 0;
    }

    /**
     * Обрабатывает попытку угадать букву
     *
     * @param letter - буква, которую ввел пользователь
     * @return результат попытки
     */
    public GuessResult guess(char letter) {
        // Приводим букву к нижнему регистру для регистронезависимого сравнения
        letter = Character.toLowerCase(letter);

        // Проверяем, не угадывали ли уже эту букву
        if (guessedLetters.contains(letter)) {
            return GuessResult.ALREADY_GUESSED;
        }

        // Добавляем букву в множество угаданных
        guessedLetters.add(letter);

        // Проверяем, есть ли такая буква в загаданном слове
        if (word.indexOf(letter) >= 0) {
            // Если буква есть, проверяем, угадано ли всё слово
            if (isWordGuessed()) {
                return GuessResult.WORD_GUESSED;
            }
            return GuessResult.CORRECT;
        } else {
            // Если буквы нет, увеличиваем счетчик неудачных попыток
            failedAttempts++;
            // Проверяем, не закончились ли попытки
            if (failedAttempts >= maxAttempts) {
                return GuessResult.GAME_OVER;
            }
            return GuessResult.INCORRECT;
        }
    }

    /**
     * Проверяет, угадано ли всё слово
     *
     * @return true если все буквы слова угаданы
     */
    public boolean isWordGuessed() {
        // Проходим по всем буквам слова и проверяем, угаданы ли они
        for (char c : word.toCharArray()) {
            if (!guessedLetters.contains(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Возвращает загаданное слово
     */
    public String getWord() {
        return word;
    }

    /**
     * Возвращает текущее состояние угадывания слова
     * Угаданные буквы показываются, неугаданные заменены на '*'
     *
     * @return строка вида "****о**н*"
     */
    public String getCurrentState() {
        StringBuilder sb = new StringBuilder();
        for (char c : word.toCharArray()) {
            if (guessedLetters.contains(c)) {
                sb.append(c);  // Показываем угаданную букву
            } else {
                sb.append('*'); // Скрываем неугаданную букву
            }
        }
        return sb.toString();
    }

    /**
     * Возвращает количество оставшихся попыток
     */
    public int getRemainingAttempts() {
        return maxAttempts - failedAttempts;
    }

    /**
     * Возвращает максимальное количество попыток
     */
    public int getMaxAttempts() {
        return maxAttempts;
    }

    /**
     * Перечисление возможных результатов попытки угадать букву
     */
    public enum GuessResult {
        CORRECT,        // Буква угадана верно
        INCORRECT,      // Буква не угадана
        ALREADY_GUESSED, // Буква уже угадывалась ранее
        WORD_GUESSED,   // Все слово угадано
        GAME_OVER       // Закончились попытки
    }
}
