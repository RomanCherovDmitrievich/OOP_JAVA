public class IntegralCalculator {
    
    // Метод для вычисления интеграла методом прямоугольников
    public static double calculateRectangleMethod(double t, int n) {
        // Проверка корректности входных параметров
        if (t <= 0) {
            throw new IllegalArgumentException("Параметр t должен быть положительным числом. Получено: " + t);
        }
        if (n <= 0) {
            throw new IllegalArgumentException("Количество прямоугольников должно быть положительным. Получено: " + n);
        }
        
        double sum = 0.0;
        double width = t / n; // ширина каждого прямоугольника
        
        // Вычисляем сумму площадей прямоугольников
        // Используем метод левых прямоугольников
        for (int i = 0; i < n; i++) {
            double x = i * width; // левая граница текущего прямоугольника
            sum += Math.sqrt(x) * width;
        }
        
        return sum;
    }
    
    // Метод для вычисления интеграла методом трапеций
    public static double calculateTrapezoidMethod(double t, int n) {
        // Проверка корректности входных параметров
        if (t <= 0) {
            throw new IllegalArgumentException("Параметр t должен быть положительным числом. Получено: " + t);
        }
        if (n <= 0) {
            throw new IllegalArgumentException("Количество трапеций должно быть положительным. Получено: " + n);
        }
        
        double sum = 0.0;
        double width = t / n; // ширина каждой трапеции
        
        // Вычисляем сумму площадей трапеций
        for (int i = 0; i < n; i++) {
            double x1 = i * width; // левая граница
            double x2 = (i + 1) * width; // правая граница
            sum += (Math.sqrt(x1) + Math.sqrt(x2)) * width / 2;
        }
        
        return sum;
    }
    
    // Аналитическое вычисление интеграла от sqrt(x) от 0 до t
    // Интеграл от sqrt(x) dx = (2/3) * x^(3/2)
    public static double calculateAnalytically(double t) {
        if (t <= 0) {
            throw new IllegalArgumentException("Параметр t должен быть положительным числом. Получено: " + t);
        }
        return (2.0 / 3.0) * Math.pow(t, 1.5);
    }
    
    public static void main(String[] args) {
        // Тестовые значения
        double[] tValues = {1.0, 2.0, 4.0, 9.0};
        int[] nValues = {10, 100, 1000, 10000};
        
        System.out.println("Сравнение методов вычисления интеграла от sqrt(x) от 0 до t");
        System.out.println("=".repeat(100));
        System.out.printf("%-8s %-10s %-15s %-15s %-15s %-15s %-15s%n", 
                "t", "n", "Аналитически", "Прямоугольники", "Погрешность %", "Трапеции", "Погрешность %");
        System.out.println("-".repeat(100));
        
        for (double t : tValues) {
            double analytic = calculateAnalytically(t);
            
            for (int n : nValues) {
                double rectangle = calculateRectangleMethod(t, n);
                double trapezoid = calculateTrapezoidMethod(t, n);
                
                double rectError = Math.abs((rectangle - analytic) / analytic * 100);
                double trapError = Math.abs((trapezoid - analytic) / analytic * 100);
                
                System.out.printf("%-8.1f %-10d %-15.6f %-15.6f %-14.4f %-15.6f %-14.4f%n",
                        t, n, analytic, rectangle, rectError, trapezoid, trapError);
            }
            System.out.println();
        }
        
        // Демонстрация обработки исключений
        System.out.println("=".repeat(100));
        System.out.println("Демонстрация обработки исключений:");
        
        try {
            System.out.println("Попытка вызова с t = -1:");
            calculateRectangleMethod(-1.0, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Исключение: " + e.getMessage());
        }
        
        try {
            System.out.println("\nПопытка вызова с n = 0:");
            calculateTrapezoidMethod(5.0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Исключение: " + e.getMessage());
        }
        
        // Дополнительный анализ для фиксированного t с разным n
        System.out.println("\n" + "=".repeat(100));
        System.out.println("Анализ сходимости для t = 2.0:");
        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n", 
                "n", "Прямоугольники", "Погрешность", "Трапеции", "Погрешность");
        System.out.println("-".repeat(70));
        
        double testT = 2.0;
        double analyticT = calculateAnalytically(testT);
        
        int[] convergenceN = {1, 5, 10, 50, 100, 500, 1000, 5000};
        
        for (int n : convergenceN) {
            double rect = calculateRectangleMethod(testT, n);
            double trap = calculateTrapezoidMethod(testT, n);
            double rectError = Math.abs((rect - analyticT) / analyticT * 100);
            double trapError = Math.abs((trap - analyticT) / analyticT * 100);
            
            System.out.printf("%-10d %-15.8f %-14.8f %-15.8f %-14.8f%n",
                    n, rect, rectError, trap, trapError);
        }
    }
}