package task2;
/**
 * Команда видалення запиту з черги.
 */
public class RemoveRequestCommand implements Command {
    private final RequestQueue queue;
    private final HttpRequest request;

    // прапорець, чи було фактично виконано видалення
    private boolean removed = false;

    /**
     * Створює команду для видалення конкретного запиту.
     *
     * @param queue   черга (отримувач), над якою буде виконано операцію
     * @param request запит, який буде видалено
     */
    public RemoveRequestCommand(RequestQueue queue, HttpRequest request) {
        this.queue = queue;
        this.request = request;
    }

    /**
     * Виконує видалення: викликає queue.remove(request).
     * Позначає команду як виконану, щоб undo міг додати запит назад.
     */
    @Override
    public void execute() {
        queue.remove(request);
        removed = true;
    }

    /**
     * Відкотити видалення: якщо видалення було виконане, додає запит назад у чергу.
     * Метод використовує queue.add(request), тобто запит буде впорядкований за пріоритетом.
     */
    @Override
    public void undo() {
        if (removed) {
            queue.add(request);
        }
    }
}
