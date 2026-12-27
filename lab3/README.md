# Лабораторная работа №3 — Вариант 8
**Сотников Владислав БАС-1-22**

## Структура пакетов (задание 7.1)

```
ru.sotnikov.math      → Fraction
ru.sotnikov.people    → Name
ru.sotnikov.secret    → Secret
ru.sotnikov.main      → Main, PolyMethods   (единственная точка входа)
```

## Решённые задачи

| Задание | Задачи | Что сделано |
|---------|--------|-------------|
| 1       | 4, 7   | Fraction (неизменяемая), Name (неизменяемое) |
| 2       | 2      | Secret |
| 3       | 1      | final Fraction (запрет наследуемых изменяемых дробей) |
| 4       | 2      | Fraction extends Number |
| 5       | 1      | PolyMethods.sum(Number...) |
| 6       | 1      | equals / hashCode у Fraction |
| 7       | 1,2,3  | Пакеты, Main, power() со static import |
| 8       | 3      | Fraction.clone() |

## Сборка и запуск

```bash
cd lab3
javac -encoding UTF-8 -d out -sourcepath src src/ru/sotnikov/main/Main.java
java -cp out ru.sotnikov.main.Main

# с аргументами командной строки (задание 7.3):
java -cp out ru.sotnikov.main.Main 2 10
```

## Требования лабораторной

- Один проект, разные классы
- В каждом классе: свойства (поля + геттеры), конструкторы, toString()
- Ввод с клавиатуры + проверка
- Дружественный интерфейс (меню)
- Пакеты трёхсоставные: `ru.sotnikov.*`
