package ru.sotnikov.secret;

import java.util.Random;

/**
 * Секрет (Задание 2.2).
 * Можно передать только одному следующему хранителю.
 * Текст секрета меняется при передаче (добавляются случайные символы).
 */
public class Secret {

    private final String secretText;
    private final String keeperName;
    private final int orderNumber;
    private final Secret previousKeeper;
    private Secret nextKeeper; // package-private по смыслу, но оставляем private + методы

    /** Создание нового секрета */
    public Secret(String keeperName, String secretText) {
        if (keeperName == null || keeperName.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя хранителя не может быть пустым");
        }
        if (secretText == null) {
            throw new IllegalArgumentException("Текст секрета не может быть null");
        }
        this.keeperName = keeperName.trim();
        this.secretText = secretText;
        this.orderNumber = 1;
        this.previousKeeper = null;
    }

    /** Передача секрета новому хранителю */
    public Secret(Secret original, String newKeeper) {
        if (original == null) {
            throw new IllegalArgumentException("Исходный секрет не может быть null");
        }
        if (original.nextKeeper != null) {
            throw new IllegalStateException("Секрет уже был передан другому человеку");
        }
        if (newKeeper == null || newKeeper.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя нового хранителя не может быть пустым");
        }

        this.previousKeeper = original;
        this.keeperName = newKeeper.trim();
        this.orderNumber = original.orderNumber + 1;

        // сообщение о передаче (единственный способ «увидеть» текст)
        System.out.println(original.keeperName + " сказал что " + original.secretText);

        this.secretText = changeText(original.secretText);
        original.nextKeeper = this;
    }

    private String changeText(String text) {
        if (text == null || text.length() < 3) return text;

        Random rand = new Random();
        // N = 10% длины, X от 0 до N
        int n = Math.max(1, text.length() / 10);
        int changes = rand.nextInt(n + 1);

        StringBuilder sb = new StringBuilder(text);
        for (int i = 0; i < changes; i++) {
            int pos = rand.nextInt(sb.length() + 1);
            char c = (char) ('a' + rand.nextInt(26));
            sb.insert(pos, c);
        }
        return sb.toString();
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    /** Сколько человек узнали секрет после текущего */
    public int getPeopleAfter() {
        int count = 0;
        Secret current = this.nextKeeper;
        while (current != null) {
            count++;
            current = current.nextKeeper;
        }
        return count;
    }

    /**
     * Имя N-го человека.
     * n > 0 — следующие, n < 0 — предыдущие, n == 0 — текущий.
     */
    public String getNthPerson(int n) {
        if (n == 0) return this.keeperName;

        Secret current = this;
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                if (current.nextKeeper == null) return "Нет";
                current = current.nextKeeper;
            }
        } else {
            for (int i = 0; i < Math.abs(n); i++) {
                if (current.previousKeeper == null) return "Нет";
                current = current.previousKeeper;
            }
        }
        return current.keeperName;
    }

    /** Разница в количестве символов текста с N-м человеком */
    public int getTextLengthDiff(int n) {
        Secret other = findNth(n);
        if (other == null) return 0;
        return this.secretText.length() - other.secretText.length();
    }

    private Secret findNth(int n) {
        if (n == 0) return this;
        Secret current = this;
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                if (current.nextKeeper == null) return null;
                current = current.nextKeeper;
            }
        } else {
            for (int i = 0; i < Math.abs(n); i++) {
                if (current.previousKeeper == null) return null;
                current = current.previousKeeper;
            }
        }
        return current;
    }

    public String getKeeperName() {
        return keeperName;
    }

    @Override
    public String toString() {
        return keeperName + ": это секрет!";
    }
}
