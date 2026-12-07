import java.util.Scanner;
import java.util.Arrays;


public class Lab2 {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Лабораторная работа №2. Вариант 1");
        System.out.println("Шкуренко Е.К., БАС-22\n");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт меню: ");
            System.out.println();

            switch (choice) {
                case 1 -> demoPoint();
                case 2 -> demoLine();
                case 3 -> demoStudent();
                case 4 -> demoPointCreation();
                case 5 -> demoLineCreation();
                case 6 -> demoLineLength();
                case 0 -> {
                    running = false;
                    System.out.println("Выход из программы.");
                }
                default -> System.out.println("Неверный пункт. Попробуйте снова.");
            }
            if (running) {
                System.out.println("\nНажмите Enter...");
                sc.nextLine();
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("МЕНЮ");
        System.out.println("1. Задание 1.1 — Точка координат");
        System.out.println("2. Задание 2.1 — Прямая (Линия) и ссылки");
        System.out.println("3. Задание 3.1 — Студент (копирование массива)");
        System.out.println("4. Задание 4.1 — Создаём Точку (только через конструктор)");
        System.out.println("5. Задание 4.2 — Создаём Линию (два конструктора)");
        System.out.println("6. Задание 5.3 — Длина Линии");
        System.out.println("0. Выход");
        System.out.println("_______________________________");
    }


    private static void demoPoint() {
        System.out.println("Задание 1.1. Точка координат");
        System.out.println("Введите координаты трёх точек:");

        System.out.println("\nТочка 1:");
        double x1 = readDouble("  X = ");
        double y1 = readDouble("  Y = ");
        Point p1 = new Point(x1, y1);

        System.out.println("Точка 2:");
        double x2 = readDouble("  X = ");
        double y2 = readDouble("  Y = ");
        Point p2 = new Point(x2, y2);

        System.out.println("Точка 3:");
        double x3 = readDouble("  X = ");
        double y3 = readDouble("  Y = ");
        Point p3 = new Point(x3, y3);

        System.out.println("\nРезультат:");
        System.out.println("Точка 1: " + p1);
        System.out.println("Точка 2: " + p2);
        System.out.println("Точка 3: " + p3);
    }

    private static void demoLine() {
        System.out.println("Задание 2.1. Прямая (Линия) ");

        // 1. Линия 1
        System.out.println("\n1. Создание Линии 1");
        System.out.println("   Начало линии 1:");
        double x1s = readDouble("     X = ");
        double y1s = readDouble("     Y = ");
        System.out.println("   Конец линии 1:");
        double x1e = readDouble("     X = ");
        double y1e = readDouble("     Y = ");

        Point start1 = new Point(x1s, y1s);
        Point end1 = new Point(x1e, y1e);
        Line line1 = new Line(start1, end1);
        System.out.println("   " + line1);

        // 2. Линия 2 
        System.out.println("\n2. Создание Линии 2");
        System.out.println("   Начало линии 2:");
        double x2s = readDouble("     X = ");
        double y2s = readDouble("     Y = ");
        System.out.println("   Конец линии 2:");
        double x2e = readDouble("     X = ");
        double y2e = readDouble("     Y = ");

        Point start2 = new Point(x2s, y2s);
        Point end2 = new Point(x2e, y2e);
        Line line2 = new Line(start2, end2);
        System.out.println("   " + line2);

        // 3. Линия 3 — общие ссылки
        Line line3 = new Line(line1.getStart(), line2.getEnd());
        System.out.println("\n3. Линия 3 (общие точки: начало = начало line1, конец = конец line2):");
        System.out.println("   " + line3);

        
        System.out.println("\n4. Изменение координат точек");
        System.out.println("   Новые координаты начала line1:");
        double nx = readDouble("     X = ");
        double ny = readDouble("     Y = ");
        line1.getStart().setX(nx);
        line1.getStart().setY(ny);

        System.out.println("   Новые координаты конца line2:");
        double mx = readDouble("     X = ");
        double my = readDouble("     Y = ");
        line2.getEnd().setX(mx);
        line2.getEnd().setY(my);

        System.out.println("   line1: " + line1);
        System.out.println("   line2: " + line2);
        System.out.println("   line3: " + line3);

        
        System.out.println("\n5. Замена точки начала line1 на НОВЫЙ объект — line3 не изменится");
        System.out.println("   Координаты новой точки начала line1:");
        double px = readDouble("     X = ");
        double py = readDouble("     Y = ");
        line1.setStart(new Point(px, py));

        System.out.println("   line1: " + line1);
        System.out.println("   line3: " + line3);
    }


