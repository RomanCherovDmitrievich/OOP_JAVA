import java.util.Arrays;

/**
 * Класс для работы с медианой отсортированного массива
 * Задание 3 из главы 4 "Массивы"
 * 
 * Медиана - значение, которое делит упорядоченный набор данных пополам
 * Для нечетного количества элементов - центральный элемент
 * Для четного количества - среднее арифметическое двух центральных элементов
 */
public class MedianFinder {
    
    /**
     * Находит медиану в отсортированном массиве целых чисел
     * 
     * @param arr отсортированный массив целых чисел
     * @return значение медианы (double для поддержки четного количества)
     * @throws IllegalArgumentException если массив null или пустой
     */
    public static double findMedian(int[] arr) {
        // Проверка на корректность входных данных
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Массив не может быть null или пустым");
        }
        
        int length = arr.length;
        
        // Проверка на четность количества элементов
        if (length % 2 == 1) {
            // Нечетное количество - возвращаем центральный элемент
            return arr[length / 2];
        } else {
            // Четное количество - среднее арифметическое двух центральных элементов
            int mid1 = arr[length / 2 - 1];
            int mid2 = arr[length / 2];
            return (mid1 + mid2) / 2.0;
        }
    }
    
    /**
     * Находит медиану в отсортированном массиве чисел с плавающей точкой
     * 
     * @param arr отсортированный массив double
     * @return значение медианы
     * @throws IllegalArgumentException если массив null или пустой
     */
    public static double findMedian(double[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Массив не может быть null или пустым");
        }
        
        int length = arr.length;
        
        if (length % 2 == 1) {
            return arr[length / 2];
        } else {
            return (arr[length / 2 - 1] + arr[length / 2]) / 2.0;
        }
    }
    
    /**
     * Находит медиану и дополнительную статистику
     * 
     * @param arr отсортированный массив целых чисел
     * @return объект с медианой и дополнительной информацией
     */
    public static MedianResult findMedianWithStats(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Массив не может быть null или пустым");
        }
        
        int length = arr.length;
        MedianResult result = new MedianResult();
        result.length = length;
        result.isEvenLength = (length % 2 == 0);
        
        if (!result.isEvenLength) {
            // Нечетное количество
            result.median = arr[length / 2];
            result.firstCentral = arr[length / 2];
            result.secondCentral = null;
        } else {
            // Четное количество
            result.firstCentral = arr[length / 2 - 1];
            result.secondCentral = arr[length / 2];
            result.median = (result.firstCentral + result.secondCentral) / 2.0;
        }
        
        return result;
    }
    
    /**
     * Вспомогательный класс для хранения результатов с дополнительной статистикой
     */
    public static class MedianResult {
        public double median;           // Значение медианы
        public int length;              // Длина массива
        public boolean isEvenLength;    // Четное ли количество элементов
        public Integer firstCentral;    // Первый центральный элемент
        public Integer secondCentral;   // Второй центральный элемент (для четного количества)
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Длина массива: ").append(length).append("\n");
            sb.append("Количество элементов: ").append(isEvenLength ? "четное" : "нечетное").append("\n");
            
            if (isEvenLength) {
                sb.append("Центральные элементы: ").append(firstCentral);
                sb.append(" и ").append(secondCentral).append("\n");
                sb.append("Медиана = (").append(firstCentral).append(" + ");
                sb.append(secondCentral).append(") / 2 = ").append(median);
            } else {
                sb.append("Центральный элемент: ").append(firstCentral).append("\n");
                sb.append("Медиана = ").append(median);
            }
            
            return sb.toString();
        }
    }
    
    /**
     * Демонстрация работы алгоритма с различными тестами
     */
    public static void main(String[] args) {
        System.out.println("=" .repeat(70));
        System.out.println("АЛГОРИТМ НАХОЖДЕНИЯ МЕДИАНЫ В ОТСОРТИРОВАННОМ МАССИВЕ");
        System.out.println("=" .repeat(70));
        
        // Тест 1: Нечетное количество элементов
        System.out.println("\n1. Тест с нечетным количеством элементов (5 элементов):");
        int[] arr1 = {1, 3, 5, 7, 9};
        System.out.println("Массив: " + Arrays.toString(arr1));
        double median1 = findMedian(arr1);
        System.out.printf("Медиана: %.1f%n", median1);
        System.out.println(findMedianWithStats(arr1));
        
        // Тест 2: Четное количество элементов
        System.out.println("\n2. Тест с четным количеством элементов (6 элементов):");
        int[] arr2 = {2, 4, 6, 8, 10, 12};
        System.out.println("Массив: " + Arrays.toString(arr2));
        double median2 = findMedian(arr2);
        System.out.printf("Медиана: %.1f%n", median2);
        System.out.println(findMedianWithStats(arr2));
        
        // Тест 3: Четное количество с нецелой медианой
        System.out.println("\n3. Тест с четным количеством (нецелая медиана):");
        int[] arr3 = {1, 2, 3, 4, 5, 6};
        System.out.println("Массив: " + Arrays.toString(arr3));
        double median3 = findMedian(arr3);
        System.out.printf("Медиана: %.2f%n", median3);
        System.out.println(findMedianWithStats(arr3));
        
        // Тест 4: Один элемент
        System.out.println("\n4. Тест с одним элементом:");
        int[] arr4 = {42};
        System.out.println("Массив: " + Arrays.toString(arr4));
        double median4 = findMedian(arr4);
        System.out.printf("Медиана: %.1f%n", median4);
        System.out.println(findMedianWithStats(arr4));
        
        // Тест 5: Два элемента
        System.out.println("\n5. Тест с двумя элементами:");
        int[] arr5 = {10, 20};
        System.out.println("Массив: " + Arrays.toString(arr5));
        double median5 = findMedian(arr5);
        System.out.printf("Медиана: %.1f%n", median5);
        System.out.println(findMedianWithStats(arr5));
        
        // Тест 6: Отрицательные числа
        System.out.println("\n6. Тест с отрицательными числами:");
        int[] arr6 = {-10, -5, 0, 5, 10};
        System.out.println("Массив: " + Arrays.toString(arr6));
        double median6 = findMedian(arr6);
        System.out.printf("Медиана: %.1f%n", median6);
        System.out.println(findMedianWithStats(arr6));
        
        // Тест 7: Double массив
        System.out.println("\n7. Тест с числами double:");
        double[] arr7 = {1.5, 2.7, 3.9, 5.1, 6.3, 7.8};
        System.out.println("Массив: " + Arrays.toString(arr7));
        double median7 = findMedian(arr7);
        System.out.printf("Медиана: %.2f%n", median7);
        
        // Тест 8: Демонстрация работы с неотсортированным массивом (предварительная сортировка)
        System.out.println("\n8. Работа с неотсортированным массивом:");
        int[] unsorted = {9, 3, 7, 1, 5, 11, 13, 2, 4, 6};
        System.out.println("Исходный массив: " + Arrays.toString(unsorted));
        Arrays.sort(unsorted);
        System.out.println("Отсортированный: " + Arrays.toString(unsorted));
        double median8 = findMedian(unsorted);
        System.out.printf("Медиана: %.1f%n", median8);
        
        // Тест 9: Большой массив
        System.out.println("\n9. Тест с большим массивом (1001 элемент):");
        int[] large = new int[1001];
        for (int i = 0; i < large.length; i++) {
            large[i] = i * 2;  // Четные числа от 0 до 2000
        }
        long startTime = System.nanoTime();
        double median9 = findMedian(large);
        long endTime = System.nanoTime();
        System.out.printf("Медиана: %.1f%n", median9);
        System.out.printf("Время выполнения: %.3f мкс%n", (endTime - startTime) / 1000.0);
        
        // Тест 10: Сравнение эффективности для отсортированного и неотсортированного
        System.out.println("\n10. Сравнение эффективности:");
        
        int[] testArray = new int[10000];
        for (int i = 0; i < testArray.length; i++) {
            testArray[i] = (int)(Math.random() * 10000);
        }
        
        // Для отсортированного массива
        int[] sorted = testArray.clone();
        long sortStart = System.nanoTime();
        Arrays.sort(sorted);
        long sortTime = System.nanoTime() - sortStart;
        
        long medianStart = System.nanoTime();
        double sortedMedian = findMedian(sorted);
        long medianTime = System.nanoTime() - medianStart;
        
        System.out.println("Отсортированный массив:");
        System.out.printf("  Время сортировки: %.3f мс%n", sortTime / 1_000_000.0);
        System.out.printf("  Время нахождения медианы: %.3f мкс%n", medianTime / 1000.0);
        System.out.printf("  Медиана: %.1f%n", sortedMedian);
        
        // Для неотсортированного массива (с полной сортировкой)
        int[] unsorted2 = testArray.clone();
        long fullStart = System.nanoTime();
        Arrays.sort(unsorted2);
        double unsortedMedian = findMedian(unsorted2);
        long fullTime = System.nanoTime() - fullStart;
        
        System.out.println("\nНеотсортированный массив (с полной сортировкой):");
        System.out.printf("  Общее время: %.3f мс%n", fullTime / 1_000_000.0);
        System.out.printf("  Медиана: %.1f%n", unsortedMedian);
        
        // Вывод сложности алгоритма
        System.out.println("\n" + "=" .repeat(70));
        System.out.println("АНАЛИЗ СЛОЖНОСТИ АЛГОРИТМА:");
        System.out.println("=" .repeat(70));
        System.out.println("• Для отсортированного массива: O(1) - константное время");
        System.out.println("• Для неотсортированного массива: O(N log N) - из-за сортировки");
        System.out.println("• Память: O(1) - дополнительные затраты не требуются");
        System.out.println("\nПреимущества:");
        System.out.println("  ✓ Простота реализации");
        System.out.println("  ✓ Максимальная эффективность для отсортированных данных");
        System.out.println("  ✓ Корректная обработка четного и нечетного количества элементов");
        System.out.println("\nОграничения:");
        System.out.println("  ✗ Требует предварительной сортировки массива");
        System.out.println("  ✗ Не подходит для потоковых данных без сортировки");
    }
}