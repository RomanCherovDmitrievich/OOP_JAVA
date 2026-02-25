/**
 * Класс для численного интегрирования функции f(x) = sqrt(x)
 * методами прямоугольников и трапеций.
 */
public class NumericalIntegration {

    // Подынтегральная функция
    public static double function(double x) {
        return Math.sqrt(x);
    }

    // Точное аналитическое значение интеграла sqrt(x) от 0 до t: (2/3)*t^(3/2)
    public static double exactIntegral(double t) {
        return (2.0 / 3.0) * Math.pow(t, 1.5);
    }

    /**
     * Метод левых прямоугольников.
     * @param t верхний предел интегрирования (t > 0)
     * @param n количество прямоугольников (n > 0)
     * @return приближённое значение интеграла
     * @throws IllegalArgumentException если параметры некорректны
     */
    public static double rectangleMethod(double t, int n) {
        if (t <= 0 || n <= 0) {
            throw new IllegalArgumentException("Параметры должны быть положительными: t > 0, n > 0");
        }
        double h = t / n;   // ширина прямоугольника
        double sum = 0.0;
        for (int i = 0; i < n; i++) {
            double x = i * h;   // левая точка подынтервала
            sum += function(x);
        }
        return sum * h;
    }

    /**
     * Метод трапеций.
     * @param t верхний предел интегрирования (t > 0)
     * @param n количество трапеций (n > 0)
     * @return приближённое значение интеграла
     * @throws IllegalArgumentException если параметры некорректны
     */
    public static double trapezoidMethod(double t, int n) {
        if (t <= 0 || n <= 0) {
            throw new IllegalArgumentException("Параметры должны быть положительными: t > 0, n > 0");
        }
        double h = t / n;
        double sum = 0.0;
        for (int i = 0; i < n; i++) {
            double xLeft = i * h;
            double xRight = (i + 1) * h;
            sum += (function(xLeft) + function(xRight));
        }
        return sum * h / 2.0;
    }

    public static void main(String[] args) {
        // Различные значения параметров для тестирования
        double[] limits = {1.0, 2.0, 5.0};
        int[] intervals = {10, 100, 1000};

        System.out.println("Численное интегрирование f(x) = sqrt(x) от 0 до t");
        System.out.println("Аналитическое значение: (2/3)*t^(3/2)\n");

        for (double t : limits) {
            double exact = exactIntegral(t);
            System.out.printf("t = %.1f, точное значение = %.6f%n", t, exact);
            for (int n : intervals) {
                double rect = rectangleMethod(t, n);
                double trap = trapezoidMethod(t, n);
                System.out.printf("  n = %d:  прямоугольники = %.6f (ошибка %+.6f),  трапеции = %.6f (ошибка %+.6f)%n",
                        n, rect, rect - exact, trap, trap - exact);
            }
            System.out.println();
        }

        // Проверка обработки исключений
        try {
            rectangleMethod(-1, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        try {
            trapezoidMethod(5, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }
    }
}