// Name: Eyobel Demewoze Tadesse

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int mazeSize = 8;
        int startEnergy = 20;

        Maze maze = new Maze(mazeSize);
        Player player = new Player(0, 0, startEnergy);

        System.out.println("Welcome to the maze game!");
        System.out.println("Reach the exit before your energy becomes 0.");
        System.out.println("Use W, A, S, D to move, or Q to quit.");

        boolean gameIsRunning = true;

        while (gameIsRunning) {
            System.out.println();
            printMaze(maze, player);
            System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
            System.out.println("Energy: " + player.getEnergy());
            System.out.print("Move (W/A/S/D/Q): ");

            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                System.out.println("You quit the game.");
                gameIsRunning = false;
            } else if (input.equals("W") || input.equals("A") || input.equals("S") || input.equals("D")) {
                boolean moveWorked = tryToMove(input, player, maze);

                if (moveWorked && maze.getTile(player.getX(), player.getY()).getIsExit()) {
                    System.out.println("You escaped the maze!");
                    gameIsRunning = false;
                } else if (player.getEnergy() == 0) {
                    System.out.println("You ran out of energy!");
                    gameIsRunning = false;
                }
            } else {
                System.out.println("Please enter W, A, S, D, or Q.");
            }
        }

        scanner.close();
    }

    private static boolean tryToMove(String direction, Player player, Maze maze) {
        int nextX = player.getX();
        int nextY = player.getY();

        if (direction.equals("W")) {
            nextY++;
        } else if (direction.equals("S")) {
            nextY--;
        } else if (direction.equals("A")) {
            nextX--;
        } else if (direction.equals("D")) {
            nextX++;
        }

        if (isOutsideMaze(nextX, nextY, maze)) {
            System.out.println("You cannot leave the maze!");
            return false;
        }

        if (maze.getTile(nextX, nextY).getIsWall()) {
            System.out.println("You hit a wall!");
            return false;
        }

        // Now I know the move is allowed, so the player can really move.
        if (direction.equals("W")) {
            player.moveUp();
        } else if (direction.equals("S")) {
            player.moveDown();
        } else if (direction.equals("A")) {
            player.moveLeft();
        } else if (direction.equals("D")) {
            player.moveRight();
        }

        return true;
    }

    private static void printMaze(Maze maze, Player player) {
        for (int y = maze.getSize() - 1; y >= 0; y--) {
            for (int x = 0; x < maze.getSize(); x++) {
                if (player.getX() == x && player.getY() == y) {
                    System.out.print("P ");
                } else if (maze.getTile(x, y).getIsExit()) {
                    System.out.print("E ");
                } else if (maze.getTile(x, y).getIsWall()) {
                    System.out.print("# ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    private static boolean isOutsideMaze(int x, int y, Maze maze) {
        return x < 0 || y < 0 || x >= maze.getSize() || y >= maze.getSize();
    }
}
