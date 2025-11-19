package task2;
import java.util.*;

/**
 * Черга HTTP-запитів (отримувач команд).
 * <p>Коротко: зберігає список запитів і підтримує операції додавання, видалення та зміни пріоритету.</p>
 */
public class RequestQueue {
    private final List<HttpRequest> queue = new ArrayList<>();

    /**
     * Додає запит у чергу і впорядковує список за пріоритетом.
     *
     * @param request об'єкт HttpRequest для додавання
     */
    public void add(HttpRequest request) {
        queue.add(request);
        sortByPriority();
    }

    /**
     * Видаляє вказаний запит з черги, якщо він присутній.
     * Якщо запит не знайдено — нічого не робить.
     *
     * @param request об'єкт HttpRequest для видалення
     */
    public void remove(HttpRequest request) {
        queue.remove(request);
    }

    /**
     * Змінює пріоритет запиту і переранжовує чергу.
     * Якщо запит не міститься в черзі, метод змінить його поле priority,
     * але позиція в поточному списку залишиться, доки не викличеться сортування.
     *
     * @param request     запит, пріоритет якого потрібно змінити
     * @param newPriority нове значення пріоритету
     */
    public void changePriority(HttpRequest request, int newPriority) {
        request.setPriority(newPriority);
        sortByPriority();
    }

    /**
     * Повертає незмінюваний список запитів у поточному порядку.
     * Це захищає внутрішню структуру від зовнішніх модифікацій.
     *
     * @return список запитів у поточному порядку (unmodifiable)
     */
    public List<HttpRequest> getAll() {
        return Collections.unmodifiableList(queue);
    }

    /**
     * Друкує поточний стан черги в консоль для відладки/демонстрації.
     * Порядок відповідає пріоритету (менше значення — раніше виводиться).
     */
    public void printQueue() {
        System.out.println("Current queue:");
        for (HttpRequest r : queue) System.out.println("  " + r);
    }

    /**
     * Сортує внутрішній список за полем priority (в порядку зростання).
     * Приватний допоміжний метод.
     */
    private void sortByPriority() {
        queue.sort(Comparator.comparingInt(HttpRequest::getPriority));
    }
}