    private static void demoStudent() {
        System.out.println(" Задание 3.1. Студент ");

        
        String name1 = readString("Имя первого студента (Вася): ");
        if (name1.isEmpty()) name1 = "Вася";

        String name2 = readString("Имя второго студента (Петя): ");
        if (name2.isEmpty()) name2 = "Петя";

        String name3 = readString("Имя третьего студента (Андрей): ");
        if (name3.isEmpty()) name3 = "Андрей";

        // 1. Первый студент с заготовленным массивом
        int[] grades1 = {3, 4, 5};
        Student s1 = new Student(name1, grades1);
        System.out.println("\n1. " + s1);

        // 2. Второй — поверхностное копирование
        Student s2 = new Student(name2, s1.getGrades());
        System.out.println("2. " + s2 + "  (массив скопирован по ссылке)");

        // 3. Меняем первую оценку второго
        System.out.println("\n3. Меняем первую оценку у " + name2);
        int newGrade = readInt("   Новая первая оценка: ");
        s2.getGrades()[0] = newGrade;

        System.out.println("   " + s1);
        System.out.println("   " + s2);
        System.out.println("   Объяснение: оба студента ссылаются на ОДИН и тот же массив.");
        System.out.println("   Изменение элемента массива видно у обоих.");

        // 4. Третий — глубокое копирование
        int[] grades3 = Arrays.copyOf(s1.getGrades(), s1.getGrades().length);
        Student s3 = new Student(name3, grades3);
        System.out.println("\n4. " + name3 + " с глубокой копией массива:");
        System.out.println("   " + s3);

        System.out.println("   Меняем первую оценку у " + name1 + ":");
        int change = readInt("   Новая первая оценка: ");
        s1.getGrades()[0] = change;

        System.out.println("   " + s1);
        System.out.println("   " + s3);
    }

    private static void demoPointCreation() {
        System.out.println(" Задание 4.1. Создаём Точку ");
        System.out.println("Объект Точки можно создать только указанием обеих координат X и Y.\n");

        System.out.println("Точка A:");
        double ax = readDouble("  X = ");
        double ay = readDouble("  Y = ");
        Point a = new Point(ax, ay);

        System.out.println("Точка B:");
        double bx = readDouble("  X = ");
        double by = readDouble("  Y = ");
        Point b = new Point(bx, by);

        System.out.println("Точка C:");
        double cx = readDouble("  X = ");
        double cy = readDouble("  Y = ");
        Point c = new Point(cx, cy);

        System.out.println("\nРезультат:");
        System.out.println("Точка A: " + a);
        System.out.println("Точка B: " + b);
        System.out.println("Точка C: " + c);
    }


    private static void demoLineCreation() {
        System.out.println(" Задание 4.2. Создаём Линию ");
        System.out.println("Два способа создания: по точкам и по четырём числам.\n");

        // 1. По точкам
        System.out.println("1. Создание Линии 1 по двум точкам");
        System.out.println("   Начало:");
        double x1 = readDouble("     X = ");
        double y1 = readDouble("     Y = ");
        System.out.println("   Конец:");
        double x2 = readDouble("     X = ");
        double y2 = readDouble("     Y = ");

        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);
        Line line1 = new Line(p1, p2);
        System.out.println("   " + line1);

        // 2. По четырём числам
        System.out.println("\n2. Создание Линии 2 по четырём координатам");
        System.out.println("   Начало:");
        double x3 = readDouble("     X = ");
        double y3 = readDouble("     Y = ");
        System.out.println("   Конец:");
        double x4 = readDouble("     X = ");
        double y4 = readDouble("     Y = ");

        Line line2 = new Line(x3, y3, x4, y4);
        System.out.println("   " + line2);

        // 3. Линия 3 — общие ссылки
        Line line3 = new Line(line1.getStart(), line2.getEnd());
        System.out.println("\n3. Линия 3 (начало = начало line1, конец = конец line2):");
        System.out.println("   " + line3);
    }

    
    private static void demoLineLength() {
        System.out.println(" Задание 5.3. Длина Линии ");

        System.out.println("Введите координаты начала линии:");
        double x1 = readDouble("  X = ");
        double y1 = readDouble("  Y = ");

        System.out.println("Введите координаты конца линии:");
        double x2 = readDouble("  X = ");
        double y2 = readDouble("  Y = ");

        Line line = new Line(x1, y1, x2, y2);
        System.out.println("\nЛиния: " + line);
        System.out.println("Длина (округлённая до целого): " + line.length());
    }

    //вспомогательные методы ввода

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim().replace(',', '.'); 
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число (можно с точкой или запятой).");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
