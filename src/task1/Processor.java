package task1;

/**
 * Клас, що представляє центральний процесор (CPU).
 * <p>
 * Містить базові властивості процесора (модель і споживча потужність у ваттах)
 * та реалізує метод {@code accept} для роботи з патерном Visitor.
 * </p>
 */
public class Processor implements ComputerPart {
    private final String model;
    private final int powerWatts;

    /**
     * Конструктор процесора.
     *
     * @param model      назва/модель процесора
     * @param powerWatts номінальна споживча потужність у ватах
     */
    public Processor(String model, int powerWatts) {
        this.model = model;
        this.powerWatts = powerWatts;
    }

    /**
     * Отримати модель процесора.
     *
     * @return рядок з моделлю
     */
    public String getModel() { return model; }

    /**
     * Отримати споживчу потужність процесора.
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
        visitor.visitProcessor(this);
    }
}
