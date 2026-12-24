//5.1
public class Fraction extends Number {
    private final int num;   // числитель
    private final int den;   // знаменатель 

    public Fraction(int num, int den) {
        if (den == 0) {
            throw new RuntimeException("Знаменатель не может быть 0");
        }
        if (den < 0) {
            num = -num;
            den = -den;
        }
        this.num = num;
        this.den = den;
    }

    public int getNum() { return num; }
    public int getDen() { return den; }

    public double toDouble() {
        return (double) num / den;
    }

    @Override
    public int intValue() { return num / den; }
    @Override
    public long longValue() { return num / den; }
    @Override
    public float floatValue() { return (float) num / den; }
    @Override
    public double doubleValue() { return (double) num / den; }

    @Override
    public String toString() {
        return num + "/" + den;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Fraction)) return false;
        Fraction f = (Fraction) o;
        return num == f.num && den == f.den;
    }
}
