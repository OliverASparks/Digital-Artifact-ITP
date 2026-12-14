import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class TestGame {
    String[][] gameGrid = new String[3][3]; // initilise the game grid, using a 3D ARRAY in form of row, col
    private TestPlayer _playerArray[] = new TestPlayer[2]; // initilise the player array, using a 1D ARRAY in form of player index
    private int currentPlayerIndex = 0; 
    int gameIndex;
    private int _turnsPlayed = 1;
    private String _gameStatus = "in_progress";
    private List<String> _usedSymbols = new ArrayList<>();
    private Scanner inputScanner;
    
    public TestGame(Scanner inputScanner, TestPlayer[] players) {
        this.inputScanner = inputScanner;
        System.out.println("A new game has been created!");
        initiliseGame(players);
    }

    // getters
    public TestPlayer getPlayer(int index){
        return _playerArray[index];
    }
    public boolean addPlayer(int index){
        try{
            TestPlayer player = new TestPlayer();
            _playerArray[index] = player;
            player.onboard(inputScanner);
            return true;
        }
        catch (Exception error){
            System.out.println("An error occufred whilst creating a new player: " + error);
            return false;
        }

    }
    public List<String> getUsedSymbols(){
        return _usedSymbols;
    }
    public TestPlayer[] getPlayerArray(){
        return _playerArray;
    }
    
    public int getTurnsPlayed(){
        return _turnsPlayed;
    }
    public String getGameStatus(){
        return _gameStatus;
    }
    public boolean addUsedSymbol(String symbol){
        try{
            _usedSymbols.add(symbol);
            return true;
        }
        catch (Exception e){
            System.out.println("An error occured whilst adding a symbol: " + e);
            return false;
        }
        
        
    }

    // setters
    public int incrementTurnsPlayed(){
        _turnsPlayed = _turnsPlayed + 1;
        return _turnsPlayed;
    }
    public String setGameStatus(String status){
        _gameStatus = status;
        return _gameStatus;
    }

            
    // Example Game Grid
    //      0   1   2
    // 0  x  |  o  | x
    // 1  o  |  x  | x
    // 2  o  |  o  | x


  

        public void displayGrid() {  // displays the game grid to the user at the end of each turn
        System.out.println("  |  0   | 1    | 2 ");
        for (int row = 0; row<=2; row++) {
            System.out.print((row ));
            for (int column = 0; column <=2; column++) {
                System.out.print(" | " + gameGrid[row][column] + "   ");
            }
            System.out.println();
        }
    }
   
    public void initilisePlayers() {
          // ONBOARD 2X NEW PLAYERS TO THE GAME 
        //[PLAYERS will be able to load progress through the onboarding over there,]
        // playerArray[0] = new Player(null, 0, 0, 0, 0);  //using placeholder data until the actual data is loaded/created
        // playerArray[1] = new Player(null,0,0,0,0);
        this.addPlayer(0);
        this.addPlayer(1);

    }
    public void initiliseGameGrid() { //initilises each square to be blank inside of the game

        for (int row = 0; row<=2; row++) {
            
            for (int column = 0; column <=2; column++) {
                gameGrid[row][column] = " " ; 
            }
            
        }
    }
    public void initiliseGame(TestPlayer[] players) { // MAIN CLASS - SETS UP THE GAME FOR PLAYING 
        
        if (players == null){

          
            initilisePlayers();
        }
        else {
            _playerArray = players;
            System.out.println("loading players from the previous game....");
        }
        
        // Initilise the game grid
        initiliseGameGrid();
        //Onboard new players
        
        displayGrid();
        while (getGameStatus().equals("in_progress")) {
            playTurn();
        }
    }
    

    

    public boolean checkForWin() {
        // checks for a win after a move has been made
        String currentPlayerSymbol = getPlayer(getCurrentPlayerIndex()).getPlayerSymbol();
        boolean hasPlayerWon = false;
        for (int index = 0; index<=2; index++) {
            // check for a horizontal win
            if (gameGrid[0][index] == currentPlayerSymbol && gameGrid[1][index] == currentPlayerSymbol && gameGrid[2][index] == currentPlayerSymbol) {
                hasPlayerWon = true;
            }
            // check for a vertical win
            if (gameGrid[index][0] == currentPlayerSymbol && gameGrid[index][1] == currentPlayerSymbol && gameGrid[index][2] == currentPlayerSymbol) {
                hasPlayerWon = true;
            }
        }
        // check for diagnoal win #1
        if (gameGrid[0][0].equals(currentPlayerSymbol) && gameGrid[1][1].equals(currentPlayerSymbol) && gameGrid[2][2].equals(currentPlayerSymbol)) {
            hasPlayerWon = true;
        }
        // check for diagonal win #2
        if (gameGrid[0][2].equals(currentPlayerSymbol) && gameGrid[1][1].equals(currentPlayerSymbol) && gameGrid[2][0].equals(currentPlayerSymbol)) {
            hasPlayerWon = true;
        }
        // update game status
        if (hasPlayerWon == true){
            setGameStatus("Winner");
        }

        if (getTurnsPlayed() >= 9){ // check for a draw
            hasPlayerWon =true;
            setGameStatus("Draw");
        }

        
        
        return hasPlayerWon;
    }

    public boolean checkIfMoveIsAllowed(int row, int col) {
        // checks if a move is allowed to be made
        try {
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("The row and column you have entered is not valid, please enter a row and column between 0-2");
                return false;
            
            }
            else {
                String getCurrentPlace = gameGrid[row][col];
                if (getCurrentPlace == " ") {
                    return true;
                }

                else {
                    return false;
                }
            }
        }      
                
        catch (Exception e){
            System.out.println("An error occured whilst determining if the move is allowed: " + e);
            return false;
        }
            
            
        
        

    }
    

    public void initiliseNextTurn() {
        //gets the game ready for the next turn
        if (currentPlayerIndex == 1) {
            currentPlayerIndex =2;
        }
        else if (currentPlayerIndex ==2) {
            currentPlayerIndex =1;
        }
        else {
            debugMsgWrite("Error", "An Error occured whilst trying to change the player in the game");
        }
    }
    public int getCurrentPlayerIndex() {
        return this.currentPlayerIndex;
    }

    public void playTurn() {
        Boolean isInputValid = false;
        int rowInput = 0;
        int colInput = 0;
        while (isInputValid == false) {
            try { 
            System.out.println("Please enter the row of the square you would like to place at: ");
            rowInput = inputScanner.nextInt();
            System.out.println("Please enter the col of the square you wish to place at: ");
            colInput = inputScanner.nextInt();
            
           
            isInputValid = checkIfMoveIsAllowed(rowInput, colInput);
            if (isInputValid.equals(false)) {
                System.out.println("This square has already been taken, please enter the location of a square that has not yet been played at ");
            }
            else
                isInputValid = true;
        
        gameGrid[rowInput][colInput] = getPlayer(getCurrentPlayerIndex()).getPlayerSymbol();
        System.out.println(getPlayer(getCurrentPlayerIndex()).getPlayerName() + "Succesfully placed your symbol at the position indicated.");
        boolean hasPlayerWon = checkForWin();
        if (hasPlayerWon == true){
            displayGrid();
            winningCeromony();
            return;
        }
        // finish the players turn, and move on.
        incrementTurnsPlayed();
        changeTurn();
        displayGrid();
        
         }
         catch (Exception e) {
            inputScanner.nextLine();
            System.out.println("Sorry, that was not a valid input, please enter a number between 0-2 for the row and column of the square you would like to place at");
            continue;
        }
      }        


    }

    public void winningCeromony() {
        // congratulates a player for winning/ notification of a draw
        if (getGameStatus().equals("Draw")){
            System.out.println("The game has ended in a draw. There is no winner/");
        }
        else {
            System.out.println("Congrats " + getPlayer(getCurrentPlayerIndex()).getPlayerName() + " you have won the game of noughts and crosses!");
            getPlayer(getCurrentPlayerIndex()).incrementPlayerWins();
        }
        // increment stats for players
        for (TestPlayer gamePlayer: getPlayerArray()){
            gamePlayer.incrementPlayerMatches();
            gamePlayer.addPlayerCoins(5);
            gamePlayer.addPlayerXP(5);
        }
        
    }

   
    public void changeTurn() {
        if (currentPlayerIndex == 1) {
            currentPlayerIndex = 0;
        }
        else if (currentPlayerIndex == 0) {
            currentPlayerIndex = 1;
        }
         else {
            debugMsgWrite("Error", "An Error occured whilst trying to change the player in the game");
        }

        System.out.println("It's now " + getPlayer(getCurrentPlayerIndex()).getPlayerName() + "'s turn") ;
    }

    public void debugMsgWrite(String type, String message) {
        if (type.equals("Debug")){
            System.out.println("[DEBUG] " +message );
        }
        else if (type.equals("Warning")){
            System.out.println("[WARNING] " +message );
        }
        else if (type.equals("Error")){
            System.out.println("[ERORR] " +message );
        }
        else {
            System.out.println("[MESSAGE] " + message);
        }
    }

    public boolean checkIfSymbolAllowed(String symbol) {
        boolean isSymbolAllowed = true;
        for (TestPlayer thisplayer : getPlayerArray())
            if (thisplayer.getPlayerSymbol() == symbol) {
                isSymbolAllowed = false;
            }
        return isSymbolAllowed;

    }
}

    
