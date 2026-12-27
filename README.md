# Сотников Владислав БАС-1-22 Лабораторная №3
# Вариант 8

# Задание 1
## Задача 4
### Текст задачи
Измените сущность Дробь из задачи 1.5.5. Реализуйте следующие требования: 
• Дробь не может быть изменена после создания 
• Необходимо корректно обрабатывать отрицательные значения. Учтите, что знаменатель 
не может быть отрицательным.  
Продемонстрируйте работоспособность решения на примерах.
### Алгоритм решения
Добавилась неизменяемость и геттеры. Класс final, поля final. Отрицательный знаменатель переносится в числитель, дробь сокращается через НОД.
```java
package ru.sotnikov.math;

public final class Fraction extends Number implements Cloneable {
    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть 0");
        }
        // если знаменатель отрицательный, переносим минус в числитель
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        int gcd = gcd(Math.abs(numerator), Math.abs(denominator));
        this.numerator = numerator / gcd;
        this.denominator = denominator / gcd;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    // НОД
    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a == 0 ? 1 : a;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    //операции с другой дробью (возвращают новые объекты)
    public Fraction add(Fraction other) {
        int num = this.numerator * other.denominator + other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }

    public Fraction subtract(Fraction other) {
        int num = this.numerator * other.denominator - other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }

    public Fraction multiply(Fraction other) {
        int num = this.numerator * other.numerator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }

    public Fraction divide(Fraction other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        int num = this.numerator * other.denominator;
        int den = this.denominator * other.numerator;
        return new Fraction(num, den);
    }

    //Операции с целыми числами
    public Fraction add(int n) {
        return add(new Fraction(n, 1));
    }

    public Fraction subtract(int n) {
        return subtract(new Fraction(n, 1));
    }

    public Fraction multiply(int n) {
        return multiply(new Fraction(n, 1));
    }

    public Fraction divide(int n) {
        if (n == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return divide(new Fraction(n, 1));
    }
}
```

# Задание 1
## Задача 7
### Текст задачи
Измените сущность Имя из задачи 1.4.5. Гарантируйте, что: 
• Как минимум один параметр будет иметь не null значение и не пустую строку. 
• Имя неизменяемо. 
Продемонстрируйте работоспособность решения на примерах.
### Алгоритм решения
Добавилось final, normalize, проверка, упрощённые конструкторы, метод для обработки строк, геттеры.
```java
package ru.sotnikov.people;

public final class Name {
    private final String lastName;
    private final String firstName;
    private final String middleName;

    //главный конструктор
    public Name(String lastName, String firstName, String middleName) {
        //очищаем пробелы и заменяем пустые строки на null
        lastName = normalize(lastName);
        firstName = normalize(firstName);
        middleName = normalize(middleName);

        //хотя бы одно поле должно быть непустым
        if (lastName == null && firstName == null && middleName == null) {
            throw new IllegalArgumentException("Ошибка: хотя бы одно поле должно быть задано");
        }

        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
    }

    //доп конструкторы
    public Name(String firstName) {
        this(null, firstName, null);
    }

    public Name(String lastName, String firstName) {
        this(lastName, firstName, null);
    }

    //метод для обработки строк
    private static String normalize(String value) {
        if (value == null) return null;
        value = value.trim();
        return value.isEmpty() ? null : value;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (lastName != null) sb.append(lastName).append(" ");
        if (firstName != null) sb.append(firstName).append(" ");
        if (middleName != null) sb.append(middleName);
        return sb.toString().trim();
    }
}
```

