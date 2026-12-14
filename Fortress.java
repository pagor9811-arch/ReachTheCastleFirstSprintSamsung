public class Fortress {
    final private int x, y;
    private final String sign = "F";

    public Fortress(int x, int y) {
        this.x = x;
        this.y = y;
        this.sign = "F";
    }

    int getX() {
        return x;
    }

    int getY() {
        return y;
    }

    String getSign() {
        return sign;
    }
}