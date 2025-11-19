package task2;

/**
 * Команда для зміни пріоритету запиту.
 */
public class ChangePriorityCommand implements Command {
    private final RequestQueue queue;
    private final HttpRequest request;
    private final int newPriority;
    private int oldPriority;

    /**
     * Створює команду, що встановить новий пріоритет для вказаного запиту.
     *
     * @param queue       черга, у якій знаходиться запит (отримувач)
     * @param request     запит, пріоритет якого змінюємо
     * @param newPriority новий пріоритет
     */
    public ChangePriorityCommand(RequestQueue queue, HttpRequest request, int newPriority) {
        this.queue = queue;
        this.request = request;
        this.newPriority = newPriority;
    }

    /**
     * Виконує зміну пріоритету: запам'ятовує старе значення і викликає queue.changePriority(...).
     * Після виконання позиції в черзі будуть оновлені відповідно до нового пріоритету.
     */
    @Override
    public void execute() {
        oldPriority = request.getPriority();
        queue.changePriority(request, newPriority);
    }

    /**
     * Відкотити зміну пріоритету: відновлює попереднє значення через queue.changePriority(...).
     */
    @Override
    public void undo() {
        queue.changePriority(request, oldPriority);
    }
}