# Задание 2
## Задача 2
### Текст задачи
Секреты никому нельзя рассказывать. Никому кроме одного самого близкого друга! Необходимо 
описать сущность Секрет, которая будет позволять хранить и передавать некоторый текст только 
одному другому хранителю. 
Состояние сущности описывают следующие сведения:  
• Текст секрета, в виде строки. 
• Имя хранителя секрета, в виде строки 
Инициализация сущности может быть выполнена следующим образом: 
• С указанием имени хранителя секрета и текста секрета, это будет означать создание 
нового секрета. 
• С указанием другого Секрета и именем хранителя секрета. В этом случае мы считаем, что 
секрет был рассказан другому человеку. При передаче секрета должно произойти 
следующее: во-первых, на консоль выводится текст вида “Имя сказал что Секрет”, где Имя 
и Секрет представляют собой имя того кто рассказывает секрет и текст секрета 
соответственно. Во-вторых, текст секрета у нового хранителя должен представлять собой 
копию текста предыдущего хранителя, но с добавлением Х случайных символов в Х 
случайных мест, где Х — это число в диапазоне от 0 до N, а Nв свою очередь это 10% от 
размера исходного текста. 
Поведение сущности описывают следующие действия: 
• Может быть приведен к строке, строковое преставление вида“Имя: это секрет!”, где Имя – 
это конкретное имя хранителя секрета, а остальное простой текст. 
• Можно узнать каким по очереди был данных хранитель секрета. 
• Можно узнать сколько еще человек узнали секрет после текущего хранителя 
• Можно получить имя N-го человек узнавшего секрет, причем N будет положительным для 
случая, когда мы хотим узнать имя следующего узнавшего секрет, и отрицательным если 
предыдущего. 
• Можно узнать разницу в количестве символов текста секрета с N-ым человеком 
Необходимо учесть следующие требования к инкапсуляции: 
• Единственным способом получить текст секрета может быт его вывод на экран при 
инициализации объекта. 
• Секрет может быть передан только одному другому человеку и не должно быть способа 
рассказать один и тот же секрет нескольким людям. 
Продемонстрируйте работоспособность решения на примерах.
### Алгоритм решения
Цепочка хранителей через previous/next. При передаче — вывод текста и добавление случайных символов (0..10% длины). Повторная передача одного секрета запрещена.
```java
package ru.sotnikov.secret;

import java.util.Random;

public class Secret {
    private final String secretText;
    private final String keeperName;
    private final int orderNumber;
    private final Secret previousKeeper;
    private Secret nextKeeper;

    //создание для нового секрета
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

    //передача секрета новому хранителю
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

        //сообщение о передаче
        System.out.println(original.keeperName + " сказал что " + original.secretText);

        //изменение текста
        this.secretText = changeText(original.secretText);

        //у предыдущего хранителя указываем, кому он передал секрет
        original.nextKeeper = this;
    }

    private String changeText(String text) {
        if (text == null || text.length() < 3) return text;

        Random rand = new Random();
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

    public int getPeopleAfter() {
        int count = 0;
        Secret current = this.nextKeeper;
        while (current != null) {
            count++;
            current = current.nextKeeper;
        }
        return count;
    }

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
```

# Задание 3
## Задача 1
### Текст задачи
Измените сущность Дробь, полученную в задаче 2.1.4. Гарантируйте, что невозможно создать 
такой подвид дроби, который позволял бы создавать Дроби с изменяемым состоянием.
### Алгоритм решения
Класс объявлен final — наследование невозможно. Поля final — состояние неизменяемо. Все методы, возвращающие дробь, создают новый объект.
```java
package ru.sotnikov.math;

public final class Fraction extends Number implements Cloneable {
    private final int numerator;
    private final int denominator;
    // ... конструктор, геттеры, операции — как в задании 1.4
    // класс final → нельзя унаследоваться и сделать поля изменяемыми
}
```

# Задание 4
## Задача 2
### Текст задачи
Измените сущность Дробь, полученную в задаче 2.3.1. Дробь должна быть подтипом класса 
Number. Данный класс входит в стандартную редакцию языка Java.
### Алгоритм решения
Класс наследуется от Number и реализует abstract-методы intValue, longValue, floatValue, doubleValue.
```java
package ru.sotnikov.math;

public final class Fraction extends Number implements Cloneable {
    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть 0");
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        int gcd = gcd(Math.abs(numerator), Math.abs(denominator));
        this.numerator = numerator / gcd;
        this.denominator = denominator / gcd;
    }

    //реализация абстрактных методов класса Number
    @Override
    public int intValue() {
        return numerator / denominator;
    }

    @Override
    public long longValue() {
        return (long) numerator / denominator;
    }

    @Override
    public float floatValue() {
        return (float) numerator / denominator;
    }

    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a == 0 ? 1 : a;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    // операции add/subtract/multiply/divide — как выше
}
```

# Задание 5
## Задача 1
### Текст задачи
Разработайте метод, который принимает набор числовых значений и возвращает их сумму в 
вещественной форме. С использованием данного метода выполните следующие сложения: 
• 2 + 3/5 + 2.3 
• 3.6 + 49/12 + 3 + 3/2 
• 1/3 + 1 
### Алгоритм решения
Метод принимает varargs Number — подходит и Integer, и Double, и Fraction (т.к. extends Number).
```java
package ru.sotnikov.main;

import ru.sotnikov.math.Fraction;

public final class PolyMethods {

    private PolyMethods() {
    }

    public static double sum(Number... values) {
        double result = 0.0;
        if (values == null) return result;
        for (Number n : values) {
            if (n != null) {
                result += n.doubleValue();
            }
        }
        return result;
    }

    public static void printSum(String title, Number... values) {
        System.out.print(title + " = ");
        for (int i = 0; i < values.length; i++) {
            if (i > 0) System.out.print(" + ");
            System.out.print(values[i]);
        }
        System.out.println(" = " + sum(values));
    }
}
```
Демонстрация в Main (ввод дробей с клавиатуры):
```java
// Пример 1: 2 + 3/5 + 2.3
Fraction f1 = readFraction(); // пользователь вводит 3 и 5
PolyMethods.printSum("2 + " + f1 + " + 2.3", 2, f1, 2.3);

// Пример 2: 3.6 + 49/12 + 3 + 3/2
Fraction f2 = readFraction();
Fraction f3 = readFraction();
PolyMethods.printSum("3.6 + " + f2 + " + 3 + " + f3, 3.6, f2, 3, f3);

// Пример 3: 1/3 + 1
Fraction f4 = readFraction();
PolyMethods.printSum(f4 + " + 1", f4, 1);
```

