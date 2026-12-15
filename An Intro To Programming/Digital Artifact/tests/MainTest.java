import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class MainTest {
    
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
        String playerMoves = "0\n0\n" + "0\n0\n" +  "0\n1\n" +  "0\n2\n" +  "1\n0\n" +  "1\n1\n" +  "1\n2\n" +  "2\n0\n" +  "2\n1\n" +  "2\n0\n2"; 
        Scanner inputScanner = new Scanner(playerMoves);
        return new Game(inputScanner, testPlayers());
    }

    @Test
    private testPlayerStats {
        System.out.println("Testing TC21 -> Viewing Player statistics");
        Main main = createMain();
        assertDoesNotThrow(() -> main.viewStatistics);
    }

    @Test
    private testPlayerTrophies {
        System.out.println("Testing TC22 -> Viewing Player trophies");
        Main main = createMain();
        assertDoesNotThrow(() -> main.viewPlayerTrophies);
    }

    @Test
    private testShopView {
        System.out.println("Testing TC23 -> Viewing the shop");
        Main main = createMain();
        Scanner inputScanner = new Scanner("Oliver\n");
        assertDoesNotThrow(() -> main.shopTransaction(2,inputScanner));
    }

    @Test
    private testPlayerShopSelection {
        System.out.println("Testing TC24 -> Shop Selection");
        Main main = createMain();
        Player[] Players = getPlayers(main);
        players[0].setCurrentCoinAmount(100);
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(2, inputScanner);
        assertTrue(testResult);
        assertTrue(players[0].getPlayerInventory().contains("🥉 Bronze Trophy"));
        
    }

    @Test
    private testInvalidPlayerShopSelection {
        System.out.println("Testing TC25 -> Invalid Shop Selection");
        Main main = createMain();
        
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(7, inputScanner);
        assertFalse(testResult);
        
    }

    @Test
    private testShopExit {
        System.out.println("Testing TC26 -> exiting the shop");
        Main main = createMain();
        
        Scanner inputScanner = new Scanner("0\n");
        assertDoesNotThrow(() -> main.Shop(inputScanner));

        
    }

    private testPlayerShopSelectionInsufficientCoins {
        System.out.println("Testing TC27 -> Shop Selection - not enough coins to purchase");
        Main main = createMain();
        Player[] Players = getPlayers(main);
        players[0].setCurrentCoinAmount(25);
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(4, inputScanner);
        assertFalse(testResult);
        assertEquals(25, players[0].getCurrentCoinAmount());
        
    }

    private testSuccesfulShopTrans {
        System.out.println("Testing TC28 -> Succesful shop transaction");
        Main main = createMain();
        Player[] Players = getPlayers(main);
        players[0].setCurrentCoinAmount(150);
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(2, inputScanner);
        assertTrue(testResult);
        assertEquals(100, players[0].getCurrentCoinAmount());
        assertTrue(players[0].getPlayerInventory().contains("🥉 Bronze Trophy"));

        
    }
    private testCoinsAdded() {
        System.out.println("Testing TC29 -> Adding Coins");
        Main main = createMain();
        Player[] Players = getPlayers(main);
        players[0].setCurrentCoinAmount(25);
        players[0].addPlayerCoins(25);
        assertEquals(50, players[0].getCurrentCoinAmount());
    
        
    }


}