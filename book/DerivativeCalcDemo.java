/**
 * Функциональный интерфейс
 */
interface MyFunction2 {
    // Метод с аргументом типа double возвращает результат значение типа double:
    double f(double x);
}

/**
 * Главный класс для вычисления производных
 */
public class DerivativeCalcDemo {
    // Статический метод для вычисления производной:
    static MyFunction2 Derivative(MyFunction2 ref) {
        // Приращение по аргументу для вычисления производной в точке:
        double dx = 1e-5;
        // Результат метода — лямбда-выражения:
        return (double x) -> {
            return (ref.f(x + dx) - ref.f(x)) / dx;
        };
    }
    
    public static void main(String[] args) {
        // Производная для первой функции: f(x) = x*(3-x)
        MyFunction2 A = Derivative((double x) -> {
            return x * (3 - x);
        });
        
        // Производная для второй функции: f(x) = x*e^(-x)
        MyFunction2 B = Derivative((double x) -> {
            return x * Math.exp(-x);
        });
        
        // Проверка результатов вычислений:
        System.out.println("Производная для первой функции");
        System.out.println("Вычислено:\tТочно:");
        for (double t = 0; t <= 5; t++) {
            System.out.printf("%8.5f\t%8.5f\n", A.f(t), (3 - 2 * t));
        }
        
        System.out.println("Производная для второй функции");
        System.out.println("Вычислено:\tТочно:");
        for (double t = 0; t <= 5; t++) {
            System.out.printf("%8.5f\t%8.5f\n", B.f(t), Math.exp(-t) * (1 - t));
        }
    }
}