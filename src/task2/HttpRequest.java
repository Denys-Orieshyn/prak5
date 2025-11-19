package task2;

/**
 * Представлення HTTP-запиту з базовими полями.
 */
public class HttpRequest {
    private final String id;
    private final String url;
    private final String method;
    private int priority;

    /**
     * Конструктор запиту.
     *
     * @param id       унікальний ідентифікатор запиту
     * @param url      URL ресурсу
     * @param method   HTTP-метод (наприклад, "GET", "POST")
     * @param priority початковий пріоритет (менше значення — вищий пріоритет у черзі)
     */
    public HttpRequest(String id, String url, String method, int priority) {
        this.id = id;
        this.url = url;
        this.method = method;
        this.priority = priority;
    }

    /**
     * Повертає унікальний ідентифікатор запиту.
     *
     * @return id запиту
     */
    public String getId() { return id; }

    /**
     * Повертає URL запиту.
     *
     * @return URL
     */
    public String getUrl() { return url; }

    /**
     * Повертає HTTP-метод запиту.
     *
     * @return метод (рядок)
     */
    public String getMethod() { return method; }

    /**
     * Отримати поточний пріоритет запиту.
     *
     * @return числовий пріоритет
     */
    public int getPriority() { return priority; }

    /**
     * Встановити новий пріоритет для цього запиту.
     *
     * @param priority нове значення пріоритету
     */
    public void setPriority(int priority) { this.priority = priority; }

    @Override
    public String toString() {
        return "[" + id + " | " + method + " " + url + " | priority=" + priority + "]";
    }
}
