import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

//7.3
public class PowerHelper {
    public static double power(String xStr, String yStr) {
        int x = parseInt(xStr);
        int y = parseInt(yStr);
        return pow(x, y);
    }
}
