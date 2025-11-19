import task1.*;
/**
 * Демонстрація використання патерна Visitor для моделі комп'ютера.
 * Показує:
 * 1) створення ієрархії компонентів;
 * 2) підрахунок загальної потужності через окремий відвідувач;
 * 3) додавання нової операції (Display) без зміни класів компонентів.
 */
public class Main {
    public static void main(String[] args) {

        // 1. Створення ієрархії компонентів
        Processor cpu = new Processor("Intel i7-9700K", 95);
        Memory ram = new Memory("DDR4 16GB", 8);
        VideoCard gpu = new VideoCard("RTX 3070", 220);

        Computer computer = new Computer("MyComputer");
        computer.addPart(cpu);
        computer.addPart(ram);
        computer.addPart(gpu);

        // 2. Операція: визначення загальної потужності
        PowerConsumptionVisitor powerVisitor = new PowerConsumptionVisitor();
        computer.accept(powerVisitor);
        System.out.println("Total power consumption (W): " + powerVisitor.getTotalWatts());

        // 3. Додавання нової операції (Display) без зміни класів компонентів
        System.out.println("\n=== Display structure ===");
        DisplayVisitor displayVisitor = new DisplayVisitor();
        computer.accept(displayVisitor);

        // (Опціонально) ще один приклад нової операції — Diagnostics
        System.out.println("\n=== Diagnostics ===");
        DiagnosticsVisitor diagVisitor = new DiagnosticsVisitor();
        computer.accept(diagVisitor);

        if (diagVisitor.getIssues().isEmpty()) {
            System.out.println("No issues detected.");
        } else {
            for (String issue : diagVisitor.getIssues()) {
                System.out.println("- " + issue);
            }
        }
    }
}
