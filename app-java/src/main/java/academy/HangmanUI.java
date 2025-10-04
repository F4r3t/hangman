package academy;

/**
 * Класс для отрисовки виселицы в консоли
 * Рисует разные стадии в зависимости от количества ошибок
 */
public class HangmanUI {
    /**
     * Отрисовывает текущее состояние виселицы
     *
     * @param remainingAttempts - оставшиеся попытки
     * @param maxAttempts       - максимальное количество попыток
     */
    public static void render(int remainingAttempts, int maxAttempts) {
        // Вычисляем текущую стадию (сколько ошибок сделано)
        int stage = maxAttempts - remainingAttempts;
        // Рисуем соответствующую стадию виселицы
        switch (stage) {
            case 1:
                System.out.println("  +---+\n  |   |\n  O   |\n      |\n      |\n=========");
                break;
            case 2:
                System.out.println("  +---+\n  |   |\n  O   |\n  |   |\n      |\n=========");
                break;
            case 3:
                System.out.println("  +---+\n  |   |\n  O   |\n /|   |\n      |\n=========");
                break;
            case 4:
                System.out.println("  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n=========");
                break;
            case 5:
                System.out.println("  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n=========");
                break;
            case 6: // Шестая ошибка - полная фигура (проигрыш)
                System.out.println("  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n=========");
                break;
        }
    }
}
