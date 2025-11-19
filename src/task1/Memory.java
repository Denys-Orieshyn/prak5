package task1;
/**
 * Клас, що представляє оперативну пам'ять (RAM).
 * <p>
 * Містить тип пам'яті і споживчу потужність, реалізує {@code ComputerPart}.
 * </p>
 */
public class Memory implements ComputerPart {
    private final String type;
    private final int powerWatts;

    /**
     * Конструктор модуля пам'яті.
     *
     * @param type       тип (наприклад, "DDR4 16GB")
     * @param powerWatts споживча потужність у ватах
     */
    public Memory(String type, int powerWatts) {
        this.type = type;
        this.powerWatts = powerWatts;
    }

    /**
     * Отримати тип пам'яті.
     *
     * @return рядок з описом типу
     */
    public String getType() { return type; }

    /**
     * Отримати споживчу потужність пам'яті.
     *
     * @return потужність у ватах
     */
    public int getPowerWatts() { return powerWatts; }

    /**
     * Прийняти відвідувача і делегувати виконання операції.
     *
     * @param visitor відвідувач
     */
    @Override
    public void accept(ComputerPartVisitor visitor) {
        visitor.visitMemory(this);
    }
}
