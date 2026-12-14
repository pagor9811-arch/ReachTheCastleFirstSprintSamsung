public class Hero {
    private int x, y;
    private final String sign = "H";
    private final int maxHp = 3;
    private int hp;

    public Hero(int x, int y) {
        this.x = x;
        this.y = y;
        this.hp = maxHp;
    }

    void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void damage() {
        hp--;
        System.out.println("Жизни: " + hp);
    }

    void heal() {
        if (hp < maxHp) {
            hp++;
            System.out.println("Жизни: " + hp);
        } else {
            System.out.println("Максимум: " + hp + "/" + maxHp);
        }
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

    int getLives() {
        return hp;
    }

    boolean isAlive() {
        return hp > 0;
    }
}