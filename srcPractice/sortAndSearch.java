import java.util.Random;

public class sortAndSearch {
    public static void main(String[] args) {
        // b. Create an integer array named numbers that will hold 50 values
        int[] numbers = new int[50];
        
        // c. Fill the array with integer values between 0 and 100
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(101); // 0-100 включительно
        }
        
        // d. Display the contents under heading "Unordered list"
        System.out.println("Unordered list:");
        displayArray(numbers);
        System.out.println();
        
        // Создаем копии исходного массива для каждого метода сортировки
        int[] bubbleArray = numbers.clone();
        int[] selectionArray = numbers.clone();
        int[] mergeArray = numbers.clone();
        
        // Сортировка пузырьком
        System.out.println("Bubble Sort:");
        long startTime = System.nanoTime();
        bubbleSort(bubbleArray);
        long endTime = System.nanoTime();
        displayArray(bubbleArray);
        System.out.printf("Time: %.3f ms%n%n", (endTime - startTime) / 1_000_000.0);
        
        // Сортировка выбором
        System.out.println("Selection Sort:");
        startTime = System.nanoTime();
        selectionSort(selectionArray);
        endTime = System.nanoTime();
        displayArray(selectionArray);
        System.out.printf("Time: %.3f ms%n%n", (endTime - startTime) / 1_000_000.0);
        
        // Сортировка слиянием
        System.out.println("Merge Sort:");
        startTime = System.nanoTime();
        mergeSort(mergeArray, 0, mergeArray.length - 1);
        endTime = System.nanoTime();
        displayArray(mergeArray);
        System.out.printf("Time: %.3f ms%n%n", (endTime - startTime) / 1_000_000.0);
        
        // Проверка, что все массивы отсортированы одинаково
        System.out.println("Verification - all arrays are sorted correctly:");
        System.out.println("Bubble sort correct: " + isSorted(bubbleArray));
        System.out.println("Selection sort correct: " + isSorted(selectionArray));
        System.out.println("Merge sort correct: " + isSorted(mergeArray));
        
        // Сравнительный анализ с разными размерами массивов
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARATIVE PERFORMANCE ANALYSIS");
        System.out.println("=".repeat(70));
        
        int[] sizes = {50, 100, 500, 1000, 5000, 10000};
        System.out.printf("%-10s %-15s %-15s %-15s%n", "Size", "Bubble (ms)", "Selection (ms)", "Merge (ms)");
        System.out.println("-".repeat(60));
        
        for (int size : sizes) {
            // Создаем тестовый массив
            int[] testArray = new int[size];
            for (int i = 0; i < size; i++) {
                testArray[i] = random.nextInt(1001); // 0-1000 для большей вариативности
            }
            
            // Тестируем Bubble Sort
            int[] testBubble = testArray.clone();
            startTime = System.nanoTime();
            bubbleSort(testBubble);
            endTime = System.nanoTime();
            double bubbleTime = (endTime - startTime) / 1_000_000.0;
            
            // Тестируем Selection Sort
            int[] testSelection = testArray.clone();
            startTime = System.nanoTime();
            selectionSort(testSelection);
            endTime = System.nanoTime();
            double selectionTime = (endTime - startTime) / 1_000_000.0;
            
            // Тестируем Merge Sort
            int[] testMerge = testArray.clone();
            startTime = System.nanoTime();
            mergeSort(testMerge, 0, testMerge.length - 1);
            endTime = System.nanoTime();
            double mergeTime = (endTime - startTime) / 1_000_000.0;
            
            System.out.printf("%-10d %-15.3f %-15.3f %-15.3f%n", 
                    size, bubbleTime, selectionTime, mergeTime);
        }
    }
    
    // Метод для отображения массива в удобном формате
    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%3d ", arr[i]);
            // Печатаем по 10 чисел в строке для удобства чтения
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
        if (arr.length % 10 != 0) {
            System.out.println();
        }
    }
    
    // BUBBLE SORT (Пузырьковая сортировка)
    // Сложность: O(n²) в худшем и среднем случае, O(n) в лучшем (если массив уже отсортирован)
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Меняем элементы местами
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            
            // Если не было обменов, массив уже отсортирован
            if (!swapped) {
                break;
            }
        }
    }
    
    // SELECTION SORT (Сортировка выбором)
    // Сложность: O(n²) во всех случаях
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            // Находим минимальный элемент в неотсортированной части
            int minIndex = i;
            
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            
            // Меняем местами найденный минимальный элемент с первым элементом
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }
    
    // MERGE SORT (Сортировка слиянием)
    // Сложность: O(n log n) во всех случаях
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            // Находим середину
            int middle = left + (right - left) / 2;
            
            // Рекурсивно сортируем две половины
            mergeSort(arr, left, middle);
            mergeSort(arr, middle + 1, right);
            
            // Сливаем отсортированные половины
            merge(arr, left, middle, right);
        }
    }
    
    // Вспомогательный метод для слияния двух отсортированных подмассивов
    private static void merge(int[] arr, int left, int middle, int right) {
        // Размеры временных подмассивов
        int n1 = middle - left + 1;
        int n2 = right - middle;
        
        // Создаем временные массивы
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        
        // Копируем данные во временные массивы
        for (int i = 0; i < n1; i++) {
            leftArray[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = arr[middle + 1 + j];
        }
        
        // Сливаем временные массивы обратно в основной
        int i = 0, j = 0;
        int k = left;
        
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }
        
        // Копируем оставшиеся элементы leftArray
        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        
        // Копируем оставшиеся элементы rightArray
        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }
    
    // Метод для проверки, отсортирован ли массив
    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
}