import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
public class TestPlayer {
    /// initilise player OOP Properties
    
    private int _playerMatches;
    private String _playerSymbol;
    private String _playerName;
    private int _playerWins;
    private int _playerXP;
    private int _playerCoinCount;
    private TestGame _currentGame;
    private List<String> _usedSymbols = new ArrayList<>();

    private ArrayList<String> playerInventory= new ArrayList<String>();
   
    ///
    /// 
    public TestPlayer(){
        
    }
    
    public void onboard(Scanner inputScanner) {
        System.out.println("Hello and welcome to the noughts and crosses game. Let's customise your experience here");
        System.out.println("--------------------------------------------------------------");
        Boolean isOnboardingModeValid = false;
        do {
           
            try{
                System.out.println("Would you like to " + "\n" + "1) create a player " + "\n" + "2) Load a player from save");
                int onboardMode = inputScanner.nextInt();
                inputScanner.nextLine();

                if (onboardMode == 1) {
                    this.OnboardNewPlayer(inputScanner);
                    break;
                }
                else if (onboardMode == 2) {
                    loadPlayerSaveData(this, inputScanner);
                    break;

                }
            
            
            }
            catch (Exception ex) {
                System.out.println("Sorry, thats not a valid input, please try again." + ex);
            }
            } while (isOnboardingModeValid == false);
            
    }
    ///
    
    private boolean OnboardNewPlayer(Scanner inputScanner) {
        String Symbol = "";
        String symbolEntered = "";
        boolean isPlayerNameValid = false;
        String playerName = "";
        System.out.println("Hello New Player: What is your name? "); // asks user for first name
        while (isPlayerNameValid == false) {
            playerName = inputScanner.nextLine();
            if (playerName.trim().isEmpty()) {
                System.out.println("Invalid name. Please try again.");
            }
            else if (playerName.contains("[")) {
                System.out.println("Invalid name. Please try again.");
            }
            else {
                this._playerName = playerName;
                isPlayerNameValid = true;
            }
        }
        
        do {
            System.out.println("Welcome " + playerName + ", what symbol would you like to play as ? "); // asks user for surname
            symbolEntered = inputScanner.nextLine();
            symbolEntered.toLowerCase();
           
            
        } while (symbolEntered.length() != 1 || _usedSymbols.contains(symbolEntered));
        this._playerSymbol = symbolEntered;
        _usedSymbols.add(symbolEntered);
        
        
        addToPlayerInventory("☕ Cup of Tea");
        System.out.println("Thank you! We have succesfully onboarded you to the game, " + playerName);  // summary msg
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
    public List<String> getPlayerInventory(){
        return this.playerInventory;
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
    public boolean addToPlayerInventory(String itemName){
        playerInventory.add(itemName);
        return true;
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
    
    public TestPlayer(String playerSymbol, int playerMatches, int playerWins, int playerXP, int playerCoinCount, List usedSymbols ) { //initilise player constructor, via private vars at top
        this._playerSymbol = playerSymbol;
        this._playerMatches = playerMatches;
        this._playerWins = playerWins;
        this._playerXP = playerXP;
        this._playerCoinCount =playerCoinCount;
        this._usedSymbols = usedSymbols;
        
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
    public boolean writePlayerSaveData(TestPlayer currentPlayer){ // writes the players data to a save txt file at the end of the game.
        try {
            String fileName = currentPlayer.getPlayerName() + ".txt"; 
            FileWriter playerSaveWriter = new FileWriter(fileName);
            
            playerSaveWriter.write(Integer.toString(currentPlayer.getPlayerMatches()));
            playerSaveWriter.write(System.lineSeparator());
            playerSaveWriter.write(Integer.toString(currentPlayer.getPlayerWins()));
            playerSaveWriter.write(System.lineSeparator());
            playerSaveWriter.write(Integer.toString(currentPlayer.getPlayerXP()));
            playerSaveWriter.write(System.lineSeparator());
            playerSaveWriter.write(Integer.toString(currentPlayer.getCurrentCoinAmount()));
            playerSaveWriter.write(System.lineSeparator());
            playerSaveWriter.write(currentPlayer.getPlayerSymbol());
            playerSaveWriter.write(System.lineSeparator());
            for (String item : currentPlayer.getPlayerInventory()){
                playerSaveWriter.write(item);
                playerSaveWriter.write(System.lineSeparator());
            }
            playerSaveWriter.close();
            return true;
        }
        catch (Exception error){
            System.out.println("Sorry an unexpected error occured whilst writing the save file: " + error);
            return false;
        }

    }

    public boolean loadPlayerSaveData(TestPlayer currentPlayer, Scanner inputScanner){ // responible for loading data from save files.
        try {
            System.out.println("Please enter the name of the player you wish to load:");
            String fileSaveLocation = inputScanner.nextLine();
            currentPlayer.setPlayerName(fileSaveLocation);
            fileSaveLocation = fileSaveLocation + ".txt";
        

            File myFile = new File(fileSaveLocation);
            int currentLineCount = 0;
            try (Scanner myFileReader = new Scanner(myFile)) {
                while (myFileReader.hasNextLine()) {
                    String data = myFileReader.nextLine();
                    
                    if (currentLineCount == 0){
                        currentPlayer.setPlayerMatches(Integer.parseInt(data));
                    }
                    else if (currentLineCount == 1){
                        currentPlayer.setPlayerWins(Integer.parseInt(data));
                    }
                    else if (currentLineCount == 2){
                        currentPlayer.setXP(Integer.parseInt(data));
                    }
                    else if (currentLineCount == 3) {
                        currentPlayer.setCurrentCoinAmount(Integer.parseInt(data));
                    }
                    else if (currentLineCount == 4) {
                        String symbolFound = data;
                        if (symbolFound.length() == 1 && !_usedSymbols.contains(symbolFound)) {
                            currentPlayer.setPlayerSymbol(symbolFound);
                            _usedSymbols.add(symbolFound);
                        }
                        else {
                            String symbolEntered = "";
                            do {
                                System.out.println("The symbol in the save file is invalid or has already been used, please enter a new symbol to use for this player: ");
                                symbolEntered = inputScanner.nextLine();
                            } while (symbolEntered.length() != 1 || _usedSymbols.contains(symbolEntered));
                            currentPlayer.setPlayerSymbol(symbolEntered);
                            _usedSymbols.add(symbolEntered);
                        }
                    }
                    else if (currentLineCount >= 5) {
                        currentPlayer.addToPlayerInventory(data);
                        
                    }
                    currentLineCount++;
                }
                System.out.println("Success " + currentPlayer.getPlayerName() + "', your save data has been loaded into the game successfully.");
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

    public boolean hasSufficientCoins(int coins){
        if (this._playerCoinCount >= coins){
            _playerCoinCount = _playerCoinCount - coins;
            return true;
        }
        else {
            System.out.println("Sorry, you do not have enough coins to purchase this item. You currently have " + this._playerCoinCount + " coins, and" +coins + " are required to complete this transaction."); 
            return false;   
        }
    }

        
        

}

