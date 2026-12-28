// Logic will be simple. Each unit has health, a speed, and a direction which will be taken from the "Tile" it is on
// to determine where it is going to move at that given moment simulating AI thinking without making each unit do
// complex calculations. It needs a position to grab the "tile" from, maybe change this to the tile it is on instead

public class Unit {

    // NEED TO FIGURE OUT IF THIS SHOULD BE IN BOTH OR JUST ONE CLASS
    // starts at north and goes clockwise
    public enum DIRECTION{
        NORTH,
        NORTHEAST,
        EAST,
        SOUTHEAST,
        SOUTH,
        SOUTHWEST,
        WEST,
        NORTHWEST
    }

    private int health;
    private int speed;
    private int direction;
    private Tile currentTile;

    public void setHealth(int health){
        this.health = health;
    }

    public void setSpeed(int speed){
        this.speed = speed;
    }

    // FIXME once tiles are properly set up
    public void setPosition(int posX, int posY){
        // this.currentTile = Tile.getTileAt(posX, posY);
    }

    public int getHealth() {
        return this.health;
    }

    public int getSpeed(){
        return this.speed;
    }

    public Tile getCurrentTile(){
        return this.currentTile;
    }
}
