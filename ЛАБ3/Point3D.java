// 3.5
public class Point3D extends Point {
    private double z;

    public Point3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public double getZ() { return z; }
    public void setZ(double z) { this.z = z; }

    @Override
    public String toString() {
        String xs = (getX() == (long) getX()) ? String.valueOf((long) getX()) : String.valueOf(getX());
        String ys = (getY() == (long) getY()) ? String.valueOf((long) getY()) : String.valueOf(getY());
        String zs = (z == (long) z) ? String.valueOf((long) z) : String.valueOf(z);
        return "{" + xs + ";" + ys + ";" + zs + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof Point3D)) return false;
        Point3D p = (Point3D) o;
        return Double.compare(p.z, z) == 0;
    }

    @Override
    public Point3D clone() {
        return new Point3D(getX(), getY(), z);
    }
}
