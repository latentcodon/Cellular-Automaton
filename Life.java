import java.util.Arrays;
import java.util.SplittableRandom;

/** Finite 20 by 20 grid with a permanently dead exterior. */
public final class Life {
    static final int SIZE = 20;

    static boolean[] seed(int... positions) {
        boolean[] cells = new boolean[SIZE * SIZE];
        for (int pos : positions) cells[pos] = true;
        return cells;
    }

    static boolean[] step(boolean[] now) {
        boolean[] next = new boolean[now.length];
        for (int index = 0; index < now.length; index++) {
            int row = index / SIZE, col = index % SIZE, count = 0;
            for (int r = row - 1; r <= row + 1; r++) {
                if (r < 0 || r >= SIZE) continue;
                for (int c = col - 1; c <= col + 1; c++) {
                    if (c < 0 || c >= SIZE || (r == row && c == col)) continue;
                    if (now[r * SIZE + c]) count++;
                }
            }
            next[index] = count == 3 || (now[index] && count == 2);
        }
        return next;
    }

    static void check(boolean[] cells, int steps, boolean[] expected) {
        for (int i = 0; i < steps; i++) cells = step(cells);
        if (!Arrays.equals(cells, expected)) throw new AssertionError("Pattern mismatch");
    }

    public static void main(String[] args) {
        check(seed(0, 1, 20, 21), 1, seed(0, 1, 20, 21));
        check(seed(45, 46, 47), 1, seed(26, 46, 66));
        check(seed(45, 46, 47), 2, seed(45, 46, 47));
        check(seed(168, 189, 207, 208, 209), 4, seed(189, 210, 228, 229, 230));
        check(seed(19, 20, 21), 1, seed());
        System.out.println("Pattern checks passed.");
        SplittableRandom random = new SplittableRandom(2026);
        boolean[] cells = seed();
        for (int n = 0; n < 100;) {
            int index = random.nextInt(cells.length);
            if (!cells[index]) {
                cells[index] = true;
                n++;
            }
        }
        final int maxGeneration = 100;
        for (int g = 0; g <= maxGeneration; g++) {
            int count = 0;
            for (boolean live : cells) if (live) count++;
            System.out.printf("Generation %d | %d live cells%n", g, count);
            if (g == maxGeneration || count == 0) break;
            cells = step(cells);
        }
    }
}
