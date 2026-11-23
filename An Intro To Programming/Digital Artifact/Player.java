import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class Player {
    /// initilise player OOP Properties
    
    private int playerMatches;
    private String playerSymbol;
    private String playerName;
    private int playerWins;
    private int playerXP;
    private int playerCoinCount;

    ///
    public static void main(String[] args) {
        
        
   
   
       Scanner inputScanner = new Scanner(System.in); // creates a new scanner
        System.out.println("Hello and welcome to the noughts and crosses game. Let's customise your experience here");
        System.out.println("--------------------------------------------------------------");
        Boolean isOnboardingModeValid = false;
        while (isOnboardingModeValid == false) {
        System.out.println("Would you like to " + "\n" + " 1) load a player profile " + "\n" + "2) create a new player");
        String onboardMode = inputScanner.nextLine();

        if (onboardMode.equals(1) ) {
            OnboardNewPlayer();
        }
        else if (onboardMode.equals(2)) {
            LoadPlayer();

        }
        
        }
    }
    ///
    
    private static void OnboardNewPlayer() {
        
        Scanner inputScanner = new Scanner(System.in); // creates a new scanner
        String Symbol = "";
        System.out.println("Hello New Player: What is your name? "); // asks user for first na,e
        String PlayerName = inputScanner.nextLine();
        do {
            System.out.println("Welcome " + PlayerName + ", what symbol would you like to play as ? "); // asks user for surname
            inputtedSymbol = inputScanner.nextLine();
            this.playerSymbol = inputtedSymbol;
        } while (checkIfSymbolAllowed(inputtedSymbol) != true)
        
        
        
        System.out.println("Thank you! We have succesfully onboarded you to the game, " + PlayerName);  // summary msg
    }
    private static void LoadPlayer() {
        System.out.println("Please enter the path of the file where your save point is located");
        
    }

    public String getPlayerSymbol() { // returns the player seleted symbol
        return this.playerSymbol;
    }

    public int getPlayerMatches() { // returns the player matches played count
        return this.playerMatches;
    }
    public int getPlayerWins() { // returns the players win count
        return this.playerWins;
    }

    public String getPlayerName() { // returns the players win count
        return this.playerName;
    }
    public int getPlayerXP() { // returns the players XP
        return this.playerXP;
    }
    public Player(String playerSymbol, int playerMatches, int playerWins, int playerXP, int playerCoinCount ) { //initilise player constructor, via private vars at top
        this.playerSymbol = playerSymbol;
        this.playerMatches = playerMatches;
        this.playerWins = playerWins;
        this.playerXP = playerXP;
        this.playerCoinCount =playerCoinCount;
    }
    public void returnStats() {
        // returns the players stats
        System.out.println("Placeholder");
    }
    public void shop() {
        // loads the shop
        System.out.println("Placeholder");
    }

    public boolean checkIfSymbolAllowed(String symbol, Player playerArray[]) {
        boolean isSymbolAllowed = true;
        for (Player thisplayer : playerArray)
            if (thisplayer.playerSymbol == symbol) {
                isSymbolAllowed = false;
            }
        return isSymbolAllowed;

    }

    public boolean writePlayerSaveData(Player Currentplayer){
        try {
            String fileName = Currentplayer.getPlayerName() + ".txt"; 
            FileWriter playerSaveWriter = new FileWriter(fileName);
            playerSaveWriter.write(Currentplayer.getPlayerName());
            playerSaveWriter.write(Currentplayer.getPlayerMatches());
            playerSaveWriter.write(Currentplayer.getPlayerWins());
            playerSaveWriter.write(Currentplayer.getPlayerXP());

            playerSaveWriter.close();
        }
    }

}