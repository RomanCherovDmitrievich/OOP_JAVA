import java.util.Random;

/**
 * Функциональный интерфейс
 */
interface MyFunction {
    // Метод с double-аргументом и double-результатом:
    double f(double x);
}

/**
 * Главный класс для вычисления интегралов различными методами
 */
public class IntegralCalcDemo {
    
    // ==================== МЕТОД ТРАПЕЦИЙ ====================
    /**
     * Статический метод для вычисления интеграла методом трапеций
     * @param obj подынтегральная функция
     * @param a нижний предел интегрирования
     * @param b верхний предел интегрирования
     * @return значение интеграла
     */
    static double integrateTrapezoidal(MyFunction obj, double a, double b) {
        // Количество внутренних интервалов:
        int n = 1000;
        // Длина внутреннего интервала:
        double h = (b - a) / n;
        // Переменная для записи интегральной суммы:
        double s = (obj.f(a) + obj.f(b)) * h / 2;
        // Вычисление интегральной суммы:
        for (int k = 1; k <= n - 1; k++) {
            s += h * obj.f(a + k * h);
        }
        // Результат метода — значение интеграла:
        return s;
    }
    
    // ==================== МЕТОД ПРЯМОУГОЛЬНИКОВ ====================
    /**
     * Статический метод для вычисления интеграла методом прямоугольников
     * Используется формула средних прямоугольников (midpoint rule)
     * @param obj подынтегральная функция
     * @param a нижний предел интегрирования
     * @param b верхний предел интегрирования
     * @return значение интеграла
     */
    static double integrateRectangle(MyFunction obj, double a, double b) {
        // Количество внутренних интервалов:
        int n = 1000;
        // Длина внутреннего интервала:
        double h = (b - a) / n;
        // Переменная для записи интегральной суммы:
        double s = 0;
        
        // Вычисление интегральной суммы по формуле средних прямоугольников:
        // ∫f(x)dx ≈ h * Σ f(a + (i+0.5)*h)
        for (int i = 0; i < n; i++) {
            double x = a + (i + 0.5) * h;  // Середина интервала
            s += obj.f(x);
        }
        
        // Результат метода — значение интеграла:
        return s * h;
    }
    
    // ==================== МЕТОД МОНТЕ-КАРЛО ====================
    /**
     * Статический метод для вычисления интеграла методом Монте-Карло
     * @param obj подынтегральная функция
     * @param a нижний предел интегрирования
     * @param b верхний предел интегрирования
     * @return значение интеграла
     */
    static double integrateMonteCarlo(MyFunction obj, double a, double b) {
        // Количество случайных точек:
        int n = 1000000;
        // Генератор случайных чисел:
        Random random = new Random();
        // Переменная для записи суммы значений функции:
        double sum = 0;
        
        // Генерируем случайные точки и вычисляем сумму значений функции:
        for (int i = 0; i < n; i++) {
            // Генерируем случайное число в интервале [a, b]
            double x = a + (b - a) * random.nextDouble();
            sum += obj.f(x);
        }
        
        // Результат метода — значение интеграла:
        // ∫f(x)dx ≈ (b-a) * (1/n) * Σ f(x_i)
        return (b - a) * (sum / n);
    }
    
    /**
     * Альтернативная версия метода Монте-Карло с возможностью указать количество точек
     * @param obj подынтегральная функция
     * @param a нижний предел интегрирования
     * @param b верхний предел интегрирования
     * @param points количество случайных точек
     * @return значение интеграла
     */
    static double integrateMonteCarlo(MyFunction obj, double a, double b, int points) {
        Random random = new Random();
        double sum = 0;
        
        for (int i = 0; i < points; i++) {
            double x = a + (b - a) * random.nextDouble();
            sum += obj.f(x);
        }
        
        return (b - a) * (sum / points);
    }
    
    /**
     * Вспомогательный метод для вывода результатов
     * @param methodName название метода интегрирования
     * @param result вычисленное значение
     * @param exact точное значение
     * @param error абсолютная погрешность
     */
    static void printResult(String methodName, double result, double exact) {
        double error = Math.abs(result - exact);
        System.out.printf("%-20s: %12.8f (погрешность: %.8f)\n", 
                         methodName, result, error);
    }
    
