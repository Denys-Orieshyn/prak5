import task2.*;
public class Main2 {
    public static void main(String[] args) {

        RequestQueue queue = new RequestQueue();
        CommandManager manager = new CommandManager();

        // Створюємо кілька HTTP-запитів
        HttpRequest r1 = new HttpRequest("1", "/api/users", "GET", 2);
        HttpRequest r2 = new HttpRequest("2", "/api/data", "POST", 1);
        HttpRequest r3 = new HttpRequest("3", "/api/orders", "GET", 3);

        // Додаємо їх у чергу
        queue.add(r1);
        queue.add(r2);
        queue.add(r3);

        System.out.println("Initial queue:");
        queue.printQueue();

        // 1. Видалення запиту
        System.out.println("\nExecuting RemoveRequestCommand (remove r2)...");
        manager.execute(new RemoveRequestCommand(queue, r2));
        queue.printQueue();

        // 2. Зміна пріоритету
        System.out.println("\nExecuting ChangePriorityCommand (r3 -> priority 0)...");
        manager.execute(new ChangePriorityCommand(queue, r3, 0));
        queue.printQueue();

        // Undo зміни пріоритету
        System.out.println("\nUndo last command (restore r3 priority)...");
        manager.undoLast();
        queue.printQueue();

        // Undo видалення
        System.out.println("\nUndo remove command (return r2)...");
        manager.undoLast();
        queue.printQueue();
    }
}
