
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        // Главное меню
        while (true) {

            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("1. Задание 1 - Точки");
            System.out.println("2. Задание 2 - Линии");
            System.out.println("3. Задание 3 - Студенты");
            System.out.println("4. Задание 4 - Создание точек и линий");
            System.out.println("5. Задание 5 - Длина линии");
            System.out.println("0. Выход");
            System.out.println("==================================");

            choice = readInt("Выберите задание: ");

            switch (choice) {

                case 1:
                    task1();
                    break;

                case 2:
                    task2();
                    break;

                case 3:
                    task3();
                    break;

                case 4:
                    task4();
                    break;

                case 5:
                    task5();
                    break;

                case 0:
                    System.out.println("Программа завершена.");
                    return;

                default:
                    System.out.println("Такого пункта меню нет!");
            }
        }
    }


    // Проверка правильности ввода целого числа
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }


    // Ввод непустой строки
    public static String readString(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Ошибка! Строка не должна быть пустой.");
        }
    }


    // Пауза перед возвращением в меню
    public static void pause() {

        System.out.println("\nНажмите Enter, чтобы вернуться в меню...");
        scanner.nextLine();
    }


    // ЗАДАНИЕ 1. ТОЧКИ

    public static void task1() {

        System.out.println("\n========== ЗАДАНИЕ 1 ==========");
        System.out.println("Создание трех точек.");

        Point[] points = new Point[3]; // массив точек (объектов)

        for (int i = 0; i < 3; i++) {

            System.out.println("\nТочка №" + (i + 1));

            int x = readInt("Введите координату X: ");
            int y = readInt("Введите координату Y: ");

            points[i] = new Point(x, y); // создаем точку (объект)
        }

        System.out.println("\nСозданные точки:");

        for (int i = 0; i < 3; i++) {
            System.out.println(points[i]);
        }

        pause();
    }


    // ЗАДАНИЕ 2. ЛИНИИ

    public static void task2() {

        System.out.println("\n========== ЗАДАНИЕ 2 ==========");
        System.out.println("Создание и изменение линий.");

        // Создаем первую линию
        System.out.println("\nПервая линия:");

        int x1 = readInt("Начальная координата X: ");
        int y1 = readInt("Начальная координата Y: ");
        int x2 = readInt("Конечная координата X: ");
        int y2 = readInt("Конечная координата Y: ");

        Line line1 = new Line(x1, y1, x2, y2);

        // Создаем вторую горизонтальную линию
        System.out.println("\nВторая горизонтальная линия:");

        int height = readInt("Введите высоту линии Y: ");
        int startX = readInt("Введите начальную координату X: ");
        int endX = readInt("Введите конечную координату X: ");

        Line line2 = new Line(
                new Point(startX, height),
                new Point(endX, height)
        );

        // Создаем третью линию
        Line line3 = new Line(
                line1.getStart(),
                line2.getEnd()
        );

        System.out.println("\nСозданные линии:");
        System.out.println("Первая: " + line1);
        System.out.println("Вторая: " + line2);
        System.out.println("Третья: " + line3);

        // Изменяем координаты первой линии
        System.out.println("\nИзменение первой линии:");

        int newX = readInt("Новая координата X начала: ");
        int newY = readInt("Новая координата Y начала: ");

        line1.getStart().setX(newX);
        line1.getStart().setY(newY);

        // Изменяем конец второй линии
        System.out.println("\nИзменение второй линии:");

        newX = readInt("Новая координата X конца: ");
        newY = readInt("Новая координата Y конца: ");

        line2.getEnd().setX(newX);
        line2.getEnd().setY(newY);

        System.out.println("\nПосле изменения:");
        System.out.println("Первая: " + line1);
        System.out.println("Вторая: " + line2);
        System.out.println("Третья: " + line3);

        // Заменяем начальную точку первой линии
        System.out.println("\nЗамена начальной точки первой линии:");

        newX = readInt("Введите новую координату X: ");
        newY = readInt("Введите новую координату Y: ");

        line1.setStart(new Point(newX, newY)); // Создаём новую точку и заменяем ею старую

        System.out.println("\nРезультат:");
        System.out.println("Первая: " + line1);
        System.out.println("Третья: " + line3);

        pause();
    }


    // ЗАДАНИЕ 3. СТУДЕНТЫ

    public static void task3() {

        System.out.println("\n========== ЗАДАНИЕ 3 ==========");
        System.out.println("Работа с массивами оценок студентов.");

        String name = readString("Введите имя первого студента: ");

        int count = readInt("Сколько оценок будет у студента? ");

        while (count <= 0) {
            System.out.println("Количество оценок должно быть больше нуля.");
            count = readInt("Введите количество оценок: ");
        }

        int[] grades = new int[count];

        for (int i = 0; i < count; i++) {

            grades[i] = readInt(
                    "Введите оценку №" + (i + 1) + ": "
            );
        }

        Student vasya = new Student(name, grades);

        // Создаем второго студента
        String secondName = readString("\nВведите имя второго студента: ");

        Student petya = new Student(
                secondName,
                vasya.getGrades()
        );

        System.out.println("Первый студент: " + vasya);
        System.out.println("Второй студент: " + petya);

        // Создаем третьего студента с отдельным массивом
        String thirdName = readString("\nВведите имя третьего студента: ");

        int[] newGrades = new int[vasya.getGrades().length];

        for (int i = 0; i < newGrades.length; i++) {
            newGrades[i] = vasya.getGrades()[i];
        }

        Student andrey = new Student(thirdName, newGrades);

        System.out.println("Первый студент: " + vasya);
        System.out.println("Второй студент: " + petya);
        System.out.println("Третий студент: " + andrey);

        // Изменяем оценку первого студента
        System.out.println("\nИзменение оценки первого студента.");

        int index = readInt(
                "Какую оценку изменить? (номер от 1 до "
                        + grades.length + "): "
        );

        while (index < 1 || index > grades.length) {

            System.out.println("Такого номера оценки нет.");

            index = readInt("Введите номер оценки еще раз: ");
        }

        int newGrade = readInt("Введите новую оценку: ");

        vasya.getGrades()[index - 1] = newGrade;

        System.out.println("\nРезультат:");
        System.out.println(vasya);
        System.out.println(petya);
        System.out.println(andrey);

        pause();
    }


    // ЗАДАНИЕ 4. СОЗДАНИЕ ТОЧЕК И ЛИНИЙ

    public static void task4() {

        System.out.println("\n========== ЗАДАНИЕ 4 ==========");
        System.out.println("Создание точек и линий разными способами.");

        // Создание трех точек
        System.out.println("\nСоздание точек:");

        Point p1 = createPoint(1);
        Point p2 = createPoint(2);
        Point p3 = createPoint(3);

        System.out.println("\nСозданные точки:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // Первая линия создается через четыре числа
        System.out.println("\nПервая линия (через координаты):");

        int x1 = readInt("X начала: ");
        int y1 = readInt("Y начала: ");
        int x2 = readInt("X конца: ");
        int y2 = readInt("Y конца: ");

        Line line1 = new Line(x1, y1, x2, y2);

        // Вторая линия создается через две точки
        System.out.println("\nВторая линия (через две точки):");

        Point start = createPoint(1);
        Point end = createPoint(2);

        Line line2 = new Line(start, end);

        // Третья линия использует точки первых двух линий
        Line line3 = new Line(
                line1.getStart(),
                line2.getEnd()
        );

        System.out.println("\nРезультат:");
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);

        pause();
    }


    // Метод для создания точки
    public static Point createPoint(int number) {

        System.out.println("\nТочка №" + number);

        int x = readInt("Введите X: ");
        int y = readInt("Введите Y: ");

        return new Point(x, y);
    }


    // ЗАДАНИЕ 5. ДЛИНА ЛИНИИ

    public static void task5() {

        System.out.println("\n========== ЗАДАНИЕ 5 ==========");
        System.out.println("Вычисление длины линии.");

        System.out.println("\nВведите координаты начала линии:");

        int x1 = readInt("X1: ");
        int y1 = readInt("Y1: ");

        System.out.println("\nВведите координаты конца линии:");

        int x2 = readInt("X2: ");
        int y2 = readInt("Y2: ");

        Line line = new Line(x1, y1, x2, y2);

        System.out.println("\nСозданная линия:");
        System.out.println(line);

        System.out.println("Длина линии: " + line.getLength());

        pause();
    }

}


// КЛАСС ТОЧКИ

class Point {

    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }

}


// КЛАСС ЛИНИИ

class Line {

    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public Line(int x1, int y1, int x2, int y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    public Point getStart() {
        return start;
    }

    public Point getEnd() {
        return end;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    // Вычисление длины линии
    public int getLength() {

        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();

        double length = Math.sqrt(dx * dx + dy * dy);

        return (int) Math.round(length);
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }

}


// КЛАСС СТУДЕНТЫ

class Student {

    private String name;
    private int[] grades;

    public Student(String name, int[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public int[] getGrades() {
        return grades;
    }

    @Override
    public String toString() {

        String result = name + ": [";

        for (int i = 0; i < grades.length; i++) {

            result += grades[i];

            if (i < grades.length - 1) {
                result += ", ";
            }
        }

        result += "]";

        return result;
    }

}
