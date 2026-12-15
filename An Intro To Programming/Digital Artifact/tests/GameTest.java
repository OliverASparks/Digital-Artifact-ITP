import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class GameTest {
    
    private Player[] testPlayers(){
        Player player1 = new Player();
        player1.setPlayerName("Oliver");
        player1.setPlayerSymbol("x");
        Player player2 = new Player();
        player2.setPlayerName("Oliver");
        player2.setPlayerSymbol("o");

        return new Player[]{player1,player2};
    }

    private Game createGame(){
        String playerMoves = "0\n0\n" + "0\n0\n" +  "0\n1\n" +  "0\n2\n" +  "1\n0\n" +  "1\n1\n" +  "1\n2\n" +  "2\n0\n" +  "2\n1\n" +  "2\n0\n2" ;
        Scanner inputScanner = new Scanner(playerMoves);
        return new Game(inputScanner, testPlayers());
    }

    @Test
    public void testInvalidRow() { //Test Placing a row in an invalid place - eg 5,0
        System.out.println("Testing test 10: placing an invalid move");
    
        Game game = createGame();
        assertFalse(game.checkIfMoveIsAllowed(5, 0));

    }

     @Test
    public void testValidRow() { //Test Placing a row in an valid place - eg 1,2
        System.out.println("Testing test 11 placing a valid move");
    
        Game game = createGame();
        assertTrue(game.checkIfMoveIsAllowed(2, 1));

    }

    @Test
    public void testInvalidCol() { //Test Placing a row in an invalid place - eg 0,5
        System.out.println("Testing test 12: placing an invalid move");
    
        Game game = createGame();
        assertFalse(game.checkIfMoveIsAllowed(0, 5));

    }

     @Test
    public void testValidCol() { //Test Placing a row in an valid place - eg 2,1
        System.out.println("Testing test 13 placing a valid move");
    
        Game game = createGame();
        assertTrue(game.checkIfMoveIsAllowed(1, 2));

    }

    @Test
    public void checkIfSquareIsFree() {
        System.out.println("TC-14 -> checking if a square is free...");
        Game game = createGame();
        game.initiliseGameGrid();
        assertTrue(game.checkIfMoveIsAllowed(1, 1));
    }

    @Test
    public void checkIfMoveIsBlocked() {
        System.out.println("TC-15 -> Checking you cannot play in a taken square");
        Game game = createGame();
        game.initiliseGameGrid();
        game.gameGrid[1][1] = " x ";
        assertFalse(game.checkIfMoveIsAllowed(1,1));

    }

    @Test //check if you can complete a turn in the game
    public void testCompletingTurn() {
        System.out.println(" Testing TC-16 -> Checking compleing a turn");

        Game game = createGame();
        game.changeTurn();
        assertEquals(1, game.getCurrentPlayerIndex());
        
    

    }

    @Test // check if the game allows vertical wins
    public void checkVerticalWinning() {
        System.out.println(" Testing TC-17 -> Checking vertical winning");

        Game game = createGame();
        game.gameGrid[0][2] = " x ";
        game.gameGrid[1][2] = " x ";
        game.gameGrid[2][2] = " x ";
        assertTrue(game.checkForWin());
    }

    @Test // check if the game allows horizontal wins
    public void checkHorizontalWinning() {
        System.out.println(" Testing TC-18 -> Checking horizontal winning");

        Game game = createGame();
        game.gameGrid[2][0] = " x ";
        game.gameGrid[2][1] = " x ";
        game.gameGrid[2][2] = " x ";
        assertTrue(game.checkForWin());
    }

    @Test // check if the game allows diagonal wins
    public void checkDiagnoalWinning() {
        System.out.println(" Testing TC-19 -> Checking diagonal winning");

        Game game = createGame();
        game.gameGrid[0][0] = " x ";
        game.gameGrid[1][1] = " x ";
        game.gameGrid[2][2] = " x ";
        assertTrue(game.checkForWin());
    }

    @Test // check if the winning ceromony wins at the end of the game
    public void checkWinner() {
        System.out.println(" Testing TC-20 -> check end of game display status");

        Game game = createGame();
        game.gameGrid[0][0] = " x ";
        game.gameGrid[1][1] = " x ";
        game.gameGrid[2][2] = " x ";
        game.checkForWin();
        assertNotEquals("in_progress", game.getGameStatus());
    }
}