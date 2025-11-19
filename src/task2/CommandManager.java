package task2;

import java.util.Stack;

/**
 * Менеджер команд (Invoker). Виконує команди і зберігає їх історію для можливості undo.
 */
public class CommandManager {
    private final Stack<Command> history = new Stack<>();

    /**
     * Виконує команду: викликає її execute() і зберігає в історії.
     *
     * @param command команда для виконання
     */
    public void execute(Command command) {
        command.execute();
        history.push(command);
    }

    /**
     * Відміняє останню виконану команду.
     * Якщо історія порожня — нічого не відбувається.
     */
    public void undoLast() {
        if (!history.isEmpty()) {
            history.pop().undo();
        }
    }
}
    