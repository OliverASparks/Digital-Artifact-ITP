import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class Game {
    String[][] gameGrid = new String[3][3]; // initilise the game grid, using a 3D ARRAY in form of row, col
    private Player _playerArray[] = new Player[2]; // initilise the player array, using a 1D ARRAY in form of player index 
    private int currentPlayerIndex = 0; // the index of the current player playing
    int gameIndex;
    private int _turnsPlayed = 1; // how many turns have been played in the game
    private String _gameStatus = "in_progress"; //the state of the game
    private List<String> _usedSymbols = new ArrayList<>(); // the symbols that have been used in the game
    private Scanner _inputScanner; //private scanner
    
    public Game(Scanner inputScanner, Player[] players) { //creates a new game and adds the players. 
        this._inputScanner = inputScanner;
        System.out.println("A new game has been created!");
        initiliseGame(players); // passes or creates players within the game
    }

    // getters
    public Player getPlayer(int index){ //get the player at the specified index
        return _playerArray[index];
    }
    public boolean addPlayer(int index){ // adds  a player to a game
        try{
            Player player = new Player(null,0,0,0,0, this.getUsedSymbols()); // add a new player in, filling in placeholder stats
            _playerArray[index] = player; // adds the player to the array
            player.onboard(_inputScanner); // onboards the player, and actually capture their correct stats.
            return true;
        }
        catch (Exception error){
            System.out.println("An error occufred whilst creating a new player: " + error); // returns false if an error occurs
            return false;
        }

    }
    public List<String> getUsedSymbols(){ // returns a list of used symbols within the game
        return _usedSymbols;
    }
    public Player[] getPlayerArray(){ // returns the players in the player array
        return _playerArray;
    }
    
    public int getTurnsPlayed(){ //returns the amount of turns played in the game
        return _turnsPlayed;
    }
    public String getGameStatus(){ // returns the stats of the game ie in_progress / has_ended
        return _gameStatus;
    }
    public boolean addUsedSymbol(String symbol){ // adds a symbol to the symbol array
        try{
            _usedSymbols.add(symbol);
            return true;
        }
        catch (Exception e){ // exeption handling if an error occurs, and an error is returned
            System.out.println("An error occured whilst adding a symbol: " + e);
            return false;
        }
        
        
    }

    // setters
    public int incrementTurnsPlayed(){ // incrememnts the turns played in a game and saves
        _turnsPlayed = _turnsPlayed + 1;
        return _turnsPlayed;
    }
    public String setGameStatus(String status){ // sets the game status to the specified status
        _gameStatus = status;
        return _gameStatus;
    }

   
  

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
             
    // Example Game Grid outputted
    //      0   1   2
    // 0  x  |  o  | x
    // 1  o  |  x  | x
    // 2  o  |  o  | x


   
    public void initilisePlayers() {
        // ONBOARD 2X NEW PLAYERS TO THE GAME 
        //[PLAYERS will be able to load progress through the onboarding over there,]
        
        
        this.addPlayer(0);
        this.addPlayer(1);
        //adds both players to the game

    }
    public void initiliseGameGrid() { //initilises each square to be blank inside of the game

        for (int row = 0; row<=2; row++) { // makes each square blank until a column is added
            
            for (int column = 0; column <=2; column++) {
                gameGrid[row][column] = " - " ; 
            }
            
        }
    }
    public void initiliseGame(Player[] players) { // gets the game ready for the game to take place
        // PLAYERS  
        if (players == null){ // If no players have been created in the session onboard players

          
            initilisePlayers();
        }
        else { // if they have, use the saved players in the game
            _playerArray = players;
            System.out.println("loading players from the previous game....");
        }
        
        // Initilise the game grid
        initiliseGameGrid();
        //Onboard new players
        
        displayGrid(); // displays the grid
        while (getGameStatus().equals("in_progress")) { // while the game is stil going, keep playing turns
            playTurn();
        }
    }
    

    

    public boolean checkForWin() { // checks for a win in the game - including up, down and horizontal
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
            setGameStatus("Winner"); // the last player to play is crowned the winner....
        }

        if (getTurnsPlayed() >= 9){ // check for a draw
            hasPlayerWon =true;
            setGameStatus("Draw"); //game is set to a draw, so no player is congratulated
        }

        
        
        return hasPlayerWon;
    }

    public boolean checkIfMoveIsAllowed(int row, int col) { // checks if a move is in the grid or if someone is already there
        // checks if a move is allowed to be made
        try {
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("The row and column you have entered is not valid, please enter a row and column between 0-2");
                return false; 
            
            }
            else {
                String getCurrentPlace = gameGrid[row][col];
                if (getCurrentPlace == " - ") { // if a place is blank, a move is valid
                    return true;
                }

                else {
                    System.out.println("A player has already placed here, hence this move is not valid - please place elsewhere");
                    return false; // a move is not valid and an error is displayed
                }
            }
        }      
                
        catch (Exception e){ // errors are caught if something wrong happens
            System.out.println("An error occured whilst determining if the move is allowed: " + e);
            return false;
        }
            
            
        
        

    }
    

    public void initiliseNextTurn() { // changes the players turn.
        //gets the game ready for the next turn
        if (currentPlayerIndex == 1) {
            currentPlayerIndex =2;
        }
        else if (currentPlayerIndex ==2) {
            currentPlayerIndex =1;
        }
        else {
            debugMsgWrite("Error", "An Error occured whilst trying to change the player in the game"); // an error is written if an error occurs.
        }
    }
    public int getCurrentPlayerIndex() { // returns the index of the player array, hence who is playing.
        return this.currentPlayerIndex;
    }

    public void playTurn() { // the main sub responsible for the game - where players actually play....
        Boolean isInputValid = false;
        int rowInput = 0;
        int colInput = 0;
        while (isInputValid == false) { // loops round, until the player enters an input that is valid.
            try { 
            System.out.println("Please enter the row of the square you would like to place at: ");
            rowInput = _inputScanner.nextInt();
            System.out.println("Please enter the col of the square you wish to place at: ");
            colInput = _inputScanner.nextInt();
            // gets the row and col that the user wishes to place at
           
            isInputValid = checkIfMoveIsAllowed(rowInput, colInput); // checks if a move is valid
            if (isInputValid.equals(false)) { // if an input isnt valid, an error is displayed
                System.out.println("This square has already been taken, please enter the location of a square that has not yet been played at ");
            }
            else
                isInputValid = true; // continue on if an input is valid 
        
        gameGrid[rowInput][colInput] = " " + getPlayer(getCurrentPlayerIndex()).getPlayerSymbol() + " "; // adds the current players symbol to the location specified if its valid
        System.out.println(getPlayer(getCurrentPlayerIndex()).getPlayerName() + "Succesfully placed your symbol at the position indicated.");
        boolean hasPlayerWon = checkForWin(); // at the end of a turn, check if a player has won.
        if (hasPlayerWon == true){ // if a player has won, display the end grid and the winning ceremony.
            displayGrid();
            winningCeromony();
            return;
        }
        // finish the players turn, and move on -> if no win
        incrementTurnsPlayed(); 
        changeTurn();
        displayGrid();
        
         }
         catch (Exception e) { // handling for invalid inputs ie strings
            _inputScanner.nextLine();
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
        else { // if the game s not a draw, congratulate the winner
            System.out.println("Congrats " + getPlayer(getCurrentPlayerIndex()).getPlayerName() + " you have won the game of noughts and crosses!");
            getPlayer(getCurrentPlayerIndex()).incrementPlayerWins();
        }
        // increment stats for players (for the save file)
        for (Player gamePlayer: getPlayerArray()){
            gamePlayer.incrementPlayerMatches();
            gamePlayer.addPlayerCoins(5);
            gamePlayer.addPlayerXP(5);
        }
        
    }

   
    public void changeTurn() { // change the turn of the player to the next player (alernate the player index...)
        if (currentPlayerIndex == 1) {
            currentPlayerIndex = 0;
        }
        else if (currentPlayerIndex == 0) {
            currentPlayerIndex = 1;
        }
         else {
            debugMsgWrite("Error", "An Error occured whilst trying to change the player in the game"); // an error if something unexpected happens
        }

        System.out.println("It's now " + getPlayer(getCurrentPlayerIndex()).getPlayerName() + "'s turn") ; // greets the player.
    }

    public void debugMsgWrite(String type, String message) { // handles debug messages within the game....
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

    public boolean checkIfSymbolAllowed(String symbol) { // checks if a user can use this symbol within the game (aka it is not already in the game)
        boolean isSymbolAllowed = true;
        for (Player thisplayer : getPlayerArray())
            if (thisplayer.getPlayerSymbol() == symbol) { // if a player is using the symbol - it is NOT allowed.
                isSymbolAllowed = false;
            }
        return isSymbolAllowed;

    }
}

    