# Задание 6
## Задача 1
### Текст задачи
Измените сущность Дробь из задачи 2.4.2. Переопределите метод сравнения объектов по 
состоянию таким образом, чтобы две дроби считались одинаковыми тогда, когда у них 
одинаковые значения числителя и знаменателя.
### Алгоритм решения
Переопределены equals и hashCode. Сравнение идёт по числителю и знаменателю (после сокращения).
```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Fraction fraction = (Fraction) obj;
    return numerator == fraction.numerator && denominator == fraction.denominator;
}

@Override
public int hashCode() {
    return 31 * numerator + denominator;
}
```

# Задание 7
## Задача 1
### Текст задачи
Данная задача предполагает реорганизацию ранее написанных классов. Расположите все ранее 
написанные классы по пакетам таким образом, чтобы логически близкие классы оказались 
сгруппированы друг с другом. Имена пакетов должны иметь как минимум трехсоставную форму, 
вида: ru.surname.type. Вместо surname следует подставить свою фамилию, а вместо type 
подставить название логического блока.
### Алгоритм решения
Классы разложены по пакетам:
```
ru.sotnikov.math     → Fraction
ru.sotnikov.people   → Name
ru.sotnikov.secret   → Secret
ru.sotnikov.main     → Main, PolyMethods
```
В каждом файле указан соответствующий `package ru.sotnikov....;`. Импорты между пакетами через `import`.

## Задача 2
### Текст задачи
Создайте пакет ru.surname.main (вместо surname необходимо подставить собственную 
фамилию) в котором расположить класс с точкой входа в исполнение программы (public static void 
main). Также следует проверить, что ни в одном другом пакете нет классов имеющих точку входа 
в исполнение программы. В этом же пакете необходимо расположить класс (или интерфейс) с 
методами из задач блока 2.5 и продемонстрировать их работоспособность.
### Алгоритм решения
Единственный main — в `ru.sotnikov.main.Main`. Методы полиморфизма (sum) — в `ru.sotnikov.main.PolyMethods`. Другие пакеты точки входа не содержат. Main показывает дружественное меню и вызывает демонстрации всех классов.

## Задача 3
### Текст задачи
Создайте метод принимающий две строки, в которых будут записаны числа X и Y. Возвращает 
метод результат возведения X в степень Y. Для преобразования строки в число следует 
использовать метод Integer.parseInt, а для возведения в степень метод Math.pow. Вызовите 
разработанный метод передав туда параметры командной строки полученные точкой входа в 
программу. Реализуйте метод так, что бы для возведения в степень и преобразования строки 
использовались короткие имена статических методов.
### Алгоритм решения
Использованы static import, чтобы внутри метода были короткие имена parseInt и pow. Метод вызывается из main с args[0] и args[1].
```java
package ru.sotnikov.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public final class PolyMethods {

    public static double power(String xStr, String yStr) {
        int x = parseInt(xStr.trim());
        int y = parseInt(yStr.trim());
        return pow(x, y);
    }
}
```
В Main:
```java
public static void main(String[] args) {
    if (args != null && args.length >= 2) {
        try {
            double res = PolyMethods.power(args[0], args[1]);
            System.out.println("Аргументы командной строки: " + args[0] + " ^ " + args[1] + " = " + res);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: аргументы командной строки должны быть целыми числами.");
        }
    }
    // ... меню
}
```
Запуск: `java -cp out ru.sotnikov.main.Main 2 10` → `2 ^ 10 = 1024.0`

# Задание 8
## Задача 3
### Текст задачи
Измените сущность Дробь из 2.6.1. Переопределите метод клонирования, унаследованный от 
класса Object, таким образом, чтобы при его вызове возвращался новый объект Дроби, значения 
полей которого будут копиями оригинальной Дроби.
### Алгоритм решения
Класс реализует Cloneable. Метод clone() вызывает super.clone() и приводит тип. Поля final и примитивы — поверхностного копирования достаточно.
```java
package ru.sotnikov.math;

public final class Fraction extends Number implements Cloneable {
    // ... поля и конструктор

    @Override
    public Fraction clone() {
        try {
            return (Fraction) super.clone();
        } catch (CloneNotSupportedException e) {
            // не должно произойти, т.к. реализуем Cloneable
            throw new AssertionError(e);
        }
    }
}
```
Демонстрация:
```java
Fraction original = new Fraction(3, 5);
Fraction copy = original.clone();
System.out.println(original == copy);        // false
System.out.println(original.equals(copy));   // true
```
```
