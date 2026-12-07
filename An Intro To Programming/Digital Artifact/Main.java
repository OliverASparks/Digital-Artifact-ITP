import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    private ArrayList<Game> _gameArray = new ArrayList<>();
    private int _gameIndex =0;

    public static void main(String[] args) {
       Main menu = new Main();
        menu.addGame();
        menu.askForNextGame();

    }
     public void displayGameMenu(){
        System.out.println("Welcome to the game players!");
    }

    public boolean addGame(){
        _gameArray.add(new Game());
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

    public void askForNextGame(){
        try {
            System.out.println("Would you like to start a new game? please enter 1 to start a new game, or 2 to return to the menu or 3 to quit the application");
            Scanner inputScanner = new Scanner(System.in);
            int menuInput = inputScanner.nextInt();
            if (menuInput == 1) {
                addGame();
            }
            else if (menuInput == 2) {
                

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





    
}
