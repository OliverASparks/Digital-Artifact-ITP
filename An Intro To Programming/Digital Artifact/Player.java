import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
public class Player {
    /// initilise player OOP Properties
    
    private int _playerMatches;
    private String _playerSymbol;
    private String _playerName;
    private int _playerWins;
    private int _playerXP;
    private int _playerCoinCount;
    private Game _currentGame;
    private List<String> _usedSymbols = new ArrayList<>();

    private ArrayList<String> playerInventory= new ArrayList<String>();
   
    ///
    /// 
    public Player(){
        
    }
    
    public void main(String[] args) {
        
        
   
   
       Scanner inputScanner = new Scanner(System.in); // creates a new scanner
        System.out.println("Hello and welcome to the noughts and crosses game. Let's customise your experience here");
        System.out.println("--------------------------------------------------------------");
        Boolean isOnboardingModeValid = false;
        do {
           
            try{
                System.out.println("Would you like to " + "\n" + "1) create a player " + "\n" + "2) laod a player from save");
                int onboardMode = inputScanner.nextInt();

                if (onboardMode == 1) {
                    this.OnboardNewPlayer();
                    break;
                }
                else if (onboardMode == 2) {
                    loadPlayerSaveData(this);
                    break;

                }
            
            
            }
            catch (Exception ex) {
                System.out.println("Sorry, thats not a valid input, please try again." + ex);
            }
            } while (isOnboardingModeValid == false);
            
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
           
            
        } while (!_currentGame.getUsedSymbols().contains(symbolEntered));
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
    
    public Player(String playerSymbol, int playerMatches, int playerWins, int playerXP, int playerCoinCount, List usedSymbols ) { //initilise player constructor, via private vars at top
        this._playerSymbol = playerSymbol;
        this._playerMatches = playerMatches;
        this._playerWins = playerWins;
        this._playerXP = playerXP;
        this._playerCoinCount =playerCoinCount;
        this._usedSymbols = usedSymbols;
        main(null);
    }
    public void returnStats() {
        // returns the players stats
        System.out.println("Placeholder");
    }
    public void shop() {
        // loads the shop
        System.out.println("Placeholder");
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
        try {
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
        catch (Exception e){
            System.out.println("That is not a valid file location - please try again....");
            return false;
        }

    }

        
        

}

