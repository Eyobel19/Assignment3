// Name: Eyobel Demewoze Tadesse

public class Tile {
    private boolean isWall;
    private boolean isExit;

    public Tile(boolean isWall, boolean isExit) {
        this.isWall = isWall;
        this.isExit = isExit;
    }

    public boolean getIsWall() {
        return isWall;
    }

    public boolean getIsExit() {
        return isExit;
    }
}
