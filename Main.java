
public class Main{

    public static int height = 10;
    public static int width = 20;

    public static void main(String[] args){

        //2d game map loader

        String mapLocationOne = "GameMap.txt";

        GameMap gameMapOne = new GameMap(10, 20, mapLocationOne);

        GameWindow gameWindow = new GameWindow("ASCII GAME", gameMapOne);

        //loads the window
        gameWindow.run();


        //next i'll make a class for the eventhandler, which will be initialized and used withing the GameWindow class


        //two variables for player position, one is the row value, the second is the col value of where the player is
        //read through map array, find where the & character is, set the row for the row there, and the col for col there

        int playerPos[] = gameMapOne.getPlayerPos();

    }

}

   