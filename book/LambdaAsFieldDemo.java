/**
 * Функциональный интерфейс
 */
interface MyInterface {
    // Метод с целочисленным аргументом возвращает целочисленный результат:
    int getNumber(int n);
}

/**
 * Класс с полем интерфейсного типа
 */
class MyClass4 {
    // Закрытое поле интерфейсного типа:
    private MyInterface ref;
    
    // Конструктор:
    MyClass4(MyInterface mi) {
        set(mi);
    }
    
    // Метод для присваивания значения полю:
    void set(MyInterface mi) {
        ref = mi;
    }
    
    // Метод с целочисленным аргументом возвращает результат целого числа:
    int get(int n) {
        // Вызов метода из объекта, на которое ссылается поле интерфейсного типа:
        return ref.getNumber(n);
    }
}

/**
 * Главный класс для демонстрации использования лямбда-выражения как поля
 */
public class LambdaAsFieldDemo {
    public static void main(String[] args) {
        // Создание объекта класса с передачей аргументом конструктору лямбда-выражения:
        MyClass4 obj = new MyClass4((int n) -> {
            return n * n;
        });
        
        // Проверка результата:
        System.out.println("Аргумент:");
        for (int k = 0; k <= 5; k++) {
            System.out.print(k + "\t");
        }
        System.out.println("\nАргумент в квадрате:");
        for (int k = 0; k <= 5; k++) {
            System.out.print(obj.get(k) + "\t");
        }
        
        // Полю объекта присваивается новое значение:
        obj.set((int n) -> {
            return n * n * n;
        });
        
        // Проверка результата:
        System.out.println("\nАргумент в кубе:");
        for (int k = 0; k <= 5; k++) {
            System.out.print(obj.get(k) + "\t");
        }
        System.out.println("");
    }
}