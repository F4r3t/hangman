package academy;

import java.util.Scanner;
import java.util.Random;

public class InteractiveMode {

    public static void start() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Добро пожаловать в игру 'Виселица'!");
        System.out.println("===================================");

        // Выбор категории
        WordCategoryAndDictionary category = selectCategory(scan);

        // Выбор сложности
        Difficulty difficulty = selectDifficulty(scan);

        // Выбор случайного слова из выбранной категории
        String word = selectRandomWord(category);

        System.out.println("\nНастройки игры:");
        System.out.println("Категория: " + category.getName());
        System.out.println("Сложность: " + difficulty.getDescription());
        System.out.println("Количество попыток: " + difficulty.getMaxAttempts());
        System.out.println("===================================");

        // Создаем игру с выбранными настройками
        GameEngine game = new GameEngine(word, difficulty, category);

        // Основной игровой цикл
        while (true) {
            // Отображаем текущее состояние игры
            displayGameState(game);

            System.out.print("Введите букву или 'подсказка' для помощи: ");
            String input = scan.nextLine().toLowerCase().trim();
            System.out.println();

            // Обработка специальных команд
            if (input.equals("подсказка")) {
                handleHintCommand(game);
                continue;
            }

            if (input.equals("выход") || input.equals("exit")) {
                System.out.println("Игра завершена. Загаданное слово: " + game.getWord());
                break;
            }

            // Валидация ввода
            if (input.length() != 1) {
                System.out.println("Ошибка: Пожалуйста, введите только одну букву!");
                continue;
            }

            char letter = input.charAt(0);
            if (!Character.isLetter(letter) || !isRussianLetter(letter)) {
                System.out.println("Ошибка: Пожалуйста, введите русскую букву!");
                continue;
            }

            GameEngine.GuessResult result = game.guess(letter);
            handleGuessResult(result, game, letter);

            // Проверяем условия завершения игры
            if (result == GameEngine.GuessResult.WORD_GUESSED ||
                result == GameEngine.GuessResult.GAME_OVER) {
                break;
            }
        }
        scan.close();
    }

    /**
     * Обрабатывает команду подсказки
     */
    private static void handleHintCommand(GameEngine game) {
        if (!game.isHintAvailable()) {
            System.out.println("К сожалению, для этого слова нет специальной подсказки.");
            return;
        }

        if (game.isHintUsed()) {
            System.out.println("Вы уже использовали подсказку в этой игре!");
            return;
        }

        String hint = game.useHint();
        System.out.println("\n💡 Подсказка: " + hint);
        System.out.println("(подсказка использована, повторно недоступна)");
    }


    /**
     * Отображает текущее состояние игры
     */
    private static void displayGameState(GameEngine game) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Категория: " + game.getCategory().getName());
        System.out.println("Слово: " + game.getCurrentState());
        System.out.println("Осталось попыток: " + game.getRemainingAttempts() + "/" + game.getMaxAttempts());

        // Отображаем использованные и неиспользованные буквы
        String usedLetters = game.getUsedLetters();
        String unusedLetters = game.getUnusedLetters();

        System.out.println("Использованные буквы: " + (usedLetters.isEmpty() ? "нет" : usedLetters));
        System.out.println("Доступные буквы: " + unusedLetters);

        // Отображаем виселицу
        HangmanUI.render(game.getRemainingAttempts(), game.getMaxAttempts());
        System.out.println("=".repeat(50));
    }

    /**
     * Обрабатывает результат попытки угадать букву
     */
    private static void handleGuessResult(GameEngine.GuessResult result, GameEngine game, char letter) {
        switch (result) {
            case CORRECT:
                System.out.println("✓ Верно! Буква '" + letter + "' есть в слове.");
                break;
            case INCORRECT:
                System.out.println("✗ Неверно! Буквы '" + letter + "' нет в слове.");
                break;
            case ALREADY_GUESSED:
                System.out.println("⚠ Вы уже угадывали букву '" + letter + "'");
                break;
            case WORD_GUESSED:
                System.out.println("\n🎉 Поздравляем! Вы угадали слово: " + game.getWord());
                break;
            case GAME_OVER:
                System.out.println("\n💀 Игра окончена! Загаданное слово было: " + game.getWord());
                break;
        }
    }

    /**
     * Выбор категории слов
     */
    private static WordCategoryAndDictionary selectCategory(Scanner scanner) {
        System.out.println("\nВыберите категорию слов:");
        WordCategoryAndDictionary[] categories = WordCategoryAndDictionary.values();

        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i].getName() +
                " (" + categories[i].getWords().length + " слов)");
        }
        System.out.println((categories.length + 1) + ". Случайная категория");

        System.out.print("Ваш выбор (1-" + (categories.length + 1) + "): ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice >= 1 && choice <= categories.length) {
                return categories[choice - 1];
            } else if (choice == categories.length + 1) {
                return WordCategoryAndDictionary.getRandomCategory();
            }
        } catch (NumberFormatException e) {
            // Проигнорируем и выберем случайную категорию
        }

        System.out.println("Будет выбрана случайная категория.");
        return WordCategoryAndDictionary.getRandomCategory();
    }

    /**
     * Выбор уровня сложности
     */
    private static Difficulty selectDifficulty(Scanner scanner) {
        System.out.println("\nВыберите уровень сложности:");
        Difficulty[] difficulties = Difficulty.values();

        for (int i = 0; i < difficulties.length; i++) {
            System.out.println((i + 1) + ". " + difficulties[i].getDescription() +
                " (" + difficulties[i].getMaxAttempts() + " попыток)");
        }
        System.out.println((difficulties.length + 1) + ". Случайная сложность");

        System.out.print("Ваш выбор (1-" + (difficulties.length + 1) + "): ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice >= 1 && choice <= difficulties.length) {
                return difficulties[choice - 1];
            } else if (choice == difficulties.length + 1) {
                return getRandomDifficulty();
            }
        } catch (NumberFormatException e) {
            // Проигнорируем и выберем случайную сложность
        }

        System.out.println("Будет выбрана случайная сложность.");
        return getRandomDifficulty();
    }

    /**
     * Выбирает случайное слово из категории
     */
    protected static String selectRandomWord(WordCategoryAndDictionary category) {
        String[] words = category.getWords();
        Random random = new Random();
        return words[random.nextInt(words.length)];
    }

    /**
     * Возвращает случайный уровень сложности
     */
    private static Difficulty getRandomDifficulty() {
        Difficulty[] difficulties = Difficulty.values();
        Random random = new Random();
        return difficulties[random.nextInt(difficulties.length)];
    }

    /**
     * Проверяет, является ли буква русской
     */
    private static boolean isRussianLetter(char c) {
        return (c >= 'а' && c <= 'я') || c == 'ё';
    }
}
