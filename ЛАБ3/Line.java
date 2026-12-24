//1.6 6.3 8.5
public class Line {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        // копируем точки, чтобы линии не делили объекты
        this.start = start.clone();
        this.end = end.clone();
    }

    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    public Point getStart() {
        return start;
    }

    public void setStart(Point start) {
        this.start = start.clone();
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end.clone();
    }

    //Изменить координаты начала
    public void setStartCoords(double x, double y) {
        start.setX(x);
        start.setY(y);
    }

    //Изменить координаты конца
    public void setEndCoords(double x, double y) {
        end.setX(x);
        end.setY(y);
    }

    public int length() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return (int) Math.round(Math.sqrt(dx * dx + dy * dy));
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }

    //Сравнение по состоянию (Задание 6.3)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Line line = (Line) o;
        return start.equals(line.start) && end.equals(line.end);
    }

    //Клонирование (Задание 8.5)
    @Override
    public Line clone() {
        return new Line(start, end);
    }
}
