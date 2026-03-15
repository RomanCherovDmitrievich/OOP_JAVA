import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class SortedListChecker {
    
    /**
     * Метод проверяет, отсортирован ли список по возрастанию
     * @param list любой список с элементами Integer (ArrayList, LinkedList и т.д.)
     * @return true если список отсортирован по возрастанию или пуст, false в противном случае
     */
    public static boolean isSorted(List<Integer> list) {
        // Пустой список считаем отсортированным
        if (list == null || list.isEmpty()) {
            return true;
        }
        
        // Проверяем каждый элемент с предыдущим
        Integer previous = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            Integer current = list.get(i);
            
            // Если текущий элемент меньше предыдущего - список не отсортирован
            if (current < previous) {
                return false;
            }
            
            previous = current;
        }
        
        return true;
    }
    
    /**
     * Метод проверяет, отсортирован ли список по возрастанию или убыванию
     * @param list любой список с элементами Integer
     * @param ascending true для проверки по возрастанию, false для проверки по убыванию
     * @return true если список отсортирован в указанном порядке или пуст
     */
    public static boolean isSorted(List<Integer> list, boolean ascending) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        
        Integer previous = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            Integer current = list.get(i);
            
            if (ascending) {
                // Проверка по возрастанию
                if (current < previous) {
                    return false;
                }
            } else {
                // Проверка по убыванию
                if (current > previous) {
                    return false;
                }
            }
            
            previous = current;
        }
        
        return true;
    }
    
    /**
     * Расширенная проверка с определением направления сортировки
     * @param list любой список с элементами Integer
     * @return объект Result с информацией о сортировке
     */
    public static SortCheckResult checkSorting(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return new SortCheckResult(true, SortDirection.NONE, "Список пуст");
        }
        
        if (list.size() == 1) {
            return new SortCheckResult(true, SortDirection.BOTH, "Список из одного элемента");
        }
        
        // Определяем направление по первым двум элементам
        Integer first = list.get(0);
        Integer second = list.get(1);
        
        SortDirection direction;
        
        if (first < second) {
            direction = SortDirection.ASCENDING;
        } else if (first > second) {
            direction = SortDirection.DESCENDING;
        } else {
            direction = SortDirection.UNKNOWN; // равны, нужно дальше анализировать
        }
        
        // Проверяем весь список
        Integer previous = first;
        boolean isSorted = true;
        
        for (int i = 1; i < list.size(); i++) {
            Integer current = list.get(i);
            
            if (direction == SortDirection.ASCENDING) {
                if (current < previous) {
                    isSorted = false;
                    break;
                }
            } else if (direction == SortDirection.DESCENDING) {
                if (current > previous) {
                    isSorted = false;
                    break;
                }
            } else {
                // direction == UNKNOWN - пытаемся определить направление
                if (current > previous) {
                    direction = SortDirection.ASCENDING;
                } else if (current < previous) {
                    direction = SortDirection.DESCENDING;
                }
                // если равны - продолжаем с UNKNOWN
            }
            
            previous = current;
        }
        
        if (isSorted) {
            if (direction == SortDirection.UNKNOWN) {
                return new SortCheckResult(true, SortDirection.CONSTANT, 
                    "Список отсортирован (все элементы равны)");
            } else {
                return new SortCheckResult(true, direction, 
                    "Список отсортирован по " + direction.getDescription());
            }
        } else {
            return new SortCheckResult(false, SortDirection.NOT_SORTED, 
                "Список не отсортирован");
        }
    }
    
    // Вспомогательные классы для расширенной проверки
    public enum SortDirection {
        ASCENDING("возрастанию"),
        DESCENDING("убыванию"),
        CONSTANT("все элементы равны"),
        NOT_SORTED("не отсортирован"),
        UNKNOWN("не определено"),
        BOTH("любому (один элемент)"),
        NONE("отсутствует (пустой список)");
        
        private String description;
        
        SortDirection(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    public static class SortCheckResult {
        private boolean isSorted;
        private SortDirection direction;
        private String message;
        
        public SortCheckResult(boolean isSorted, SortDirection direction, String message) {
            this.isSorted = isSorted;
            this.direction = direction;
            this.message = message;
        }
        
        public boolean isSorted() {
            return isSorted;
        }
        
        public SortDirection getDirection() {
            return direction;
        }
        
        public String getMessage() {
            return message;
        }
        
        @Override
        public String toString() {
            return String.format("Отсортирован: %s, Направление: %s, Детали: %s", 
                isSorted ? "ДА" : "НЕТ", 
                direction.getDescription(), 
                message);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("ПРОВЕРКА ОТСОРТИРОВАННОСТИ СПИСКОВ");
        
        // Тестируем с ArrayList
        System.out.println("\n1. ТЕСТИРОВАНИЕ С ARRAYLIST:");
        
        List<Integer> arrayList1 = new ArrayList<>();
        arrayList1.add(1);
        arrayList1.add(2);
        arrayList1.add(3);
        arrayList1.add(4);
        arrayList1.add(5);
        testList(arrayList1, "ArrayList [1,2,3,4,5]");
        
        List<Integer> arrayList2 = new ArrayList<>();
        arrayList2.add(5);
        arrayList2.add(4);
        arrayList2.add(3);
        arrayList2.add(2);
        arrayList2.add(1);
        testList(arrayList2, "ArrayList [5,4,3,2,1]");
        
        List<Integer> arrayList3 = new ArrayList<>();
        arrayList3.add(1);
        arrayList3.add(3);
        arrayList3.add(2);
        arrayList3.add(4);
        arrayList3.add(5);
        testList(arrayList3, "ArrayList [1,3,2,4,5]");
        
        // Тестируем с LinkedList
        System.out.println("\n2. ТЕСТИРОВАНИЕ С LINKEDLIST:");
        
        
        List<Integer> linkedList1 = new LinkedList<>();
        linkedList1.add(10);
        linkedList1.add(20);
        linkedList1.add(30);
        linkedList1.add(40);
        testList(linkedList1, "LinkedList [10,20,30,40]");
        
        List<Integer> linkedList2 = new LinkedList<>();
        linkedList2.add(100);
        linkedList2.add(90);
        linkedList2.add(80);
        linkedList2.add(70);
        testList(linkedList2, "LinkedList [100,90,80,70]");
        
        List<Integer> linkedList3 = new LinkedList<>();
        linkedList3.add(5);
        linkedList3.add(5);
        linkedList3.add(5);
        linkedList3.add(5);
        testList(linkedList3, "LinkedList [5,5,5,5]");
        
        // Тестируем граничные случаи
        System.out.println("\n3. ТЕСТИРОВАНИЕ ГРАНИЧНЫХ СЛУЧАЕВ:");
        
        
        List<Integer> emptyList = new ArrayList<>();
        testList(emptyList, "Пустой список");
        
        List<Integer> singleElementList = new LinkedList<>();
        singleElementList.add(42);
        testList(singleElementList, "Список с одним элементом [42]");
        
        List<Integer> nullList = null;
        System.out.println("\nПроверка null списка:");
        System.out.println("isSorted(null): " + isSorted(null));
        System.out.println("Расширенная проверка null: " + checkSorting(null));
        
        // Тестирование с указанием направления
        System.out.println("\n4. ТЕСТИРОВАНИЕ С УКАЗАНИЕМ НАПРАВЛЕНИЯ:");
        
        List<Integer> testList = new ArrayList<>();
        testList.add(1);
        testList.add(2);
        testList.add(3);
        testList.add(2);
        
        System.out.println("Список: [1,2,3,2]");
        System.out.println("По возрастанию: " + isSorted(testList, true));
        System.out.println("По убыванию: " + isSorted(testList, false));
    }
    
    private static void testList(List<Integer> list, String description) {
        System.out.println("\n" + description + ":");
        System.out.println("  Базовая проверка: " + (isSorted(list) ? "ДА" : "НЕТ"));
        System.out.println("  Расширенная проверка: " + checkSorting(list));
    }
}