import java.util.Scanner;
public class Player {
    /// initilise player OOP Properties
    private String playerSymbol;
    private int playerMatches;
    private int playerWins;
    private int playerXP;
    private int playerCoinCount;
    ///

    ///
    public static void main(String[] args) {
        
        
   
   
       Scanner inputScanner = new Scanner(System.in); // creates a new scanner
        System.out.println("Hello and welcome to the noughts and crosses game. Let's customise your experience here");
        System.out.println("--------------------------------------------------------------");
        Boolean isOnboardingModeValid = false;
        while (isOnboardingModeValid == false) {
        System.out.println("Would you like to " + "\n" + " 1) load a player profile " + "\n" + "2) create a new player");
        String onboardMode = inputScanner.nextLine();

        if (onboardMode == 1) {
            OnboardNewPlayer();
        }
        else if (onboardMode == 2) {
            LoadPlayer();

        }
        
        }
    }
    private  OnboardNewPlayer() {
        System.out.println("Hello New Player: What is your name? "); // asks user for first na,e
        String PlayerName = inputScanner.nextLine();
        do {
            System.out.println("Welcome " + PlayerName + ", what symbol would you like to play as ? "); // asks user for surname
        String Symbol = inputScanner.nextLine();
        } while (symbol != playerSymbol);
        
        
        
        System.out.println("Thank you! We have succesfully onboarded you to the game, " + PlayerName);  // summary msg
    }
    private LoadPlayer {
        
    }

    public String getPlayerSymbol() { // returns the player seleted symbol
        return playerSymbol;
    }

    public String getPlayerMatches() { // returns the player matches played count
        return playerMatches;
    }
    public String getPlayerWins() { // returns the players win count
        return playerWins;
    }
    public String getPlayerXP() { // returns the players XP
        return playerXP;
    }
    public Player(String playerSymbol, int playerMatches, int playerWins, int playerXP, int playerCoinCount ) { //initilise player constructor, via private vars at top
        this.playerSymbol = playerSymbol;
        this.playerMatches = playerMatches;
        this.playerWins = playerWins;
        this.playerXP = playerXP;
        this.playerCoinCount =playerCoinCount;
    }

}