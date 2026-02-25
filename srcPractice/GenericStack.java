import java.util.ArrayList;

// Обобщённый класс стека на основе ArrayList
public class GenericStack<T> {
    private ArrayList<T> items; // список для хранения элементов
    private int top;            // индекс вершины стека (количество элементов)

    // Конструктор: инициализирует список и устанавливает top = 0
    public GenericStack() {
        items = new ArrayList<>();
        top = 0;
    }

    // Добавление элемента в стек
    public void push(T item) {
        items.add(item);
        top++;
    }

    // Извлечение элемента с вершины стека
    public T pop() {
        if (isEmpty()) {
            throw new GenericStackException("Underflow Error");
        }
        T popped = items.get(top - 1); // берём последний элемент
        items.remove(top - 1);         // удаляем его
        top--;
        return popped;
    }

    // Проверка стека на пустоту
    public boolean isEmpty() {
        return top == 0;
    }

    // Внутренний класс исключения (наследует RuntimeException)
    public static class GenericStackException extends RuntimeException {
        public GenericStackException(String message) {
            super(message);
        }
    }

    // Демонстрационный main
    public static void main(String[] args) {
        GenericStack<Integer> stack = new GenericStack<>();

        // Добавляем 1, 2, 3, 4
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);

        // Пытаемся сделать 5 извлечений (после 4-го возникнет исключение)
        try {
            for (int i = 0; i < 5; i++) {
                int value = stack.pop();
                System.out.println("Извлечено: " + value);
            }
        } catch (GenericStackException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}