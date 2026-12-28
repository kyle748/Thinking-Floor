public class Map {
    enum tileType{
        plains,
        hills,
        forest,
        desert,
        ocean,
        mountain
    }

    Tile[][] map;

    // Basic 10x10 map of all plains
    Map(){
        Tile[][] freshMap = new Tile[10][10];
        // Width
        for (int i = 0; i < 10; i++){
            // Height
            for (int j = 0; j < 10; j++){
                freshMap[i][j] = new Tile();
            }
        }
    }

    // Map of x by y plains
    Map(int x, int y){
        Tile[][] freshMap = new Tile[x][y];

        // Width
        for (int i = 0; i < x; i++){
            // Height
            for (int j = 0; j < y; j++){
                freshMap[i][j] = new Tile();
            }
        }
        this.map = freshMap;
    }



    // Make sure there's checking on the size etc
    public Tile getTileAt(int i, int j){
        return map[i][j];
    }

    // Sets the tile at a position using an already created tile
    public void setTileAt(int i, int j, Tile tile){
        this.map[i][j] = tile;
    }
}
