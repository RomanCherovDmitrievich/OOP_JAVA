import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class DataValidator {

    /**
     * Проверяет, является ли строка корректным email-адресом.
     * Поддерживаются домены второго и более уровней (например, user@ftk.spbstu.ru).
     * Логика: login может содержать буквы, цифры, точки, дефисы, подчёркивания.
     * Доменная часть: буквы, цифры, дефисы, точки, оканчивается на буквенный TLD от 2 до 6 символов.
     */
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        // Регулярное выражение:
        // [a-zA-Z0-9._-]+  — логин (хотя бы один символ из разрешённых)
        // @
        // ([a-zA-Z0-9-]+\.)+ — домен второго и более уровней (повторяется группа "слово.")
        // [a-zA-Z]{2,6}      — TLD (от 2 до 6 букв)
        String regex = "^[a-zA-Z0-9._-]+@([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";
        return Pattern.matches(regex, email);
    }

    /**
     * Проверяет, является ли строка российским номером телефона.
     * Допустимые форматы:
     * +7 (XXX) XXX-XX-XX
     * 8 (XXX) XXX-XX-XX
     * +7XXXXXXXXX
     * 8XXXXXXXXX
     * Пробелы, скобки и дефисы игнорируются (они не обязательны).
     */
    public static boolean isValidPhoneNumber(String phone) {
        if (phone == null) return false;
        // Удаляем все символы, кроме цифр и '+' в начале
        String cleaned = phone.replaceAll("[^0-9+]", "");
        // Должно начинаться с +7 или 8, затем ровно 10 цифр
        if (cleaned.matches("^\\+7\\d{10}$")) return true; // +7 и 10 цифр после
        if (cleaned.matches("^8\\d{10}$")) return true;    // 8 и 10 цифр после (всего 11 цифр)
        // Альтернативно, если номер уже содержит код 7 или 8, то после него должно быть 10 цифр
        // Можно проверить длину после удаления лишнего
        if (cleaned.matches("^(\\+7|8)\\d{10}$")) return true;
        return false;
    }

    /**
     * Проверяет пароль на соответствие требованиям безопасности:
     * - не менее 8 символов
     * - хотя бы одна заглавная буква
     * - хотя бы одна строчная буква
     * - хотя бы одна цифра
     * - хотя бы один специальный символ из набора !@#$%^&*
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
        String specialChars = "!@#$%^&*";
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (specialChars.indexOf(c) >= 0) hasSpecial = true;
        }
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }

    /**
     * Проверяет, содержит ли текст дату в формате ДД.ММ.ГГГГ.
     * Учитывается количество дней в месяце и високосные года.
     * Используется регулярное выражение с дополнительной проверкой через Matcher.
     */
    public static boolean containsDate(String text) {
        if (text == null) return false;
        // Регулярное выражение для поиска даты вида ДД.ММ.ГГГГ
        // День: 01-31, месяц: 01-12, год: 0000-9999
        String regex = "\\b(0[1-9]|[12][0-9]|3[01])\\.(0[1-9]|1[0-2])\\.(\\d{4})\\b";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String dayStr = matcher.group(1);
            String monthStr = matcher.group(2);
            String yearStr = matcher.group(3);

            int day = Integer.parseInt(dayStr);
            int month = Integer.parseInt(monthStr);
            int year = Integer.parseInt(yearStr);

            if (isValidDate(day, month, year)) {
                return true; // Нашли корректную дату
            }
        }
        return false; // ни одна дата не прошла проверку
    }

    // Вспомогательный метод для проверки корректности дня с учётом месяца и високосности
    private static boolean isValidDate(int day, int month, int year) {
        if (month < 1 || month > 12 || day < 1) return false;

        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        // Проверка на високосный год для февраля
        if (month == 2) {
            boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            return day <= (isLeap ? 29 : 28);
        } else {
            return day <= daysInMonth[month - 1];
        }
    }

    // Демонстрация работы методов
    public static void main(String[] args) {
        System.out.println("=== Тестирование Email ===");
        testEmail("user@example.com", true);
        testEmail("first.last@sub.domain.co", true);
        testEmail("invalid-email", false);
        testEmail("user@.com", false);
        testEmail("user@domain.c", false);
        testEmail("user@domain.toolongtld", false); // TLD больше 6 символов

        System.out.println("\n=== Тестирование телефона ===");
        testPhone("+7 (912) 345-67-89", true);
        testPhone("8(912)3456789", true);
        testPhone("89123456789", true);
        testPhone("+79123456789", true);
        testPhone("1234567", false);
        testPhone("+7 123 456 78 90", true);
        testPhone("8-123-456-78-90", true);
        testPhone("+375 29 1234567", false); // белорусский номер

        System.out.println("\n=== Тестирование пароля ===");
        testPassword("Passw0rd!", true);
        testPassword("password", false);
        testPassword("PASSWORD1", false);
        testPassword("Pass1!", false); // меньше 8 символов
        testPassword("P@ssw0rd", true);
        testPassword("Strong#2023", true);

        System.out.println("\n=== Тестирование наличия даты ===");
        testContainsDate("Сегодня 29.02.2020", true);  // високосный
        testContainsDate("Некорректная дата 31.04.2023", false); // апреля 30 дней
        testContainsDate("Мой день рождения 15.05.1990", true);
        testContainsDate("29.02.2021", false); // не високосный
        testContainsDate("Текст без даты", false);
        testContainsDate("Дата 31.12.2024 и ещё текст", true);
        testContainsDate("32.01.2023", false); // день > 31
    }

    private static void testEmail(String email, boolean expected) {
        boolean result = isValidEmail(email);
        System.out.printf("Email %-30s: %s (ожидалось %b)%n",
                "\"" + email + "\"", result == expected ? "PASSED" : "FAILED", expected);
    }

    private static void testPhone(String phone, boolean expected) {
        boolean result = isValidPhoneNumber(phone);
        System.out.printf("Телефон %-25s: %s (ожидалось %b)%n",
                "\"" + phone + "\"", result == expected ? "PASSED" : "FAILED", expected);
    }

    private static void testPassword(String password, boolean expected) {
        boolean result = isValidPassword(password);
        System.out.printf("Пароль %-15s: %s (ожидалось %b)%n",
                "\"" + password + "\"", result == expected ? "PASSED" : "FAILED", expected);
    }

    private static void testContainsDate(String text, boolean expected) {
        boolean result = containsDate(text);
        System.out.printf("Текст %-35s: %s (ожидалось %b)%n",
                "\"" + text + "\"", result == expected ? "PASSED" : "FAILED", expected);
    }
}