    public static void main(String[] args) {
        System.out.println("=" .repeat(60));
        System.out.println("СРАВНЕНИЕ МЕТОДОВ ЧИСЛЕННОГО ИНТЕГРИРОВАНИЯ");
        System.out.println("=" .repeat(60));
        
        // ==================== ФУНКЦИЯ 1: f(x) = x*(1-x) = x - x^2 ====================
        System.out.println("\n1. Функция: f(x) = x*(1-x) на интервале [0, 1]");
        System.out.println("   Точное значение интеграла: " + (1.0 / 6) + " ≈ 0.1666666667");
        System.out.println("-".repeat(60));
        
        double exact1 = 1.0 / 6;
        
        // Метод трапеций
        double result1Trap = integrateTrapezoidal((double x) -> x * (1 - x), 0, 1);
        printResult("Метод трапеций", result1Trap, exact1);
        
        // Метод прямоугольников
        double result1Rect = integrateRectangle((double x) -> x * (1 - x), 0, 1);
        printResult("Метод прямоугольников", result1Rect, exact1);
        
        // Метод Монте-Карло (1 000 000 точек)
        double result1MC = integrateMonteCarlo((double x) -> x * (1 - x), 0, 1);
        printResult("Метод Монте-Карло", result1MC, exact1);
        
        // ==================== ФУНКЦИЯ 2: f(x) = 1/x ====================
        System.out.println("\n2. Функция: f(x) = 1/x на интервале [1, 2]");
        System.out.println("   Точное значение интеграла: ln(2) ≈ " + Math.log(2));
        System.out.println("-".repeat(60));
        
        double exact2 = Math.log(2);
        
        // Метод трапеций
        double result2Trap = integrateTrapezoidal((double x) -> 1 / x, 1, 2);
        printResult("Метод трапеций", result2Trap, exact2);
        
        // Метод прямоугольников
        double result2Rect = integrateRectangle((double x) -> 1 / x, 1, 2);
        printResult("Метод прямоугольников", result2Rect, exact2);
        
        // Метод Монте-Карло (1 000 000 точек)
        double result2MC = integrateMonteCarlo((double x) -> 1 / x, 1, 2);
        printResult("Метод Монте-Карло", result2MC, exact2);
        
        // ==================== ФУНКЦИЯ 3: f(x) = e^(-x) ====================
        System.out.println("\n3. Функция: f(x) = e^(-x) на интервале [0, 10]");
        System.out.println("   Точное значение интеграла: 1 - e^(-10) ≈ " + (1 - Math.exp(-10)));
        System.out.println("-".repeat(60));
        
        double exact3 = 1 - Math.exp(-10);
        
        // Метод трапеций
        double result3Trap = integrateTrapezoidal((double x) -> Math.exp(-x), 0, 10);
        printResult("Метод трапеций", result3Trap, exact3);
        
        // Метод прямоугольников
        double result3Rect = integrateRectangle((double x) -> Math.exp(-x), 0, 10);
        printResult("Метод прямоугольников", result3Rect, exact3);
        
        // Метод Монте-Карло (1 000 000 точек)
        double result3MC = integrateMonteCarlo((double x) -> Math.exp(-x), 0, 10);
        printResult("Метод Монте-Карло", result3MC, exact3);
        
        // ==================== ДОПОЛНИТЕЛЬНЫЕ ТЕСТЫ ====================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДОПОЛНИТЕЛЬНЫЕ ТЕСТЫ");
        System.out.println("=".repeat(60));
        
        // Тест 4: f(x) = x^2 на интервале [0, 1] (точное значение = 1/3 ≈ 0.3333333333)
        System.out.println("\n4. Функция: f(x) = x^2 на интервале [0, 1]");
        System.out.println("   Точное значение интеграла: 1/3 ≈ 0.3333333333");
        System.out.println("-".repeat(60));
        
        double exact4 = 1.0 / 3;
        
        double result4Trap = integrateTrapezoidal((double x) -> x * x, 0, 1);
        printResult("Метод трапеций", result4Trap, exact4);
        
        double result4Rect = integrateRectangle((double x) -> x * x, 0, 1);
        printResult("Метод прямоугольников", result4Rect, exact4);
        
        double result4MC = integrateMonteCarlo((double x) -> x * x, 0, 1);
        printResult("Метод Монте-Карло", result4MC, exact4);
        
        // Тест 5: f(x) = sin(x) на интервале [0, π] (точное значение = 2)
        System.out.println("\n5. Функция: f(x) = sin(x) на интервале [0, π]");
        System.out.println("   Точное значение интеграла: 2.0");
        System.out.println("-".repeat(60));
        
        double exact5 = 2.0;
        
        double result5Trap = integrateTrapezoidal((double x) -> Math.sin(x), 0, Math.PI);
        printResult("Метод трапеций", result5Trap, exact5);
        
        double result5Rect = integrateRectangle((double x) -> Math.sin(x), 0, Math.PI);
        printResult("Метод прямоугольников", result5Rect, exact5);
        
        double result5MC = integrateMonteCarlo((double x) -> Math.sin(x), 0, Math.PI);
        printResult("Метод Монте-Карло", result5MC, exact5);
        
        // ==================== АНАЛИЗ ТОЧНОСТИ ====================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("АНАЛИЗ ТОЧНОСТИ МЕТОДОВ (Функция 1)");
        System.out.println("=".repeat(60));
        
        System.out.println("\nЗависимость точности метода Монте-Карло от количества точек:");
        System.out.println("-".repeat(60));
        
        int[] pointCounts = {1000, 10000, 100000, 1000000, 10000000};
        
        for (int points : pointCounts) {
            double result = integrateMonteCarlo((double x) -> x * (1 - x), 0, 1, points);
            double error = Math.abs(result - exact1);
            System.out.printf("Точек: %8d -> значение: %10.8f, погрешность: %10.8f\n", 
                             points, result, error);
        }
        
        
        System.out.println("ВЫВОДЫ:");
        System.out.println("1. Метод трапеций и метод прямоугольников дают высокую точность");
        System.out.println("   при достаточно большом количестве разбиений (n=1000).");
        System.out.println("2. Метод Монте-Карло имеет статистическую погрешность, которая");
        System.out.println("   уменьшается с увеличением количества случайных точек.");
        System.out.println("3. Для гладких функций методы трапеций и прямоугольников");
        System.out.println("   обычно более точны при одинаковых вычислительных затратах.");
        System.out.println("4. Метод Монте-Карло особенно эффективен для многомерных");
        System.out.println("   интегралов, где другие методы становятся слишком затратными.");
    }
}