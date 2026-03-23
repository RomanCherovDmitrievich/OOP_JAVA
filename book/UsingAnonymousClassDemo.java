/**
 * Функциональный интерфейс
 */
interface MyNums2 {
    default void show(int n) {
        System.out.println("Аргумент: " + n);
        System.out.println("Результат: " + get(n));
    }
    int get(int n);
}

/**
 * Главный класс для демонстрации использования анонимных классов
 */
public class UsingAnonymousClassDemo {
    public static void main(String[] args) {
        // Присваивание интерфейсной переменной ссылки на объект анонимного класса:
        MyNums2 A = new MyNums2() {
            // Описание метода из интерфейса:
            public int get(int n) {
                int k, s = 0;
                for (k = 1; k <= n; k++) {
                    s += k;
                }
                return s;
            }
        };
        
        System.out.println("Используем анонимный класс:");
        A.show(10);
        System.out.println("Проверка: " + A.get(10));
        
        MyNums2 B = A;
        
        System.out.println("Новый анонимный класс:");
        // Переменной значение присваивается ссылка на объект нового анонимного класса:
        A = new MyNums2() {
            // Описание метода из интерфейса:
            public int get(int n) {
                return n * n;
            }
        };
        
        System.out.println("Вызов метода show() из A:");
        A.show(10);
        System.out.println("Вызов метода show() из B:");
        B.show(10);
    }
}