package task1;

// PowerConsumptionVisitor.java

/**
 * Конкретний відвідувач, що підраховує загальну потужність (у ватах),
 * яку споживають компоненти комп'ютера.
 * <p>
 * Після обходу структури результат доступний через {@code getTotalWatts()}.
 * </p>
 */
public class PowerConsumptionVisitor implements ComputerPartVisitor {
    private int totalWatts = 0;

    /**
     * Отримати сумарну споживчу потужність, зібрану під час обходу.
     *
     * @return сумарна потужність у ватах
     */
    public int getTotalWatts() { return totalWatts; }

    @Override
    public void visitProcessor(Processor p) {
        totalWatts += p.getPowerWatts();
    }

    @Override
    public void visitMemory(Memory m) {
        totalWatts += m.getPowerWatts();
    }

    @Override
    public void visitVideoCard(VideoCard v) {
        totalWatts += v.getPowerWatts();
    }

    @Override
    public void visitComputer(Computer c) {
        // Можна додати власне споживання контейнера, якщо потрібно.
    }
}
