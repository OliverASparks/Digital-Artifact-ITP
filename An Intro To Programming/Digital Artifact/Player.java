import java.util.Scanner;
public class Player {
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
        /// ADD IN HERE ERROR DECTECTION - EG ONE SYMBOL, AND PLAYERS CANNOT HAVE THE SAME SYMBOL. 
        System.out.println("Welcome " + PlayerName + ", what symbol would you like to play as ? "); // asks user for surname
        String Symbol = inputScanner.nextLine();
        
        
        System.out.println("Thank you! We have succesfully onboarded you to the game, " + PlayerName);  // summary msg
    }
    private LoadPlayer {
        
    }
    

}