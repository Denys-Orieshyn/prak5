package task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Конкретний відвідувач для простих діагностичних перевірок компонентів.
 * <p>
 * Збирає "issues" (помітки про потенційні проблеми) в список, який доступний
 * після виконання обходу через {@code getIssues()}.
 * </p>
 */
public class DiagnosticsVisitor implements ComputerPartVisitor {
    private final List<String> issues = new ArrayList<>();

    @Override
    public void visitProcessor(Processor p) {
        if (p.getPowerWatts() > 200) {
            issues.add("Processor " + p.getModel() + " draws suspiciously high power: " + p.getPowerWatts());
        }
    }

    @Override
    public void visitMemory(Memory m) {
        if (m.getPowerWatts() <= 0) {
            issues.add("Memory " + m.getType() + " has non-positive power");
        }
    }

    @Override
    public void visitVideoCard(VideoCard v) {
        if (v.getPowerWatts() > 350) {
            issues.add("VideoCard " + v.getModel() + " may require extra PSU: " + v.getPowerWatts());
        }
    }

    @Override
    public void visitComputer(Computer c) {
        // Можна додати перевірки для контейнера
    }

    /**
     * Отримати список виявлених проблем після обходу.
     *
     * @return список рядків з описом проблем
     */
    public List<String> getIssues() { return issues; }
}
