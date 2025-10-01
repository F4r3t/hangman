package academy.modes;

import academy.engine.HangmanGame;
import academy.engine.HangmanRenderer;

import java.util.Scanner;
import java.util.Random;

/**
 * Интерактивный режим игры с взаимодействием через консоль
 * Пользователь вводит буквы по одной, игра показывает прогресс
 */
public class InteractiveMode {
    // Словарь слов для загадывания
    private static final String[] WORDS = {
        "компьютер", "программа", "виселица", "джава", "машина"
    };

    /**
     * Запускает интерактивный режим игры
     */
    public static void run() {
        // Выбираем случайное слово из словаря
        String word = selectRandomWord();
        // Создаем экземпляр игры
        HangmanGame game = new HangmanGame(word, 6);
        // Создаем сканер для чтения ввода пользователя
        Scanner scan = new Scanner(System.in);

        // Приветствие и правила игры
        System.out.println("Добро пожаловать в игру 'Виселица'!");
        System.out.println("У вас есть " + game.getMaxAttempts() + " попыток.");

        // Основной игровой цикл
        while (true) {
            // Показываем текущее состояние
            System.out.println("\nТекущее состояние: " + game.getCurrentState());
            System.out.println("Осталось попыток: " + game.getRemainingAttempts());
            System.out.print("Введите букву: ");

            // Читаем ввод пользователя
            String input = scan.nextLine().toLowerCase();

            // Проверяем корректность ввода
            if (input.length() != 1) {
                System.out.println("Пожалуйста, введите только одну букву!");
                continue; // Переходим к следующей итерации цикла
            }

            char letter = input.charAt(0);
            if (!Character.isLetter(letter)) {
                System.out.println("Пожалуйста, введите букву!");
                continue;
            }

            // Обрабатываем попытку угадать букву
            HangmanGame.GuessResult result = game.guess(letter);

            // Обрабатываем результат попытки
            switch (result) {
                case CORRECT:
                    System.out.println("Верно! Буква '" + letter + "' есть в слове.");
                    break;
                case INCORRECT:
                    System.out.println("Неверно! Буквы '" + letter + "' нет в слове.");
                    // Показываем виселицу с учетом оставшихся попыток
                    HangmanRenderer.render(game.getRemainingAttempts(), game.getMaxAttempts());
                    break;
                case ALREADY_GUESSED:
                    System.out.println("Вы уже угадывали букву '" + letter + "'");
                    break;
                case WORD_GUESSED:
                    System.out.println("Поздравляем! Вы угадали слово: " + game.getWord());
                    return; // Завершаем игру
                case GAME_OVER:
                    System.out.println("Игра окончена! Загаданное слово было: " + game.getWord());
                    return; // Завершаем игру
            }
        }
    }

    /**
     * Выбирает случайное слово из словаря
     *
     * @return случайное слово
     */
    private static String selectRandomWord() {
        Random random = new Random();
        return WORDS[random.nextInt(WORDS.length)];
    }
}
