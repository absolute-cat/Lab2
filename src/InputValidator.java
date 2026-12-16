import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Перевірка правильності введених даних.
 */
public class InputValidator {
    // Літери (українські та латинські), можна дефіс або апостроф: Іваненко, Нечуй-Левицький, Мар'яна
    private static final String NAME_REGEX = "[A-Za-zА-ЩЬЮЯҐЄІЇа-щьюяґєії]+([-'’][A-Za-zА-ЩЬЮЯҐЄІЇа-щьюяґєії]+)*";
    // Український номер: +380XXXXXXXXX або 0XXXXXXXXX
    private static final String PHONE_REGEX = "(\\+380|0)\\d{9}";
    // Назва вулиці: літери, цифри, пробіли, крапки, дефіси, апострофи; має містити хоча б одну літеру
    private static final String STREET_REGEX = "(?=.*[A-Za-zА-ЩЬЮЯҐЄІЇа-щьюяґєії])[A-Za-zА-ЩЬЮЯҐЄІЇа-щьюяґєії0-9 .'’-]+";
    // Номер будинку: 12, 12А, 12/1, 12-Б
    private static final String HOUSE_REGEX = "[1-9]\\d{0,3}([-/]?[А-ЯҐЄІЇа-яґєіїA-Za-z0-9]{1,3})?";
    // Номер квартири: ціле число від 1
    private static final String APARTMENT_REGEX = "[1-9]\\d{0,3}";

    // uuuu + STRICT — щоб 31.02.2005 вважалось помилкою
    public static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final int MIN_AGE = 14;
    private static final int MAX_AGE = 100;

    public static boolean isValidName(String s) {
        return s != null && s.length() <= 50 && s.matches(NAME_REGEX);
    }

    /** Повертає дату або null, якщо формат чи значення некоректні. */
    public static LocalDate parseBirthDate(String s) {
        if (s == null) {
            return null;
        }
        try {
            LocalDate date = LocalDate.parse(s, DATE_FORMAT);
            LocalDate today = LocalDate.now();
            if (date.isAfter(today.minusYears(MIN_AGE)) || date.isBefore(today.minusYears(MAX_AGE))) {
                return null;
            }
            return date;
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static boolean isValidPhone(String s) {
        return s != null && s.matches(PHONE_REGEX);
    }

    public static boolean isValidStreet(String s) {
        return s != null && s.length() <= 100 && s.matches(STREET_REGEX);
    }

    public static boolean isValidHouse(String s) {
        return s != null && s.matches(HOUSE_REGEX);
    }

    public static boolean isValidApartment(String s) {
        return s != null && s.matches(APARTMENT_REGEX);
    }
}
