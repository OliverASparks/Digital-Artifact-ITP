/// imports 
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class Player {
    /// initilise player OOP Properties
    // private vars for player metadata and stats
    private int _playerMatches;
    private String _playerSymbol;
    private String _playerName;
    private int _playerWins;
    private int _playerXP;
    private int _playerCoinCount;
    private Game _currentGame;
    private List<String> _usedSymbols = new ArrayList<>(); 

    private ArrayList<String> playerInventory= new ArrayList<String>(); // a list of items in the players inventory.
   
    public Player(){
        
    }
    
    public void onboard(Scanner inputScanner) { // chooses how to onboard a player into the game
        System.out.println("Hello and welcome to the noughts and crosses game. Let's customise your experience here");
        System.out.println("--------------------------------------------------------------");
        Boolean isOnboardingModeValid = false;
        do {
           
            try{ // try loop to prevent crashes
                // asks the player if they want to create a player from scratch or load a local save file...
                System.out.println("Would you like to " + "\n" + "1) create a player " + "\n" + "2) Load a player from save"); 
                int onboardMode = inputScanner.nextInt();
                inputScanner.nextLine();

                if (onboardMode == 1) { // if 1 is chosen, create a new player
                    this.OnboardNewPlayer(inputScanner);
                    break;
                }
                else if (onboardMode == 2) { // if 2 is chosen, load a players saved data
                    boolean isSaveLoadSuccesful = loadPlayerSaveData(this, inputScanner);
                    if (isSaveLoadSuccesful == true) {
                        break;
                    }
                    else {
                        System.out.println("That isnt a valid save file. please try again.");
                    }
                    

                }
            
            
            }
            catch (Exception ex) { // exception handing to catch incorrect values.
                System.out.println("Sorry, thats not a valid input, please try again." + ex);
            }
            } while (isOnboardingModeValid == false);
            
    }
    ///
    
    private boolean OnboardNewPlayer(Scanner inputScanner) { // creates a new player from scratch and initilises their stats
        String Symbol = "";
        String symbolEntered = "";
        boolean isPlayerNameValid = false;
        String playerName = "";
        System.out.println("Hello New Player: What is your name? "); // asks user for first name
        while (isPlayerNameValid == false) {
            playerName = inputScanner.nextLine();
            if (playerName.trim().isEmpty()) { // checks the player actually enters a name
                System.out.println("Invalid name. Please try again.");
            }
            else if (playerName.contains("[")) { // check a player has no [] in their name -> ie so they cannot create their own clan tags....
                System.out.println("Invalid name. Please try again.");
            }
            else {
                this._playerName = playerName;
                isPlayerNameValid = true;
            }
        }
        
        do { // while a players symbol doesnt exist/ not valid, loop through the symbol selection process
            System.out.println("Welcome " + playerName + ", what symbol would you like to play as ? "); // asks user for surname
            symbolEntered = inputScanner.nextLine();
            symbolEntered.toLowerCase(); // all symbols are lowercase.
           
            
        } while (symbolEntered.length() != 1 || _usedSymbols.contains(symbolEntered)); //symbols must be one char and not already be used. this enforces these rules.
        this._playerSymbol = symbolEntered;
        _usedSymbols.add(symbolEntered);
        
        
        addToPlayerInventory("☕ Cup of Tea"); // all players get an inventory item for playing the game, who doesn't love a cup of tea :p
        System.out.println("Thank you! We have succesfully onboarded you to the game, " + playerName);  // summary msg
        return true;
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
    public List<String> getPlayerInventory(){ // returns the players inventory
        return this.playerInventory;
    }
    public void setPlayerSymbol(String symbol){ // sets the players symbol to the specified symbol
        _playerSymbol = symbol;
    }
    public void setPlayerName(String name) { // sets the players name to the name specified
        _playerName = name;
    }
    public void setPlayerMatches(int playerMatches){ // sets the players matches to the specified
        _playerMatches = playerMatches;
    }
    public void setPlayerWins(int playerWins){ // sets the players wins to the value specifiedx
        _playerWins = playerWins;
    }
    public void setCurrentCoinAmount(int coins){ // sets the players coins to the value specified
        _playerCoinCount = coins;
    }
    public void setXP(int xp){ // sets a players xp to the value specified
        _playerXP = xp;
    }
    public boolean addToPlayerInventory(String itemName){ // adds the specified item to the players inventory
        playerInventory.add(itemName);
        return true;
    }
   
    
    
    public int incrementPlayerWins(){ // increments the players win stat
        _playerWins = _playerWins + 1;
        return _playerWins;
    }
    public int incrementPlayerMatches(){ // increments the players matches played stat
        _playerMatches = _playerMatches + 1;
        return _playerMatches;
    }

    public int addPlayerXP(int xp){ // adds the specified XP to the player
        _playerXP = _playerXP + xp;
        return _playerXP;
    }
    public int addPlayerCoins(int coins){ // add the specified amount of coins to the players inventory
        _playerCoinCount = _playerCoinCount + coins;
        return _playerCoinCount;
    }
    
    public Player(String playerSymbol, int playerMatches, int playerWins, int playerXP, int playerCoinCount, List usedSymbols ) { //initilise player constructor, via private vars at top
        // intilises a player when created with the values specified.
        this._playerSymbol = playerSymbol;
        this._playerMatches = playerMatches;
        this._playerWins = playerWins;
        this._playerXP = playerXP;
        this._playerCoinCount =playerCoinCount;
        this._usedSymbols = usedSymbols;
        
    }
    
    public void showPlayerStats(){ // displays the players saved stats to the console. used for the show player stats menu option
        System.out.println("Name:" + getPlayerName() + "\n GamesPlayed: " + getPlayerMatches() + "\n  Player Wins:" + getPlayerWins() + "\n Player XP: " + getPlayerXP() + "\n Coin Count:" + getCurrentCoinAmount());
    
    }
    public boolean writePlayerSaveData(Player currentPlayer){ // writes the players data to a save txt file at the end of the game [when all users quit].
        try {
            String fileName = currentPlayer.getPlayerName() + ".txt";  // all save data goes to a file in the format of yourName.txt -> eg oliver.txt
            FileWriter playerSaveWriter = new FileWriter(fileName); // gets a filewriter
            ///Each stat below is written to a new line for the file reader.
            /// Line 0: Players matches played
            /// Line 1: Players wins
            /// Line 2: Players XP
            /// Line 3: Players coin amount
            /// Line 4: Players symbol
            /// Line 5 onwards: Earned cosmetics.
            /// 
            /// All save items write a line to seperate the items for the reader.
            //  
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
            for (String item : currentPlayer.getPlayerInventory()){ // loops through each item in their inventory and saves it.
                playerSaveWriter.write(item);
                playerSaveWriter.write(System.lineSeparator());
            }
            playerSaveWriter.close(); // close the writer 
            return true;
        }
        catch (Exception error){ // return false and catch any errors
            System.out.println("Sorry an unexpected error occured whilst writing the save file: " + error);
            return false;
        }

    }

    public boolean loadPlayerSaveData(Player currentPlayer, Scanner inputScanner){ // responible for loading data from save files.
        // All data is read in the format as described above (writePlayerSaveData sub), with each metric on a line
        try {
            System.out.println("Please enter the name of the player you wish to load:"); // asks for the bame of the player
            String fileSaveLocation = inputScanner.nextLine();
            currentPlayer.setPlayerName(fileSaveLocation); // a players name is found in the file location.
            fileSaveLocation = fileSaveLocation + ".txt"; // the player save location is playerName.txt
        

            File myFile = new File(fileSaveLocation); 
            int currentLineCount = 0;
            try (Scanner myFileReader = new Scanner(myFile)) { // attempts to read the file with a try catch for errors.
                while (myFileReader.hasNextLine()) { // while each file has another line... keep reading.
                    String data = myFileReader.nextLine(); // the "data" is the contents of the current line.
                    
                    if (currentLineCount == 0){ // depening on the current line, save the data to a different area,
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
                        /// Get a players symbol from the save file and check it confines with the requirements ie 1 char long and no []
                        /// also check no other player is using it in this match.
                        String symbolFound = data;
                        if (symbolFound.length() == 1 && !_usedSymbols.contains(symbolFound)) { 
                            currentPlayer.setPlayerSymbol(symbolFound);
                            _usedSymbols.add(symbolFound);
                        }
                        else {
                            String symbolEntered = "";
                            do { // if a players symbol is in use in this game, ask them for another.
                                System.out.println("The symbol in the save file is invalid or has already been used, please enter a new symbol to use for this player: ");
                                symbolEntered = inputScanner.nextLine();
                            } while (symbolEntered.length() != 1 || _usedSymbols.contains(symbolEntered)); // checks the new symbol fits the requirements and is not in use.
                            currentPlayer.setPlayerSymbol(symbolEntered);
                            _usedSymbols.add(symbolEntered);
                        }
                    }
                    else if (currentLineCount >= 5) { // lines 5 onwards add the inventory item.
                        currentPlayer.addToPlayerInventory(data);
                        
                    }
                    currentLineCount++; // increment line count after each loop for the file reader.
                }
                System.out.println("Success " + currentPlayer.getPlayerName() + "', your save data has been loaded into the game successfully.");
                return true;
                
            }

            catch (Exception e){ // exception for file errors
                System.out.println("An error occured whilst reading players's save file data:" + e);
                return false;
            }
        }
        catch (Exception e){ // exceptions for invalid file names/players
            System.out.println("That is not a valid file location or player with a local save file - please try again....");
            return false;
        }

    }

    public boolean hasSufficientCoins(int coins){ // checks a player has enough coins to complete a transaction
        if (this._playerCoinCount >= coins){ // if a player has enough coins, debit them
            _playerCoinCount = _playerCoinCount - coins;
            return true;
        }
        else { // else output an error
            System.out.println("Sorry, you do not have enough coins to purchase this item. You currently have " + this._playerCoinCount + " coins, and" +coins + " are required to complete this transaction."); 
            return false;   
        }
    }

        
        

}

