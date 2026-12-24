//Точка на двумерной плоскости.
public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    @Override
    public String toString() {
        String xs = (x == (long) x) ? String.valueOf((long) x) : String.valueOf(x);
        String ys = (y == (long) y) ? String.valueOf((long) y) : String.valueOf(y);
        return "{" + xs + ";" + ys + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return Double.compare(point.x, x) == 0 && Double.compare(point.y, y) == 0;
    }

    @Override
    public Point clone() {
        return new Point(x, y);
    }
}
