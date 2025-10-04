package academy;

/**
 * Уровни сложности игры
 */
public enum Difficulty {
    EASY(8, "Легкий"),
    MEDIUM(6, "Средний"),
    HARD(4, "Сложный");

    private final int maxAttempts;
    private final String description;

    Difficulty(int maxAttempts, String description) {
        this.maxAttempts = maxAttempts;
        this.description = description;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public String getDescription() {
        return description;
    }
}
