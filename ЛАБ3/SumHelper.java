//5.1
public class SumHelper {
    public static double sum(Number... values) {
        double s = 0;
        for (Number n : values) {
            s += n.doubleValue();
        }
        return s;
    }
}
