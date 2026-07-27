// Name: Eyobel Demewoze Tadesse

import java.util.Random;

public class Maze {
    private Tile[][] grid;
    private int size;

    public Maze(int size) {
        this.size = size;
        grid = new Tile[size][size];
        createMaze();
    }

    private void createMaze() {
        Random random = new Random();
        int exitX = random.nextInt(size);
        int exitY = random.nextInt(size);

        // The player starts at (0, 0), so the exit needs another place.
        while (exitX == 0 && exitY == 0) {
            exitX = random.nextInt(size);
            exitY = random.nextInt(size);
        }

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                boolean isStart = x == 0 && y == 0;
                boolean isExit = x == exitX && y == exitY;
                boolean isWall = false;

                // I keep the wall amount low so the game usually stays playable.
                if (!isStart && !isExit) {
                    isWall = random.nextInt(100) < 20;
                }

                grid[x][y] = new Tile(isWall, isExit);
            }
        }
    }

    public Tile getTile(int x, int y) {
        return grid[x][y];
    }

    public int getSize() {
        return size;
    }
}
