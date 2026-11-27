package pacman.maze;

public class Maze {

    public static final int TILE = 24;
    public static final int ROWS = 21;
    public static final int COLS = 21;
    public static final int WIDTH = COLS * TILE;
    public static final int HEIGHT = ROWS * TILE;

    private final String[] source = {
            "#####################",
            "#.........#......... ",
            "..###.###.#.###.###. ",
            ".o###.###.#.###.###o.",
            ".....................",
            "#.###.#.#######.#.###",
            "#.....#....#....#...#",
            "#####.####.#.####.###",
            "#.........#.........#",
            "#.###.###.#.###.###.#",
            "....#...........#....",
            "###.#.##   ##.#.###.#",
            "#......#  o #........#",
            "..###.#.#####.#.###. ",
            "o.....#...#...#.....#",
            "#.#######.#.#######.#",
            "..........#..........",
            " .###.###.#.###.###..",
            "#o..#...........#..o#",
            "#...................#",
            "#####################"
    };

    private final char[][] cells = new char[ROWS][COLS];
    private int dots;

    public Maze() {
        reset();
    }

    public void reset() {
        dots=0;
        for(int row=0;row<ROWS;row++) {
            for(int col=0;col<COLS;col++) {
                cells[row][col] = col < source[row].length() ? source[row].charAt(col) : ' ';

                if(cells[row][col] == '.' || cells[row][col] == 'o') {
                    dots++;
                }
            }
        }
    }

    public boolean walkable(int row, int col) {
        return row >= 0 && row < ROWS && col >= 0 && col < COLS && cells[row][col] != '#';
    }

    public char get(int row, int col) {
        return cells[row][col];
    }

    public void eat(int row, int col) {
        if (cells[row][col] == '.' || cells[row][col] == 'o') {
            cells[row][col] = ' ';
            dots--;
        }
    }

    public int getDots() {
        return dots;
    }
}
