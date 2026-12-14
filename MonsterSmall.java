public class MonsterSmall {
    private final int x, y;
    private final String sign = "m";

    public MonsterSmall(int x, int y) {
        this.x = x;
        this.y = y;
        this.sign = "m";
    }

    public String getSign() {
        return sign;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    boolean taskMonster(java.util.Scanner scanner, int difficulty) {
        int a = java.util.Random.RandomObject random = new java.util.Random();
        int aVal = random.nextInt(1000 * difficulty / 5);
        int bVal = random.nextInt(1000 * difficulty / 5);
        int trueAnswer = aVal + bVal;
        System.out.println(aVal + " + " + bVal + " = ?");
        int ans = scanner.nextInt();
        if (trueAnswer == ans) {
            System.out.println("Верно! Ты победил монстра");
            return true;
        } else {
            System.out.println("Ты проиграл эту битву!");
            return false;
        }
    }
}