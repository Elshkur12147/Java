//Сущность Точка на двумерной плоскости.

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public String toString() {
        // Убираем .0 у целых значений для красивого вывода
        String xs = (x == (long) x) ? String.valueOf((long) x) : String.valueOf(x);
        String ys = (y == (long) y) ? String.valueOf((long) y) : String.valueOf(y);
        return "{" + xs + ";" + ys + "}";
    }
}
