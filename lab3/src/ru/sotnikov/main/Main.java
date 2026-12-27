package ru.sotnikov.main;

import ru.sotnikov.math.Fraction;
import ru.sotnikov.people.Name;
import ru.sotnikov.secret.Secret;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Точка входа (Задание 7.2).
 * Дружественный интерфейс: меню, ввод с клавиатуры, проверка данных.
 * Демонстрирует все решённые задачи варианта 8.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Задание 7.3: если переданы аргументы командной строки — сразу степень
        if (args != null && args.length >= 2) {
            try {
                double res = PolyMethods.power(args[0], args[1]);
                System.out.println("Аргументы командной строки: " + args[0] + " ^ " + args[1] + " = " + res);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: аргументы командной строки должны быть целыми числами.");
            }
            System.out.println();
        }

        System.out.println("  Лабораторная работа №3 — Вариант 8");
        System.out.println("  Сотников Владислав БАС-1-22");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт меню: ", 0, 8);
            System.out.println();
            switch (choice) {
                case 1 -> demoFraction();
                case 2 -> demoName();
                case 3 -> demoSecret();
                case 4 -> demoSum();
                case 5 -> demoEqualsAndClone();
                case 6 -> demoPower();
                case 7 -> demoPackagesInfo();
                case 8 -> {
                    System.out.println("Полная демонстрация всех задач подряд...\n");
                    demoFraction();
                    demoName();
                    demoSecret();
                    demoSum();
                    demoEqualsAndClone();
                    demoPower();
                    demoPackagesInfo();
                }
                case 0 -> {
                    running = false;
                    System.out.println("Выход. До свидания!");
                }
                default -> System.out.println("Неизвестный пункт меню.");
            }
            if (running) {
                System.out.println("\nНажмите Enter для продолжения...");
                sc.nextLine();
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("──────────── МЕНЮ ────────────");
        System.out.println("1. Дробь (Fraction) — задания 1.4, 3.1, 4.2, 6.1, 8.3");
        System.out.println("2. Имя (Name) — задание 1.7");
        System.out.println("3. Секрет (Secret) — задание 2.2");
        System.out.println("4. Сложение чисел (полиморфизм) — задание 5.1");
        System.out.println("5. equals + clone дроби — задания 6.1 и 8.3");
        System.out.println("6. Возведение в степень — задание 7.3");
        System.out.println("7. Информация о пакетах — задание 7.1 / 7.2");
        System.out.println("8. Полная демонстрация всего");
        System.out.println("0. Выход");
        System.out.println("──────────────────────────────");
    }

    // Демонстрации

    private static void demoFraction() {
        System.out.println("Дробь (неизменяемая, Number, Cloneable)");
        try {
            System.out.println("Введите первую дробь:");
            Fraction f1 = readFraction();
            System.out.println("Создана: " + f1);
            System.out.println("  числитель = " + f1.getNumerator() + ", знаменатель = " + f1.getDenominator());
            System.out.println("  doubleValue() = " + f1.doubleValue());

            System.out.println("\nВведите вторую дробь:");
            Fraction f2 = readFraction();
            System.out.println("Создана: " + f2);

            System.out.println("\nОперации:");
            System.out.println("  " + f1 + " + " + f2 + " = " + f1.add(f2));
            System.out.println("  " + f1 + " - " + f2 + " = " + f1.subtract(f2));
            System.out.println("  " + f1 + " * " + f2 + " = " + f1.multiply(f2));
            try {
                System.out.println("  " + f1 + " / " + f2 + " = " + f1.divide(f2));
            } catch (ArithmeticException e) {
                System.out.println("  Деление: " + e.getMessage());
            }

            System.out.println("\nОперации с целым числом:");
            int n = readInt("Введите целое число: ");
            System.out.println("  " + f1 + " + " + n + " = " + f1.add(n));
            System.out.println("  " + f1 + " * " + n + " = " + f1.multiply(n));

            // проверка отрицательного знаменателя
            System.out.println("\nПроверка отрицательного знаменателя (автоматически):");
            Fraction neg = new Fraction(3, -4);
            System.out.println("  new Fraction(3, -4) → " + neg);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demoName() {
        System.out.println("Имя (неизменяемое)");
        try {
            System.out.println("Пример 1 — только имя:");
            String first = readNonEmptyString("Имя: ");
            Name n1 = new Name(first);
            System.out.println("  → " + n1);

            System.out.println("\nПример 2 — фамилия и имя:");
            String last = readOptionalString("Фамилия (можно Enter): ");
            first = readNonEmptyString("Имя: ");
            Name n2 = new Name(emptyToNull(last), first);
            System.out.println("  → " + n2);

            System.out.println("\nПример 3 — полное ФИО:");
            last = readOptionalString("Фамилия (можно Enter): ");
            first = readOptionalString("Имя (можно Enter): ");
            String middle = readOptionalString("Отчество (можно Enter): ");
            Name n3 = new Name(emptyToNull(last), emptyToNull(first), emptyToNull(middle));
            System.out.println("  → " + n3);
            System.out.println("  getLastName()  = " + n3.getLastName());
            System.out.println("  getFirstName() = " + n3.getFirstName());
            System.out.println("  getMiddleName()= " + n3.getMiddleName());

            System.out.println("\nПроверка ошибки (все поля пустые):");
            try {
                new Name(null, null, null);
            } catch (IllegalArgumentException e) {
                System.out.println("  Поймано: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demoSecret() {
        System.out.println("Секрет");
        try {
            String keeper1 = readNonEmptyString("Имя первого хранителя: ");
            String text = readNonEmptyString("Текст секрета: ");
            Secret s1 = new Secret(keeper1, text);
            System.out.println("Создан: " + s1);
            System.out.println("  номер по порядку: " + s1.getOrderNumber());
            System.out.println("  людей после него: " + s1.getPeopleAfter());

            String keeper2 = readNonEmptyString("\nИмя второго хранителя (передача секрета): ");
            Secret s2 = new Secret(s1, keeper2);
            System.out.println("Создан: " + s2);
            System.out.println("  номер по порядку: " + s2.getOrderNumber());
            System.out.println("  людей после s1: " + s1.getPeopleAfter());
            System.out.println("  getNthPerson(0) у s2 = " + s2.getNthPerson(0));
            System.out.println("  getNthPerson(-1) у s2 = " + s2.getNthPerson(-1));
            System.out.println("  getNthPerson(1) у s1 = " + s1.getNthPerson(1));

            // попытка передать уже переданный секрет
            System.out.println("\nПопытка передать s1 ещё раз:");
            try {
                new Secret(s1, "Третий");
            } catch (IllegalStateException e) {
                System.out.println("  Поймано: " + e.getMessage());
            }

            String keeper3 = readNonEmptyString("\nИмя третьего хранителя (передача от второго): ");
            Secret s3 = new Secret(s2, keeper3);
            System.out.println("Создан: " + s3);
            System.out.println("  людей после s1: " + s1.getPeopleAfter());
            System.out.println("  getNthPerson(2) у s1 = " + s1.getNthPerson(2));

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demoSum() {
        System.out.println("Сложение (полиморфизм Number) — задание 5.1");
        try {
            // Пример 1: 2 + 3/5 + 2.3
            System.out.println("Пример 1: 2 + 3/5 + 2.3");
            System.out.println("Введите дробь 3/5 (или любую):");
            Fraction f1 = readFraction();
            PolyMethods.printSum("2 + " + f1 + " + 2.3", 2, f1, 2.3);

            // Пример 2: 3.6 + 49/12 + 3 + 3/2
            System.out.println("\nПример 2: 3.6 + 49/12 + 3 + 3/2");
            System.out.println("Введите первую дробь (49/12):");
            Fraction f2 = readFraction();
            System.out.println("Введите вторую дробь (3/2):");
            Fraction f3 = readFraction();
            PolyMethods.printSum("3.6 + " + f2 + " + 3 + " + f3, 3.6, f2, 3, f3);

            // Пример 3: 1/3 + 1
            System.out.println("\nПример 3: 1/3 + 1");
            System.out.println("Введите дробь 1/3:");
            Fraction f4 = readFraction();
            PolyMethods.printSum(f4 + " + 1", f4, 1);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demoEqualsAndClone() {
        System.out.println("equals и clone дроби (задания 6.1 и 8.3)");
        try {
            System.out.println("Введите дробь:");
            Fraction original = readFraction();
            System.out.println("Оригинал: " + original);

            Fraction copy = original.clone();
            System.out.println("Клон:     " + copy);
            System.out.println("original == copy      → " + (original == copy));
            System.out.println("original.equals(copy) → " + original.equals(copy));
            System.out.println("hashCode original: " + original.hashCode());
            System.out.println("hashCode copy:     " + copy.hashCode());

            System.out.println("\nВведите другую дробь для сравнения:");
            Fraction other = readFraction();
            System.out.println(original + " equals " + other + " → " + original.equals(other));

            // одинаковые по значению, но разные объекты
            Fraction sameValue = new Fraction(original.getNumerator(), original.getDenominator());
            System.out.println("\nnew Fraction(те же числ./знам.): " + sameValue);
            System.out.println("equals → " + original.equals(sameValue));
            System.out.println("==     → " + (original == sameValue));

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demoPower() {
        System.out.println("Возведение в степень (задание 7.3)");
        try {
            String x = readNonEmptyString("Основание X (целое): ");
            String y = readNonEmptyString("Показатель Y (целое): ");
            double result = PolyMethods.power(x, y);
            System.out.println(x + " ^ " + y + " = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно вводить целые числа.");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demoPackagesInfo() {
        System.out.println("Структура пакетов (задания 7.1 и 7.2)");
        System.out.println("Пакеты (трёхсоставные: ru.sotnikov.*):");
        System.out.println("  ru.sotnikov.math     → Fraction");
        System.out.println("  ru.sotnikov.people   → Name");
        System.out.println("  ru.sotnikov.secret   → Secret");
        System.out.println("  ru.sotnikov.main     → Main, PolyMethods  (единственная точка входа)");
        System.out.println();
        System.out.println("Текущий класс Main находится в пакете: " + Main.class.getPackageName());
        System.out.println("Класс Fraction находится в пакете:    " + Fraction.class.getPackageName());
        System.out.println("Класс Name находится в пакете:        " + Name.class.getPackageName());
        System.out.println("Класс Secret находится в пакете:      " + Secret.class.getPackageName());
    }

    // Вспомогательный ввод

    private static Fraction readFraction() {
        while (true) {
            try {
                int num = readInt("  Числитель: ");
                int den = readInt("  Знаменатель (≠ 0): ");
                return new Fraction(num, den);
            } catch (IllegalArgumentException e) {
                System.out.println("  " + e.getMessage() + ". Повторите ввод.");
            }
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Введите число от " + min + " до " + max + ".");
        }
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Строка не может быть пустой. Повторите ввод.");
        }
    }

    private static String readOptionalString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String emptyToNull(String s) {
        return (s == null || s.isEmpty()) ? null : s;
    }
}
