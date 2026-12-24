//1.12
public class Square {
    private Point topLeft;
    private double side;

    public Square(Point topLeft, double side) {
        if (side <= 0) {
            throw new RuntimeException("Сторона квадрата должна быть положительной");
        }
        this.topLeft = topLeft.clone();
        this.side = side;
    }

    public Square(double x, double y, double side) {
        this(new Point(x, y), side);
    }

    public Point getTopLeft() {
        return topLeft;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        if (side <= 0) {
            throw new RuntimeException("Сторона квадрата должна быть положительной");
        }
        this.side = side;
    }


    public Polyline getPolyline() {
        Point p1 = topLeft.clone();
        Point p2 = new Point(topLeft.getX() + side, topLeft.getY());
        Point p3 = new Point(topLeft.getX() + side, topLeft.getY() - side);
        Point p4 = new Point(topLeft.getX(), topLeft.getY() - side);
        return new Polyline(p1, p2, p3, p4);
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }
}
