
public class Lab3 {

    public static void main(String[] args) {
        System.out.println("=== Лабораторная №3 (Вариант 1) ===\n");

        // Задание 1.6: Отдельные линии
        System.out.println("Задание 1.6: Отдельные линии");
        demoSeparateLines();

        //  Задание 1.12: Квадрат
        System.out.println("\nЗадание 1.12: Квадрат");
        demoSquare();

        //Задание 2.1: Неизменяемый список
        System.out.println("\nЗадание 2.1: НеизменяемыйСписокЗначений");
        demoImmutableList();

        //Задание 3.5: Трёхмерная точка
        System.out.println("\nЗадание 3.5: Трёхмерная точка");
        Point3D p3 = new Point3D(1, 2, 3);
        System.out.println(p3);

        //Задание 4.5: Точки с разными характеристиками
        System.out.println("\nЗадание 4.5: Точки (разные характеристики)");
        demoFlexiblePoints();

        //Задание 5.1: Сложение
        System.out.println("\nЗадание 5.1: Сложение");
        demoSum();

        //Задание 6.3: equals для линии
        System.out.println("\nЗадание 6.3: Сравнение линий");
        demoLineEquals();

        //Задание 7.3: Возведение в степень
        System.out.println("\nЗадание 7.3: Возведение в степень");
        if (args.length >= 2) {
            System.out.println(args[0] + "^" + args[1] + " = " + PowerHelper.power(args[0], args[1]));
        } else {
            System.out.println("2^10 = " + PowerHelper.power("2", "10"));
            System.out.println("3^4 = " + PowerHelper.power("3", "4"));
        }

        //Задание 8.5: clone линии
        System.out.println("\nЗадание 8.5: Клонирование линии");
        demoLineClone();
    }

    static void demoSeparateLines() {
        Point a = new Point(1, 1);
        Point b = new Point(5, 5);
        Line l1 = new Line(a, b);
        Line l2 = new Line(a, b); // получит копии точек

        System.out.println("l1: " + l1);
        System.out.println("l2: " + l2);

        // меняем координаты l1 — l2 не должен измениться
        l1.setStartCoords(10, 10);
        System.out.println("После изменения l1:");
        System.out.println("l1: " + l1);
        System.out.println("l2: " + l2);
        System.out.println("Точки независимы: " + (!l1.getStart().equals(l2.getStart()) || l1.getStart().getX() != 1));
    }

    static void demoSquare() {
        Square sq = new Square(5, 3, 23);
        System.out.println(sq);

        Polyline poly = sq.getPolyline();
        System.out.println("Ломаная углов: " + poly);
        System.out.println("Длина ломаной: " + poly.length());

        // сдвигаем последнюю точку
        poly.setLast(new Point(15, 25));
        System.out.println("После сдвига последней точки: " + poly);
        System.out.println("Новая длина: " + poly.length());

        // проверка стороны
        try {
            sq.setSide(-5);
        } catch (RuntimeException e) {
            System.out.println("Ошибка (ожидаемо): " + e.getMessage());
        }
    }

    static void demoImmutableList() {
        ImmutableIntList list1 = new ImmutableIntList(1, 2, 3, 4);
        System.out.println("Список: " + list1 + ", размер: " + list1.size());
        System.out.println("Элемент [1]: " + list1.get(1));

        list1.set(1, 99);
        System.out.println("После set(1, 99): " + list1);

        ImmutableIntList list2 = new ImmutableIntList(list1);
        System.out.println("Копия: " + list2);
        System.out.println("Пустой? " + list1.isEmpty());

        int[] arr = list1.toArray();
        System.out.print("Массив: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        try {
            list1.get(100);
        } catch (RuntimeException e) {
            System.out.println("Ошибка (ожидаемо): " + e.getMessage());
        }
    }

    static void demoFlexiblePoints() {
        // Простая демонстрация комбинаций через разные классы / поля
        Point plain = new Point(3, 0);
        System.out.println("Точка: " + plain);

        Point3D withZ = new Point3D(4, 2, 5);
        System.out.println("Точка 3D: " + withZ);

        // Цвет и время можно хранить отдельно или в обёртке
        ColoredPoint cp = new ColoredPoint(7, 7, "жёлтый");
        System.out.println(cp);

        TimedPoint tp = new TimedPoint(4, 2, "11:00");
        System.out.println(tp);
    }

    static void demoSum() {
        // 2 + 3/5 + 2.3
        double s1 = SumHelper.sum(2, new Fraction(3, 5), 2.3);
        System.out.println("2 + 3/5 + 2.3 = " + s1);

        // 3.6 + 49/12 + 3 + 3/2
        double s2 = SumHelper.sum(3.6, new Fraction(49, 12), 3, new Fraction(3, 2));
        System.out.println("3.6 + 49/12 + 3 + 3/2 = " + s2);

        // 1/3 + 1
        double s3 = SumHelper.sum(new Fraction(1, 3), 1);
        System.out.println("1/3 + 1 = " + s3);
    }

    static void demoLineEquals() {
        Line a = new Line(1, 2, 3, 4);
        Line b = new Line(1, 2, 3, 4);
        Line c = new Line(0, 0, 3, 4);
        System.out.println("a equals b: " + a.equals(b));
        System.out.println("a equals c: " + a.equals(c));
    }

    static void demoLineClone() {
        Line original = new Line(1, 1, 5, 5);
        Line copy = original.clone();
        System.out.println("Оригинал: " + original);
        System.out.println("Клон:     " + copy);
        original.setStartCoords(0, 0);
        System.out.println("После изменения оригинала:");
        System.out.println("Оригинал: " + original);
        System.out.println("Клон:     " + copy);
    }
}

//Точка с цветом
class ColoredPoint extends Point {
    private String color;
    public ColoredPoint(double x, double y, String color) {
        super(x, y);
        this.color = color;
    }
    @Override
    public String toString() {
        return super.toString() + " цвет=" + color;
    }
}

//Точка со временем
class TimedPoint extends Point {
    private String time;
    public TimedPoint(double x, double y, String time) {
        super(x, y);
        this.time = time;
    }
    @Override
    public String toString() {
        return super.toString() + " время=" + time;
    }
}
