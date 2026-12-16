import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    private ArrayList<Game> _gameArray = new ArrayList<>();
    private int _gameIndex =0;
    private Player[] players;

    public static void main(String[] args) { //the main method that controls the game
       Scanner inputScanner = new Scanner(System.in); //gets a scanner, that is used through the game, that can be used for inputs
       Main menu = new Main();
       menu.addGame(inputScanner); // creates a game
       System.out.println("Game Complete. Returning to the main menu.....");
       menu.Menu(inputScanner); // loops back round to ask the user what they want to do: ie visit the shop, view inventory, play another game or quit

    }

    public boolean addGame(Scanner inputScanner){ // creates a new game with players in
        Game game = new Game(inputScanner , players); // creates a new game
        _gameArray.add(game); // adds the game to the array
        players= game.getPlayerArray(); // gets the game's players if known
        return true;
    }
    public boolean destroyGame(Game game){ // removes a game from the game array
        _gameArray.remove(game);
        return true;
    }
    public int getGameIndex(){ // returns the index of the game we are playing in the game array
        return _gameIndex;
    }

    public boolean incrementGameIndex(){ // increases the game index. Done when a new game is created
        _gameIndex++;
        return true;
    }
    public int setGameIndex(int index){ // allows a player to manually set the game number
        _gameIndex = index;
        return _gameIndex;
    }
    public ArrayList getGameArray(){ // returns a list of games played in the programme
        return _gameArray;
    }

    public void Menu(Scanner inputScanner){ // the main menu of the game, allowing a player to choose what they want to do
        while (true) {
            System.out.println("Welcome to the digital artifact: noughts and crosses. Please choose a option" + "\n" + "1) Start a new game" + "\n" + "2) Enter the shop" + "\n" + "3) View Statistics" + "\n" + "4) View Player Trophies" + "\n" + "9) Quit Application");
            // the above prints the options avalible to the user.
            int menuInput;
            try {
                menuInput = inputScanner.nextInt(); // attempts to get the users input, with a try catch incase they enter a incorrect value
                inputScanner.nextLine();
            }
            catch (java.util.InputMismatchException e) { // catch an errenous input - ie not a string
                inputScanner.nextLine();
                System.out.println("Please enter a number from the menu."); 
                continue;
            }
            // an if condition that acts depending on the input entered.
            if (menuInput == 1) {
                addGame(inputScanner); // creates a new game
            }
            else if (menuInput == 2) {
                Shop(inputScanner); // displays the shop and allows users to buy from the shop
            }
            else if (menuInput == 3) {
                viewStatistics(); // display a users statsitics - ie games won
            }
            else if (menuInput == 4) { // display a players earned and purchased trophies.
                viewPlayerTrophies();
            }
            else if (menuInput == 9) { // stops the programme
                System.out.println("The application will now exit. Thank you for playing!");
                for (Player thisPlayer : players){
                    thisPlayer.writePlayerSaveData(thisPlayer);
                }
                return;
            }
            else {
                System.out.println("That is not a valid menu option."); // if a number is entered that is NOT valid, an error is displayed
            }
        }
    }

    public void viewStatistics(){ // writes a players stats to a console. If a player has saved stats, they will be taken into account.
        System.out.println("VIEWING PLAYER STATISTICS");
        for (Player thisPlayer : players){ // loop through each player in the game to get their stats
            System.out.println("--------------" + thisPlayer.getPlayerName() + "--------------");
            System.out.println("Player Name: " + thisPlayer.getPlayerName() + "\n" + "Player Symbol: " + thisPlayer.getPlayerSymbol() + "\n" + "Player Wins: " + thisPlayer.getPlayerWins() + "\n" + "Player Matches Played: " + thisPlayer.getPlayerMatches() + "\n" + "Player XP: " + thisPlayer.getPlayerXP() + "\n" + "Current Coin Amount: " + thisPlayer.getCurrentCoinAmount());
            System.out.println("----------------------------------------------------");
        }
    }
    public void viewPlayerTrophies(){// writes all the players earned trophies to the console. If a player loads their saved stats, these will also be displayed.
        System.out.println("VIEWING PLAYER TROPHIES");
        for (Player thisPlayer : players){
            System.out.println("--------------" + thisPlayer.getPlayerName() + "--------------");
            for (String trophy : thisPlayer.getPlayerInventory()){ // for each trophy in their inventory, write them to the console
                System.out.println(trophy);
            }
            System.out.println("----------------------------------------------------");
        }
    }
    public void Shop(Scanner inputScanner){ // displays the shop and allows players to buy things...

        // displays all shop items, split by category
        System.out.println("Welcome to the shop. Please enter the number of the item you wish to buy/equip. Enter 0 to exit the shop.");
        System.out.println("------------------------------------NAME TAGS--------------------------------");
        System.out.println("1) 'VIP Name Tag' - 100 coins"); // adds a clan tag to their name eg oliver -> oliver [VIP]
        System.out.println("------------------------------------Trophy Collectables--------------------------------");
        System.out.println("2) 'Bronze Trophy' - 50 coins" + "\n" + "3) 'Silver Trophy' - 100 coins" + "\n" + "4) 'Gold Trophy' - 150 coins"); //adds a trophy to their inventory, to display.
        System.out.println("------------------------------------------------------------------------------------");
        System.out.println("Please enter the number of the item you wish to buy/equip. Enter 0 to exit the shop."); // asks a user what they want to buy from the shop.
        try {
            int shopChoice = inputScanner.nextInt();
            if (shopChoice == 0) {

            } 
            else {//if a user enters a valid shop item, their transacton is processed. We check if they own it already or if they have sufficient coins.
            shopTransaction(shopChoice, inputScanner);
            }
        
        } 
        catch (Exception e) {
            System.out.println("Sorry an unexpected error occured whilst processing your shop transaction: " + e);
        }
    }
    public boolean shopTransaction(int shopChoice, Scanner inputScanner){
        boolean isTransSuccessful = false;
        boolean isPlayerCorrect = false;
        while (isPlayerCorrect == false) {
            System.out.println("Please enter the name of the player of whom wishes to buy this item"); // ask who wishes to make the purchase.
            String playerName = inputScanner.nextLine();
            for (Player thisPlayer : players){
                if (thisPlayer.getPlayerName().equals(playerName)){ // loop through each players name, and continue if a player with that name is found.
                    isPlayerCorrect = true;
                    switch (shopChoice) { // use a switch statement to select case for the selected shop item
                        case 1:
                            if (thisPlayer.hasSufficientCoins(100)){ // checks a player has the required coins
                                thisPlayer.setPlayerName(thisPlayer.getPlayerName() + " [VIP]");  // adds the clan tag to thier name.
                            }
                            isTransSuccessful = true;
                            break;
                        case 2:
                            if (thisPlayer.hasSufficientCoins(50)){
                                thisPlayer.addToPlayerInventory("🥉 Bronze Trophy"); // adds the item to their inventory.
                                isTransSuccessful = true;
                            }
                            break;
                        case 3:
                            if (thisPlayer.hasSufficientCoins(100)) {
                                thisPlayer.addToPlayerInventory("🥈 Silver Trophy");
                                isTransSuccessful = true;
                            }
                            break;
                        case 4:
                            if (thisPlayer.hasSufficientCoins(150)){
                                thisPlayer.addToPlayerInventory("🥇 Gold Trophy");
                                isTransSuccessful = true;
                            }
                            
                        

                    }
                    
                }
            }
        }
    return isTransSuccessful;
    }




    
}
