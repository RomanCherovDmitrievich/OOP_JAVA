import java.util.regex.Pattern;

/**
 * Класс для проверки формата российского номера телефона.
 * Допустимые форматы: +7XXXXXXXXXX, 8XXXXXXXXXX (где X — цифра).
 * Разрешается наличие пробелов, дефисов, скобок и других разделителей,
 * которые игнорируются при проверке.
 */
class RussianPhoneValidator {
    public static boolean isValid(String phone) {
        if (phone == null) return false;
        // Удаляем все символы, кроме цифр и '+' в начале
        String cleaned = phone.replaceAll("[^\\d+]", "");
        // Если есть '+', он должен быть первым и далее 11 цифр, начинающихся с 7
        if (cleaned.startsWith("+")) {
            return cleaned.length() == 12 && cleaned.substring(1).matches("\\d{11}") && cleaned.charAt(1) == '7';
        }
        // Иначе должно быть 11 цифр, начинающихся с 7 или 8
        return cleaned.length() == 11 && (cleaned.startsWith("7") || cleaned.startsWith("8"));
    }
}

/**
 * Класс для упрощённой проверки формата email.
 * Проверяет наличие '@', точки в домене, допустимые символы (английские буквы, цифры, точка, дефис, подчёркивание),
 * и что домен верхнего уровня содержит не менее двух букв.
 */
class EmailValidator {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );

    public static boolean isValid(String email) {
        if (email == null) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }
}

/**
 * Класс для проверки формата СНИЛС.
 * Ожидаемый формат: "ччч-ччч-ччч чч" (три группы по три цифры, разделённые дефисами, пробел и две цифры).
 */
class SnilsValidator {
    private static final Pattern SNILS_PATTERN = Pattern.compile(
            "^\\d{3}-\\d{3}-\\d{3} \\d{2}$"
    );

    public static boolean isValid(String snils) {
        if (snils == null) return false;
        return SNILS_PATTERN.matcher(snils.trim()).matches();
    }
}

/**
 * Класс для проверки формата серии и номера паспорта.
 * Ожидается строка из 4 цифр, пробела и 6 цифр (например, "1234 567890").
 * Допускаются лидирующие и завершающие пробелы.
 */
class PassportValidator {
    private static final Pattern PASSPORT_PATTERN = Pattern.compile(
            "^\\d{4} \\d{6}$"
    );

    public static boolean isValid(String passport) {
        if (passport == null) return false;
        return PASSPORT_PATTERN.matcher(passport.trim()).matches();
    }
}

/**
 * Класс для проверки формата ИНН физического лица (12 цифр).
 */
class InnValidator {
    private static final Pattern INN_PATTERN = Pattern.compile(
            "^\\d{12}$"
    );

    public static boolean isValid(String inn) {
        if (inn == null) return false;
        return INN_PATTERN.matcher(inn.trim()).matches();
    }
}

/**
 * Демонстрация работы валидаторов.
 */
public class Main {
    public static void main(String[] args) {
        // Примеры телефонных номеров
        System.out.println("Телефон:");
        System.out.println(RussianPhoneValidator.isValid("+7 123 456-78-90")); // true
        System.out.println(RussianPhoneValidator.isValid("8 (123) 456-78-90")); // true
        System.out.println(RussianPhoneValidator.isValid("12345678901")); // false

        // Примеры email
        System.out.println("\nEmail:");
        System.out.println(EmailValidator.isValid("test@example.com")); // true
        System.out.println(EmailValidator.isValid("user.name@domain.co")); // true
        System.out.println(EmailValidator.isValid("invalid-email")); // false

        // Примеры СНИЛС
        System.out.println("\nСНИЛС:");
        System.out.println(SnilsValidator.isValid("123-456-789 01")); // true
        System.out.println(SnilsValidator.isValid("12345678901")); // false

        // Примеры паспорта
        System.out.println("\nПаспорт:");
        System.out.println(PassportValidator.isValid("1234 567890")); // true
        System.out.println(PassportValidator.isValid("1234567890")); // false

        // Примеры ИНН
        System.out.println("\nИНН:");
        System.out.println(InnValidator.isValid("123456789012")); // true
        System.out.println(InnValidator.isValid("12345678901")); // false
    }
}