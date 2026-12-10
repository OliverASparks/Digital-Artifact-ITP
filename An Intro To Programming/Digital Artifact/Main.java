import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    private ArrayList<Game> _gameArray = new ArrayList<>();
    private int _gameIndex =0;
    private Player[] players;

    public static void main(String[] args) {
       Scanner inputScanner = new Scanner(System.in);
       Main menu = new Main();
       menu.addGame(inputScanner);
       System.out.println("Game Complete. Returning to the main menu.....");
       menu.Menu(inputScanner);

    }
     public void displayGameMenu(){
        System.out.println("Welcome to the game players!");
    }

    public boolean addGame(Scanner inputScanner){
        Game game = new Game(inputScanner , players);
        _gameArray.add(game);
        players= game.getPlayerArray();
        return true;
    }
    public boolean destroyGame(Game game){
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
            System.out.println("Welcome to the digital artifact: noughts and crosses. Please choose a option" + "\n" + "1) Start a new game" + "\n" + "2) Enter the shop" + "\n" + "3) View Statistics" + "\n" + "9) Quit Application");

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
                Shop();
            }
            else if (menuInput == 3) {
                viewStatistics();
            }
            else if (menuInput == 9) {
                System.out.println("The application will now exit. Thank you for playing!");
                for (Player thisPlayer : players){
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
        for (Player thisPlayer : players){
            System.out.println("--------------" + thisPlayer.getPlayerName() + "--------------");
            System.out.println("Player Name: " + thisPlayer.getPlayerName() + "\n" + "Player Symbol: " + thisPlayer.getPlayerSymbol() + "\n" + "Player Wins: " + thisPlayer.getPlayerWins() + "\n" + "Player Matches Played: " + thisPlayer.getPlayerMatches() + "\n" + "Player XP: " + thisPlayer.getPlayerXP() + "\n" + "Current Coin Amount: " + thisPlayer.getCurrentCoinAmount());
            System.out.println("----------------------------------------------------");
        }
    }

    public void Shop(){
        
    }





    
}
