public class ReverseWithStringBuilder {
    
    public static String reverse(String str) {
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        String test = "Hello";
        System.out.println("Исходная: " + test);
        System.out.println("Перевёрнутая (StringBuilder): " + reverse(test));
    }
}