import java.util.Random;

public class Arena {
    private int move = 0;
    private final int width, height;
    private String[][] grid;
    private boolean won = false;
    private MonsterSmall[] monsters;
    private final String[] signs = {"H", "F", "m", "s", "l"};

    public Arena(int width, int height, int level, Random rand, Hero hero, Fortress fort) {
        this.width = width;
        this.height = height;
        this.grid = new String[height][width];
        for (int y = 0; y < height; y++)
            for (int x = 0; x < width; x++)
                grid[y][x] = "  ";

        grid[hero.getY() - 1][hero.getX() - 1] = hero.getSign();
        grid[fort.getY() - 1][fort.getX() - 1] = fort.getSign();

        int free = countFree();
        int monsterCount = Math.min(free, width * height * level / 10);
        monsters = new MonsterSmall[monsterCount];
        for (int i = 0; i < monsterCount; i++) {
            int x, y;
            do {
                x = rand.nextInt(width);
                y = rand.nextInt(height);
            } while (!grid[y][x].equals("  "));
            monsters[i] = new MonsterSmall(x + 1, y + 1);
            grid[y][x] = monsters[i].getSign();
        }

        int heartCount = Math.min(free, width * height * level / 20);
        for (int i = 0; i < heartCount; i++) {
            int x, y;
            do {
                x = rand.nextInt(width);
                y = rand.nextInt(height);
            } while (!grid[y][x].equals("  "));
            if (i % 2 == 0) {
                grid[y][x] = "s";
            } else {
                grid[y][x] = "l";
            }
        }
    }

    private int countFree() {
        int c = 0;
        for (String[] row : grid)
            for (String cell : row)
                if (cell.equals("  ")) c++;
        return c;
    }

    void render() {
        String top = " + ";
        String mid = "—— + ";
        for (int y = 0; y < height; y++) {
            System.out.println(top + mid.repeat(width));
            for (int x = 0; x < width; x++) {
                System.out.print(" | ");
                System.out.print(grid[y][x]);
            }
            System.out.println(" |");
        }
        System.out.println(top + mid.repeat(width));
    }

    void handleTurn(java.util.Scanner input, Hero hero, Fortress fort) {
        System.out.println("Куда идти (только по горизонтали/вертикали на 1 клетку)\n"
                + "Формат: x y или x и y отдельно\n"
                + "Ты здесь: (x=" + hero.getX() + ", y=" + hero.getY() + ")");
        int x = input.nextInt();
        int y = input.nextInt();

        if (x >= 1 && x <= width && y >= 1 && y <= height
                && Math.abs(x - hero.getX()) + Math.abs(y - hero.getY()) == 1) {
            attempt(x, y, hero, fort);
        } else {
            System.out.println("Неправильный ход.");
        }
    }

    void attempt(int x, int y, Hero hero, Fortress fort) {
        if (grid[y - 1][x - 1].equals("  ")) {
            grid[hero.getY() - 1][hero.getX() - 1] = "  ";
            grid[y - 1][x - 1] = hero.getSign();
            hero.moveTo(x, y);
            move++;
            System.out.println("ОК. Новые координаты: " + hero.getX() + "," + hero.getY() + ", ход #" + move);
        } else if (grid[y - 1][x - 1].equals("F")) {
            System.out.println("Форт захвачен! Победа!");
            won = true;
        } else if (grid[y - 1][x - 1].equals("m")) {
            for (MonsterSmall m : monsters) {
                if (m.getX() == x && m.getY() == y) {
                    System.out.println("Битва! Реши пример.");
                    if (m.taskMonster(input, 1)) {
                        grid[hero.getY() - 1][hero.getX() - 1] = "  ";
                        grid[y - 1][x - 1] = hero.getSign();
                        hero.moveTo(x, y);
                        move++;
                    } else {
                        hero.damage();
                    }
                    break;
                }
            }
        } else if (grid[y - 1][x - 1].equals("s")) {
            grid[hero.getY() - 1][hero.getX() - 1] = "  ";
            grid[y - 1][x - 1] = hero.getSign();
            hero.heal();
        } else if (grid[y - 1][x - 1].equals("l")) {
            grid[hero.getY() - 1][hero.getX() - 1] = "  ";
            grid[y - 1][x - 1] = hero.getSign();
            hero.heal();
        }
    }

    boolean won() {
        return won;
    }
}