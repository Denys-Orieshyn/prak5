package task1;

/**
 * Клас, що представляє відеокарту (GPU).
 * <p>
 * Містить модель та споживчу потужність. Підтримує метод {@code accept}
 * для роботи з візиторами.
 * </p>
 */
public class VideoCard implements ComputerPart {
    private final String model;
    private final int powerWatts;

    /**
     * Конструктор відеокарти.
     *
     * @param model      модель відеокарти
     * @param powerWatts споживча потужність у ватах
     */
    public VideoCard(String model, int powerWatts) {
        this.model = model;
        this.powerWatts = powerWatts;
    }

    /**
     * Отримати модель відеокарти.
     *
     * @return рядок з моделлю
     */
    public String getModel() { return model; }

    /**
     * Отримати споживчу потужність відеокарти.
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
        visitor.visitVideoCard(this);
    }
}
