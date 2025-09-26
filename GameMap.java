import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class GameMap {

    private char[][] map;

    private  String filePath;

    private File gameMapFile;

    private int[] playerPos;


    public GameMap(int height, int width, String filePath){
        this.filePath = filePath;
        this.gameMapFile = new File(filePath);
        this.map = new char[height][width];
        loadMap();
        this.playerPos = getPlayerPos();
    }

    public char[][] getMap(){
        return this.map;
    }

    public File getGameMapFile(){
        return this.gameMapFile;
    }

     public void loadMap(){

        try {
            BufferedReader mapLoader = new BufferedReader(new FileReader(gameMapFile));    
            String line;
            int row = 0;

            //reads line by line until null which is the end of file
            while((line = mapLoader.readLine()) != null){
                for(int j = 0; j < map[row].length; j++){ //loops through and sets the column cell to the current map[0][j]
                    map[row][j] = line.charAt(j);
                }
                row++; //increments row, so it moves to the next line for example map[row][0]
            }

        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }


    //this gives us the position as an array of the current player position
    public int[] getPlayerPos(){

        for(int row = 0; row < map.length; row++){
            for(int col = 0; col < map[row].length; col++){
                if(map[row][col] == '&'){
                    return new int[] {row, col};
                }
            }
        }
        return null;
    }

    public void setPlayerPos(String direction){
        //row + 1 for down, row - 1 for up, col + 1 for right, col - 1 for left
        //update labels

        int currentRow = playerPos[0];
        int currentCol = playerPos[1];

        int newRow = currentRow;
        int newCol = currentCol;

        switch(direction){
            case "up":
                newRow--;
                break;
            case "down":
                newRow++;
                break;
            case "left":
                newCol--;
                break;
            case "right":
                newCol++;
                break;
        }
       
        if(newRow < 0 || newRow >= map.length || newCol < 0 || newCol >= map[0].length){
            return;
        }


        //updates the map array so the player character moves, and the old position is now a .
        map[currentRow][currentCol] = '.';
        map[newRow][newCol] = '&';

        //updates the global player position
        playerPos[0] = newRow;
        playerPos[1] = newCol;

    }
    
}
