import java.util.HashMap;
import java.util.Map;

public class CourseCollection {
    public static void main(String[] args) {
        // Наиболее подходящая коллекция: HashMap
        // Ключ — код курса (String), значение — название (String)
        Map<String, String> courses = new HashMap<>();

        // Заполняем данными
        courses.put("CIT", "Computing and Information Technology");
        courses.put("CHI", "Childcare and Early Education");
        courses.put("MVS", "Motor Vehicle Systems");
        courses.put("BTH", "Beauty Therapy");
        courses.put("GDE", "Graphic Design");

        // a. Вывод всех курсов
        System.out.println("Список курсов:");
        for (Map.Entry<String, String> entry : courses.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // b. Получение названия по коду (например, "MVS")
        String code = "MVS";
        String courseName = courses.get(code);
        System.out.println("\nКурс с кодом " + code + ": " + courseName);
    }
}