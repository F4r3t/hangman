package academy;

import java.util.HashMap;
import java.util.Map;

/**
 * Система подсказок для слов
 */
public class HintSystem {
    private static final Map<String, String> HINTS = new HashMap<>();

    static {
        // Подсказки для различных слов
        HINTS.put("бабушка", "близкий родственник");
        HINTS.put("компьютер", "электронное устройство для обработки информации");
        HINTS.put("программа", "набор инструкций для выполнения");
        HINTS.put("виселица", "историческое орудие казни");
        HINTS.put("джава", "язык программирования");
        HINTS.put("машина", "техническое устройство");
        HINTS.put("кот", "домашний питомец");
        HINTS.put("собака", "друг человека");
        HINTS.put("тигр", "крупная хищная кошка");
        HINTS.put("лось", "лесное животное с рогами");
        HINTS.put("суп", "первое блюдо");
        HINTS.put("хлеб", "пищевой продукт из муки");
        HINTS.put("сыр", "молочный продукт");
        HINTS.put("телефон", "средство связи");
        HINTS.put("интернет", "глобальная сеть");
        HINTS.put("лес", "природная зона с деревьями");
        HINTS.put("река", "водный поток");
        HINTS.put("гора", "возвышенность земной поверхности");

    }

    /**
     * Возвращает подсказку для слова или общую подсказку
     */
    public static String getHint(String word) {
        return HINTS.getOrDefault(word.toLowerCase(),
            "Попробуйте угадать буквы в этом слове из категории '" +
                getWordCategory(word).getName() + "'");
    }

    /**
     * Определяет категорию слова для общей подсказки
     */
    private static WordCategoryAndDictionary getWordCategory(String word) {
        // В реальной реализации здесь была бы более сложная логика
        return WordCategoryAndDictionary.ANIMALS; // временная заглушка
    }

    /**
     * Проверяет, есть ли подсказка для слова
     */
    public static boolean hasHint(String word) {
        return HINTS.containsKey(word.toLowerCase());
    }
}
