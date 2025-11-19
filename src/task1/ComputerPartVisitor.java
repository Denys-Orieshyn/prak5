package task1;

// ComputerPartVisitor.java

/**
 * Інтерфейс відвідувача (Visitor) для частин комп'ютера.
 * <p>
 * Визначає окремі методи для обробки кожного конкретного типу компонентів.
 * Для комплексного елемента {@code Computer} додані опціональні методи {@code enterComputer}
 * і {@code exitComputer}, які можуть використовуватись для управління контекстом під час обходу.
 * </p>
 */
public interface ComputerPartVisitor {
    /**
     * Обробити процесор.
     *
     * @param p процесор
     */
    void visitProcessor(Processor p);

    /**
     * Обробити модуль пам'яті.
     *
     * @param m модуль пам'яті
     */
    void visitMemory(Memory m);

    /**
     * Обробити відеокарту.
     *
     * @param v відеокарта
     */
    void visitVideoCard(VideoCard v);

    /**
     * Обробити контейнерний елемент Computer.
     * <p>
     * Метод викликається під час обходу перед обробкою дочірніх елементів.
     * Реалізація може бути порожньою або містити загальну логіку.
     * </p>
     *
     * @param c контейнер Computer
     */
    default void visitComputer(Computer c) {}

    /**
     * Викликається перед обходом дочірніх елементів контейнера.
     * <p>
     * Може використовуватися для підготовки контексту (наприклад, збільшення відступу).
     * </p>
     *
     * @param c контейнер Computer
     */
    default void enterComputer(Computer c) {}

    /**
     * Викликається після обходу дочірніх елементів контейнера.
     * <p>
     * Може використовуватися для відновлення контексту (наприклад, зменшення відступу).
     * </p>
     *
     * @param c контейнер Computer
     */
    default void exitComputer(Computer c) {}
}
