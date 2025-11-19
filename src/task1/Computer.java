package task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Комплексний елемент "Computer", що може містити інші компоненти.
 * <p>
 * Реалізує інтерфейс {@code ComputerPart} і утримує список підлеглих компонентів.
 * Під час виклику {@code accept} делегує обробку спочатку собі (через {@code enterComputer}/{@code visitComputer}),
 * потім послідовно викликає {@code accept} для всіх підлеглих, а потім викликає {@code exitComputer}.
 * Це дозволяє відвідувачам управляти контекстом (наприклад, відступи при виведенні).
 * </p>
 */
public class Computer implements ComputerPart {
    private final String name;
    private final List<ComputerPart> parts = new ArrayList<>();

    /**
     * Конструктор комп'ютера.
     *
     * @param name ім'я або назва комп'ютера
     */
    public Computer(String name) {
        this.name = name;
    }
    /**
     * Отримати ім'я комп'ютера.
     *
     * @return назва комп'ютера
     */
    public String getName() { return name; }

    /**
     * Додати підлеглий компонент до комп'ютера.
     *
     * @param p компонент, що додається
     */
    public void addPart(ComputerPart p) { parts.add(p); }

    /**
     * Отримати список підлеглих компонентів.
     *
     * @return список ComputerPart
     */
    public List<ComputerPart> getParts() { return parts; }
    /**
     * Прийняти відвідувача.
     * <p>
     * Послідовність викликів:
     * <ol>
     *     <li>visitor.enterComputer(this)</li>
     *     <li>visitor.visitComputer(this)</li>
     *     <li>для кожного дочірнього елемента викликати {@code p.accept(visitor)}</li>
     *     <li>visitor.exitComputer(this)</li>
     * </ol>
     * Це дає відвідувачу можливість встановити контекст на час обходу дочірніх елементів.
     * </p>
     *
     * @param visitor відвідувач
     */
    @Override
    public void accept(ComputerPartVisitor visitor) {
        visitor.enterComputer(this);
        visitor.visitComputer(this);
        for (ComputerPart p : parts) {
            p.accept(visitor);
        }
        visitor.exitComputer(this);
    }
}
