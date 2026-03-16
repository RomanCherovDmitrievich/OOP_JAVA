public class StringVsStringBuilderDemo {
    public static void main(String[] args) {
        // Работа с String (неизменяемый объект)
        String str1 = "Hello";
        System.out.println("String:");
        System.out.println("  str1 = " + str1);
        System.out.println("  hashCode до изменений: " + str1.hashCode());
        
        str1 = str1 + " World"; // Создаётся новый объект String
        System.out.println("  После str1 = str1 + \" World\": " + str1);
        System.out.println("  hashCode после: " + str1.hashCode());
        System.out.println("  (hashCode изменился, потому что создан новый объект)");
        
        System.out.println();
        
        // Работа с StringBuilder (изменяемый объект)
        StringBuilder str2 = new StringBuilder("Hello");
        System.out.println("StringBuilder:");
        System.out.println("  str2 = " + str2);
        System.out.println("  hashCode до изменений: " + str2.hashCode());
        
        str2.append(" World"); // Модифицируется тот же объект
        System.out.println("  После str2.append(\" World\"): " + str2);
        System.out.println("  hashCode после: " + str2.hashCode());
        System.out.println("  (hashCode не изменился, объект тот же)");
        
        System.out.println("\nВывод: String неизменяем, StringBuilder изменяем.");
    }
}