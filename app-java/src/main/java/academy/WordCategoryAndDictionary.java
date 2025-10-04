package academy;

/**
 * Категория слов с определенной тематикой
 */
public enum WordCategoryAndDictionary {
    ANIMALS("Животные", new String[]{
        "кот", "собака", "тигр", "лось", "заяц", "волк", "лиса", "медведь",
        "олень", "бобр", "рысь", "енот", "зубр", "ягуар", "панда"
    }),

    FOOD("Еда", new String[]{
        "суп", "хлеб", "сыр", "мясо", "рыба", "салат", "суши", "пицца",
        "пельмени", "блины", "каша", "сухари", "варенье", "мороженое"
    }),

    TECHNOLOGY("Технологии", new String[]{
        "телефон", "компьютер", "интернет", "программа", "клавиатура",
        "монитор", "процессор", "видеокарта", "браузер", "смартфон"
    }),

    NATURE("Природа", new String[]{
        "лес", "река", "гора", "озеро", "поле", "небо", "солнце", "луна",
        "звезда", "радуга", "ураган", "вулкан", "океан", "пустыня"
    });

    private final String name;
    private final String[] words;

    WordCategoryAndDictionary(String name, String[] words) {
        this.name = name;
        this.words = words;
    }

    public String getName() {
        return name;
    }

    public String[] getWords() {
        return words;
    }

    public static WordCategoryAndDictionary getRandomCategory() {
        WordCategoryAndDictionary[] categories = values();
        return categories[(int) (Math.random() * categories.length)];
    }
}
