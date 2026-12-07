import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    private ArrayList<Game> _gameArray = new ArrayList<>();
    private int _gameIndex =0;

    public static void main(String[] args) {
       Main menu = new Main();
        menu.addGame();
        System.out.println("Game Complete. Returning to the main menu.....");
        menu.Menu();

    }
     public void displayGameMenu(){
        System.out.println("Welcome to the game players!");
    }

    public boolean addGame(){
        _gameArray.add(new Game());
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

    public void Menu(){
        try {
            System.out.println("Welcome to the digital artifact: noughts and crosses. Please choose a option" + "\n" + "1) Start a new game" + "\n" + "2) Enter the shop" + "\n" + "3) View Statistics" + "\n" + "9) Quit Application");
            Scanner inputScanner = new Scanner(System.in);
            int menuInput = inputScanner.nextInt();
            if (menuInput == 1) {
                addGame();
            }
            else if (menuInput == 2) {
                Shop();
            }
            else if (menuInput == 3) {
                Shop();
            }
            else {
                System.out.println("The application will now exit. Thank you for playing!");
                System.exit(0);
            }
        }
        catch (Exception e) {
            System.out.println("Invalid input, the application will now exit. Thank you for playing!");
            System.exit(0);
        }
    }

    public void Shop(){
        
    }





    
}
