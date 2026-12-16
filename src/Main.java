import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

/**
 * Консольна програма "Журнал куратора".
 * Зчитує дані з командного рядка, перевіряє їх і передає в модель (CuratorJournal).
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    private static final PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
    private static final CuratorJournal journal = new CuratorJournal();

    public static void main(String[] args) {
        while (true) {
            out.println();
            out.println("===== Журнал куратора =====");
            out.println("1 - Додати запис");
            out.println("2 - Показати всі записи");
            out.println("0 - Вихід");
            out.print("Ваш вибір: ");

            if (!scanner.hasNextLine()) {
                return;
            }
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addEntry();
                case "2" -> showEntries();
                case "0" -> {
                    out.println("До побачення!");
                    return;
                }
                default -> out.println("Невідома команда, спробуйте ще раз.");
            }
        }
    }

    private static void addEntry() {
        out.println("\n--- Новий запис ---");

        // Кожне поле запитується, доки не буде введене правильно;
        // уже правильно введені поля зберігаються і повторно не запитуються.
        String lastName = readValid("Прізвище студента: ", InputValidator::isValidName,
                "Прізвище має містити лише літери (можна дефіс або апостроф).");
        String firstName = readValid("Ім'я студента: ", InputValidator::isValidName,
                "Ім'я має містити лише літери (можна дефіс або апостроф).");
        String birth = readValid("Дата народження (дд.мм.рррр): ",
                s -> InputValidator.parseBirthDate(s) != null,
                "Некоректна дата. Формат дд.мм.рррр, вік студента від 14 до 100 років.");
        LocalDate birthDate = InputValidator.parseBirthDate(birth);
        String phone = readValid("Телефон (+380XXXXXXXXX або 0XXXXXXXXX): ", InputValidator::isValidPhone,
                "Некоректний номер телефону.");
        out.println("Домашня адреса:");
        String street = readValid("  Вулиця: ", InputValidator::isValidStreet,
                "Некоректна назва вулиці.");
        String house = readValid("  Будинок: ", InputValidator::isValidHouse,
                "Некоректний номер будинку (приклади: 12, 12А, 12/1).");
        String apartment = readValid("  Квартира: ", InputValidator::isValidApartment,
                "Номер квартири має бути додатним числом.");

        // Усі дані коректні — передаємо їх у модель
        Address address = new Address(street, house, apartment);
        JournalEntry entry = new JournalEntry(lastName, firstName, birthDate, phone, address);
        journal.addEntry(entry);
        out.println("Запис успішно додано!");
    }

    private static String readValid(String prompt, Predicate<String> validator, String errorMessage) {
        while (true) {
            out.print(prompt);
            if (!scanner.hasNextLine()) {
                out.println("\nВведення завершено.");
                System.exit(0);
            }
            String input = scanner.nextLine().trim();
            if (validator.test(input)) {
                return input;
            }
            out.println("Помилка: " + errorMessage + " Спробуйте ще раз.");
        }
    }

    private static void showEntries() {
        out.println("\n--- Усі записи журналу ---");
        if (journal.isEmpty()) {
            out.println("Журнал порожній.");
            return;
        }
        List<JournalEntry> entries = journal.getAllEntries();
        for (int i = 0; i < entries.size(); i++) {
            out.println((i + 1) + ". " + entries.get(i));
        }
    }
}
