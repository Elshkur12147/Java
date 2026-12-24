import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Простая ломаная
public class Polyline {
    private List<Point> points;

    public Polyline(Point... pts) {
        points = new ArrayList<>();
        for (Point p : pts) {
            points.add(p.clone());
        }
    }

    public List<Point> getPoints() {
        return points;
    }

    public Point getLast() {
        return points.get(points.size() - 1);
    }

    public void setLast(Point p) {
        points.set(points.size() - 1, p.clone());
    }

    //Общая длина ломаной
    public double length() {
        double len = 0;
        for (int i = 0; i < points.size() - 1; i++) {
            Point a = points.get(i);
            Point b = points.get(i + 1);
            double dx = b.getX() - a.getX();
            double dy = b.getY() - a.getY();
            len += Math.sqrt(dx * dx + dy * dy);
        }
        return len;
    }

    @Override
    public String toString() {
        return "Ломаная " + points;
    }
}
