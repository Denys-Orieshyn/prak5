package task1;

/**
 * Конкретний відвідувач для виведення структури комп'ютера в консоль.
 * <p>
 * Використовує методи {@code enterComputer} та {@code exitComputer} для управління
 * відступами при виведенні ієрархії компонентів.
 * </p>
 */
public class DisplayVisitor implements ComputerPartVisitor {
    private int indent = 0;

    /**
     * Друк рядка з поточним відступом.
     *
     * @param s рядок, який потрібно вивести
     */
    private void printIndent(String s) {
        System.out.println("  ".repeat(Math.max(0, indent)) + s);
    }

    @Override
    public void visitProcessor(Processor p) {
        printIndent("Processor: " + p.getModel() + " (" + p.getPowerWatts() + "W)");
    }

    @Override
    public void visitMemory(Memory m) {
        printIndent("Memory: " + m.getType() + " (" + m.getPowerWatts() + "W)");
    }

    @Override
    public void visitVideoCard(VideoCard v) {
        printIndent("VideoCard: " + v.getModel() + " (" + v.getPowerWatts() + "W)");
    }

    @Override
    public void enterComputer(Computer c) {
        printIndent("Computer: " + c.getName());
        indent++;
    }

    @Override
    public void exitComputer(Computer c) {
        indent--;
    }
}
