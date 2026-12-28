public class Tile {
    private int TILE_WIDTH;
    private int TILE_HEIGHT;

    // Direction to tell units how to move
    private int tileDriection;


    Tile(){
        this.TILE_HEIGHT = 40;
        this.TILE_WIDTH = 40;
        this.tileDriection = -11111;
    }

    public void setDirection(int direction){
        if (direction > -1 && direction < 8){
            this.tileDriection = direction;
        }
        else{
            System.out.println("Invalid position. Please select a value between 0 and 7");
        }
    }

}
