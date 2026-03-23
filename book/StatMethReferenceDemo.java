/**
 * Класс со статическими методами
 */
class MyClass3 {
    // Методом отображается сообщение:
    static void show() {
        System.out.println("Метод класса MyClass");
    }
    
    // Методом вычисляется сумма чисел:
    static int sum(int n) {
        int k, s = 0;
        for (k = 1; k <= n; k++) {
            s += k;
        }
        return s;
    }
}

// Первый интерфейс:
interface MyShow {
    void myshow();
}

// Второй интерфейс:
interface MySum {
    int mysum(int n);
}

// Третий интерфейс:
interface MyPrinter {
    void myprint(Object t);
}

/**
 * Главный класс для демонстрации ссылок на статические методы
 */
public class StatMethReferenceDemo {
    public static void main(String[] args) {
        // Использование ссылок на статические методы:
        MyShow A = MyClass3::show;
        MySum B = MyClass3::sum;
        MyPrinter P = System.out::println;
        
        // Вызов методов из интерфейсных переменных:
        A.myshow();
        P.myprint("Сумма чисел: " + B.mysum(10));
    }
}