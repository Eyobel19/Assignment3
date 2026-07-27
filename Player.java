// Name: Eyobel Demewoze Tadesse

public class Player {
    private int x;
    private int y;
    private int energy;

    public Player(int startX, int startY, int startEnergy) {
        x = startX;
        y = startY;
        energy = startEnergy;
    }

    public void moveUp() {
        y++;
        useEnergy();
    }

    public void moveDown() {
        y--;
        useEnergy();
    }

    public void moveLeft() {
        x--;
        useEnergy();
    }

    public void moveRight() {
        x++;
        useEnergy();
    }

    // Every successful movement takes one energy point.
    private void useEnergy() {
        energy--;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getEnergy() {
        return energy;
    }
}
