import java.util.Random;
import java.util.Scanner;

public class Launcher {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== КВЕСТ: ПОПАДАТЬ В ФОРТ ===");
        System.out.println("Начать? (ДА/НЕТ)");
        String ready = input.nextLine();
        System.out.println("Ответ: " + ready);

        System.out.println("Сложность (1-5):");
        int level = input.nextInt();
        input.nextLine();

        System.out.println("Выбранная сложность: " + level);

        System.out.println("Настроить символы? (ДА/НЕТ)");
        String ans = input.nextLine();
        boolean custom = ans.trim().equalsIgnoreCase("ДА");

        int[] dims = chooseSize(input, custom, level);

        Hero hero = new Hero(rand.nextInt(dims[0]) + 1, dims[1]);
        Fortress fort = new Fortress(rand.nextInt(dims[0]) + 1, 1);
        Arena arena = new Arena(dims[0], dims[1], level, rand, hero, fort);

        while (hero.isAlive() && !(fort.getX() == hero.getX() && fort.getY() == hero.getY())) {
            arena.render();
            arena.handleTurn(input, hero, fort);
            if (arena.won()) break;
        }

        if (!hero.isAlive()) {
            System.out.println("Жизней нет. Итог: ...");
        }

        input.close();
    }

    static int[] chooseSize(Scanner input, boolean custom, int level) {
        if (custom) {
            System.out.println("Размер поля (например, 5 6):");
            String s = input.nextLine();
            if (s.contains(" ")) {
                String[] p = s.split(" ");
                return new int[]{Integer.parseInt(p[0]), Integer.parseInt(p[1])};
            } else {
                int n = Integer.parseInt(s);
                return new int[]{n, n};
            }
        } else {
            return new int[]{5 * level, 5 * level};
        }
    }
}