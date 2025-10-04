package academy;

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
    public static void start(String word, String guess) {

        StringBuilder result_string = new StringBuilder();
        boolean answer = true;
        for (int i = 0; i < word.length(); i++) {
            if (guess.indexOf(word.charAt(i)) != -1)
                result_string.append(word.charAt(i));
            else {
                result_string.append('*');
                answer = false;
            }
        }
        String outcome = answer ? "POS" : "NEG";
        System.out.println(result_string + ";" + outcome);
    }
}
