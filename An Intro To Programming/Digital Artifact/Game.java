public class Game {
    String[][] gameGrid = new String[3][3]; // initilise the game grid, using a 3D ARRAY in form of row, col
    Player playerArray[];
    public static void main(String[] args) {
        
        // Example Game Grid
        //      0   1   2
        // 0  x  |  o  | x
        // 1  o  |  x  | x
        // 2  o  |  o  | x


    }

    public void displayGrid() {  // displays the game grid to the user at the end of each turn
        System.out.println(" |  1  | 2  | 3 ");
        for (int row = 0; row<=2; row++) {
            System.out.println((row + 1)   +  "   ");
            for (int column = 0; column <=2; column++) {
                System.out.print(" | " + gameGrid[row][column] + "  | ");
            }
            System.out.println();
        }
    }
    public void initilisePlayers() {
          // ONBOARD 2X NEW PLAYERS TO THE GAME 
        //[PLAYERS will be able to load progress through the onboarding over there,]
        playerArray[0] = new Player(null, 0, 0, 0, 0);  //using placeholder data until the actual data is loaded/created
        playerArray[1] = new Player(null,0,0,0,0);

    }
    public void initiliseGameGrid() { //initilises each square to be blank inside of the game

        for (int row = 0; row<=2; row++) {
            
            for (int column = 0; column <=2; column++) {
                gameGrid[row][column] = " " ; 
            }
            
        }
    }
    public void initiliseGame() {
        // Initilise the game grid
        initiliseGameGrid();
        //Onboard new players
        initilisePlayers();



    }

    public void checkForWin() {
        // checks for a win after a move has been made
        System.out.println("Placeholder");
    }

    public void checkIfMoveIsAllowed() {
        // checks if a move is allowed to be made
        System.out.println("Placeholder");
    }

    public void initiliseNextTurn() {
        //gets the game ready for the next turn
        System.out.println("Placeholder")
    }

    public void winningCeromony() {
        // congratulates a player for winning/ notification of a draw
        System.out.println("Placeholder");
    }

    public void nextGame() {
        // asks the player if they want to continue to the next round, or end the game there.
        System.out.println("Placeholder");
    }
    
}