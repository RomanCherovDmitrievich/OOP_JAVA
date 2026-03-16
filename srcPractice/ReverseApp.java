public class ReverseApp {
    
    /**
     * Метод, возвращающий перевёрнутую строку.
     * @param str исходная строка
     * @return строка в обратном порядке
     */
    public static String reverse(String str) {
        String strRev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            strRev += str.charAt(i);
        }
        return strRev;
    }

    public static void main(String[] args) {
        // Тестирование метода reverse
        String test1 = "Hello";
        String test2 = "Java";
        String test3 = "12345";
        
        System.out.println("Исходная строка: " + test1);
        System.out.println("Перевёрнутая:    " + reverse(test1));
        System.out.println();
        
        System.out.println("Исходная строка: " + test2);
        System.out.println("Перевёрнутая:    " + reverse(test2));
        System.out.println();
        
        System.out.println("Исходная строка: " + test3);
        System.out.println("Перевёрнутая:    " + reverse(test3));
    }
}