import java.util.Random;
import java.util.Scanner;

public class MonteCarloSimple {
    private static final Random random = new Random();
    
    // Метод Монте-Карло для интеграла sqrt(x) от 0 до t
    public static double monteCarloIntegral(double t, int numPoints) {
        if (t <= 0 || numPoints <= 0) {
            throw new IllegalArgumentException("t > 0 и numPoints > 0");
        }
        
        int pointsUnderCurve = 0;
        double maxY = Math.sqrt(t);
        
        for (int i = 0; i < numPoints; i++) {
            double x = random.nextDouble() * t;
            double y = random.nextDouble() * maxY;
            
            if (y <= Math.sqrt(x)) {
                pointsUnderCurve++;
            }
        }
        
        double rectangleArea = t * maxY;
        return rectangleArea * pointsUnderCurve / numPoints;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        // Ввод данных пользователем
        System.out.print("Введите верхний предел t (>0): ");
        double t = scanner.nextDouble();
        
        System.out.print("Введите количество точек: ");
        int numPoints = scanner.nextInt();
        
        // Вычисление
        double result = monteCarloIntegral(t, numPoints);
        double analytic = (2.0 / 3.0) * Math.pow(t, 1.5); // точное значение
        
        // Вывод результатов
        System.out.println("\nРЕЗУЛЬТАТЫ:");
        System.out.printf("Метод Монте-Карло: %.8f%n", result);
        System.out.printf("Точное значение:    %.8f%n", analytic);
        System.out.printf("Погрешность:        %.4f%%%n", 
                Math.abs((result - analytic) / analytic * 100));
        System.out.printf("Относительная точность: 1/√%d = %.4f%n", 
                numPoints, 1.0 / Math.sqrt(numPoints));
        
        scanner.close();
    }
}