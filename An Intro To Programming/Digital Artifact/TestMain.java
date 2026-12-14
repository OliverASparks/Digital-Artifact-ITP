import java.util.ArrayList;
import java.util.Scanner;
public class TestMain {
    private ArrayList<TestGame> _gameArray = new ArrayList<>();
    private int _gameIndex =0;
    private TestPlayer[] players;

    public static void main(String[] args) {
       Scanner inputScanner = new Scanner(System.in);
       TestMain menu = new TestMain();
       menu.addGame(inputScanner);
       System.out.println("Game Complete. Returning to the main menu.....");
       menu.Menu(inputScanner);

    }

    public boolean addGame(Scanner inputScanner){
        TestGame game = new TestGame(inputScanner , players);
        _gameArray.add(game);
        players= game.getPlayerArray();
        return true;
    }
    public boolean destroyGame(TestGame game){
        _gameArray.remove(game);
        return true;
    }
    public int getGameIndex(){
        return _gameIndex;
    }

    public boolean incrementGameIndex(){
        _gameIndex++;
        return true;
    }
    public int setGameIndex(int index){
        _gameIndex = index;
        return _gameIndex;
    }
    public ArrayList getGameArray(){
        return _gameArray;
    }

    public void Menu(Scanner inputScanner){
        while (true) {
            System.out.println("Welcome to the digital artifact: noughts and crosses. Please choose a option" + "\n" + "1) Start a new game" + "\n" + "2) Enter the shop" + "\n" + "3) View Statistics" + "\n" + "4) View Player Trophies" + "\n" + "9) Quit Application");

            int menuInput;
            try {
                menuInput = inputScanner.nextInt();
                inputScanner.nextLine();
            }
            catch (java.util.InputMismatchException e) {
                inputScanner.nextLine();
                System.out.println("Please enter a number from the menu.");
                continue;
            }

            if (menuInput == 1) {
                addGame(inputScanner);
            }
            else if (menuInput == 2) {
                Shop(inputScanner);
            }
            else if (menuInput == 3) {
                viewStatistics();
            }
            else if (menuInput == 4) {
                viewPlayerTrophies();
            }
            else if (menuInput == 9) {
                System.out.println("The application will now exit. Thank you for playing!");
                for (TestPlayer thisPlayer : players){
                    thisPlayer.writePlayerSaveData(thisPlayer);
                }
                return;
            }
            else {
                System.out.println("That is not a valid menu option.");
            }
        }
    }

    public void viewStatistics(){
        System.out.println("VIEWING PLAYER STATISTICS");
        for (TestPlayer thisPlayer : players){
            System.out.println("--------------" + thisPlayer.getPlayerName() + "--------------");
            System.out.println("Player Name: " + thisPlayer.getPlayerName() + "\n" + "Player Symbol: " + thisPlayer.getPlayerSymbol() + "\n" + "Player Wins: " + thisPlayer.getPlayerWins() + "\n" + "Player Matches Played: " + thisPlayer.getPlayerMatches() + "\n" + "Player XP: " + thisPlayer.getPlayerXP() + "\n" + "Current Coin Amount: " + thisPlayer.getCurrentCoinAmount());
            System.out.println("----------------------------------------------------");
        }
    }
    public void viewPlayerTrophies(){
        System.out.println("VIEWING PLAYER TROPHIES");
        for (TestPlayer thisPlayer : players){
            System.out.println("--------------" + thisPlayer.getPlayerName() + "--------------");
            for (String trophy : thisPlayer.getPlayerInventory()){
                System.out.println(trophy);
            }
            System.out.println("----------------------------------------------------");
        }
    }
    public void Shop(Scanner inputScanner){
        System.out.println("Welcome to the shop. Please enter the number of the item you wish to buy/equip. Enter 0 to exit the shop.");
        System.out.println("------------------------------------NAME TAGS--------------------------------");
        System.out.println("1) 'VIP Name Tag' - 100 coins");
        System.out.println("------------------------------------Trophy Collectables--------------------------------");
        System.out.println("2) 'Bronze Trophy' - 50 coins" + "\n" + "3) 'Silver Trophy' - 100 coins" + "\n" + "4) 'Gold Trophy' - 150 coins");
        System.out.println("------------------------------------------------------------------------------------");
        System.out.println("Please enter the number of the item you wish to buy/equip. Enter 0 to exit the shop.");
        try {
            int shopChoice = inputScanner.nextInt();
            shopTransaction(shopChoice, inputScanner);
        
        } 
        catch (Exception e) {
            System.out.println("Sorry an unexpected error occured whilst processing your shop transaction: " + e);
        }
    }
    public void shopTransaction(int shopChoice, Scanner inputScanner){
        boolean isTransSuccessful = false;
        boolean isPlayerCorrect = false;
        while (isPlayerCorrect == false) {
            System.out.println("Please enter the name of the player of whom wishes to buy this item");
            String playerName = inputScanner.nextLine();
            for (TestPlayer thisPlayer : players){
                if (thisPlayer.getPlayerName().equals(playerName)){
                    isPlayerCorrect = true;
                    switch (shopChoice) {
                        case 1:
                            if (thisPlayer.hasSufficientCoins(100)){
                                thisPlayer.setPlayerName(thisPlayer.getPlayerName() + " [VIP]");
                            }
                            break;
                        case 2:
                            if (thisPlayer.hasSufficientCoins(50)){
                                thisPlayer.addToPlayerInventory("🥉 Bronze Trophy");
                            }
                            break;
                        case 3:
                            if (thisPlayer.hasSufficientCoins(100))
                                thisPlayer.addToPlayerInventory("🥈 Silver Trophy");
                            break;
                        case 4:
                            if (thisPlayer.hasSufficientCoins(150))
                                thisPlayer.addToPlayerInventory("🥇 Gold Trophy");
                                              
                    }
                }
            }
        }
    
    }




    
}
