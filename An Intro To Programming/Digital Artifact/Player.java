import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
public class Player {
    /// initilise player OOP Properties
    
    private int _playerMatches;
    private String _playerSymbol;
    private String _playerName;
    private int _playerWins;
    private int _playerXP;
    private int _playerCoinCount;
    private ArrayList<String> playerInventory= new ArrayList<String>();

    ///
    public void main(String[] args) {
        
        
   
   
       Scanner inputScanner = new Scanner(System.in); // creates a new scanner
        System.out.println("Hello and welcome to the noughts and crosses game. Let's customise your experience here");
        System.out.println("--------------------------------------------------------------");
        Boolean isOnboardingModeValid = false;
        while (isOnboardingModeValid == false) {
        System.out.println("Would you like to " + "\n" + " 1) load a player profile " + "\n" + "2) create a new player");
        String onboardMode = inputScanner.nextLine();

        if (onboardMode.equals(1) ) {
            this.OnboardNewPlayer();
        }
        else if (onboardMode.equals(2)) {
            this.LoadPlayer();

        }
        
        }
    }
    ///
    
    private boolean OnboardNewPlayer() {
        
        Scanner inputScanner = new Scanner(System.in); // creates a new scanner
        String Symbol = "";
        String symbolEntered = "";
        System.out.println("Hello New Player: What is your name? "); // asks user for first na,e
        String PlayerName = inputScanner.nextLine();
        do {
            System.out.println("Welcome " + PlayerName + ", what symbol would you like to play as ? "); // asks user for surname
            symbolEntered = inputScanner.nextLine();
           
            
        } while (!checkIfSymbolAllowed(symbolEntered, playerArray));
        this._playerSymbol = symbolEntered;
        
        
        System.out.println("Thank you! We have succesfully onboarded you to the game, " + PlayerName);  // summary msg
        return true;
    }
    private static void LoadPlayer() {
        System.out.println("Please enter the path of the file where your save point is located");
        
    }

    public String getPlayerSymbol() { // returns the player seleted symbol
        return this._playerSymbol;
    }
    public int getPlayerMatches() { // returns the player matches played count
        return this._playerMatches;
    }
    public int getPlayerWins() { // returns the players win count
        return this._playerWins;
    }
    public int getCurrentCoinAmount() { // returns the players win count
        return this._playerCoinCount;
    }
    public String getPlayerName() { // returns the players win count
        return this._playerName;
    }
    public int getPlayerXP() { // returns the players XP
        return this._playerXP;
    }
    public void setPlayerSymbol(String symbol){
        _playerSymbol = symbol;
    }
    public void setPlayerName(String name) {
        _playerName = name;
    }
    public void setPlayerMatches(int playerMatches){
        _playerMatches = playerMatches;
    }
    public void setPlayerWins(int playerWins){
        _playerWins = playerWins;
    }
    public void setCurrentCoinAmount(int coins){
        _playerCoinCount = coins;
    }
    public void setXP(int xp){
        _playerXP = xp;
    }
    
    public int incrementPlayerWins(){
        _playerWins = _playerWins + 1;
        return _playerWins;
    }
    public int incrementPlayerMatches(){
        _playerMatches = _playerMatches + 1;
        return _playerMatches;
    }

    public int addPlayerXP(int xp){
        _playerXP = _playerXP + xp;
        return _playerXP;
    }
    public int addPlayerCoins(int coins){
        _playerCoinCount = _playerCoinCount + coins;
        return _playerCoinCount;
    }
    
    public Player(String playerSymbol, int playerMatches, int playerWins, int playerXP, int playerCoinCount ) { //initilise player constructor, via private vars at top
        this._playerSymbol = playerSymbol;
        this._playerMatches = playerMatches;
        this._playerWins = playerWins;
        this._playerXP = playerXP;
        this._playerCoinCount =playerCoinCount;
    }
    public void returnStats() {
        // returns the players stats
        System.out.println("Placeholder");
    }
    public void shop() {
        // loads the shop
        System.out.println("Placeholder");
    }

    public boolean checkIfSymbolAllowed(String symbol, Player[] playerArray) {
        boolean isSymbolAllowed = true;
        for (Player thisplayer : playerArray)
            if (thisplayer._playerSymbol == symbol) {
                isSymbolAllowed = false;
            }
        return isSymbolAllowed;

    }
    public void showPlayerStats(){
        System.out.println("Name:" + getPlayerName() + "\n GamesPlayed: " + getPlayerMatches() + "\n  Player Wins:" + getPlayerWins() + "\n Player XP: " + getPlayerXP() + "\n Coin Count:" + getCurrentCoinAmount());
    
    }
    public boolean writePlayerSaveData(Player Currentplayer){ // writes the players data to a save txt file at the end of the game.
        try {
            String fileName = Currentplayer.getPlayerName() + ".txt"; 
            FileWriter playerSaveWriter = new FileWriter(fileName);
            playerSaveWriter.write(Currentplayer.getPlayerName());
            playerSaveWriter.write(Currentplayer.getPlayerMatches());
            playerSaveWriter.write(Currentplayer.getPlayerWins());
            playerSaveWriter.write(Currentplayer.getPlayerXP());
            playerSaveWriter.write(Currentplayer.getCurrentCoinAmount());
            playerSaveWriter.close();
            return true;
        }
        catch (Exception error){
            System.out.println("Sorry an unexpected error occured whilst writing the save file: " + error);
            return false;
        }

    }

    public boolean loadPlayerSaveData(Player currentPlayer){ // responible for loading data from save files.
        Scanner inputScanner = new Scanner(System.in);
        System.out.println("Please enter the location of the text file to load");
        String fileSaveLocation = inputScanner.nextLine();
    
        File myFile = new File(fileSaveLocation);
        int currentLineCount = 0;
        try (Scanner myFileReader = new Scanner(myFile)) {
            while (myFileReader.hasNextLine()) {
                int data = myFileReader.nextInt();
                if (currentLineCount == 0) {
                    String stringReader = myFileReader.nextLine();
                    currentPlayer.setPlayerName(stringReader);
                }
                if (currentLineCount == 1){
                    currentPlayer.setPlayerMatches(data);
                }
                else if (currentLineCount == 2){
                    currentPlayer.setPlayerWins(data);
                }
                else if (currentLineCount == 3){
                    currentPlayer.setXP(data);
                }
                else if (currentLineCount == 4) {
                    currentPlayer.setCurrentCoinAmount(data);
                }
            }
            return true;
        }

        catch (Exception e){
            System.out.println("An error occured whilst reading players's save file data:" + e);
            return false;
        }

    }

        
        

}


