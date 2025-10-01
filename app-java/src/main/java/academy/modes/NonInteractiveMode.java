package academy.modes;

import academy.engine.HangmanGame;

/**
 * Режим для автоматического тестирования без взаимодействия с пользователем
 * Принимает загаданное слово и последовательность догадок как аргументы
 */
public class NonInteractiveMode {
    /**
     * Запускает игру в неинтерактивном режиме
     *
     * @param word  - загаданное слово
     * @param guess - строка с буквами для проверки (имитирует ввод пользователя)
     */
    public static void run(String word, String guess) {
        // Проверяем, что слова одинаковой длины
        if (word.length() != guess.length()) {
            System.out.println("Error: Words must be same length");
            System.exit(1);
        }

        // Создаем экземпляр игры с максимальным количеством попыток 6
        HangmanGame game = new HangmanGame(word, 6);

        // Обрабатываем все буквы из строки догадок
        for (char c : guess.toCharArray()) {
            game.guess(c);
        }

        // Получаем итоговое состояние слова и выводим его
        String state = game.getCurrentState();
        String outcome = game.isWordGuessed() ? "POS" : "NEG";
        System.out.println(state + ";" + outcome);
    }
}
