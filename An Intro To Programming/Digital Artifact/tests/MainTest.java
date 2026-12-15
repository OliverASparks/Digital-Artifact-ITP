import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class MainTest {
    
    
    private Main createMain(){
        String startingInput =  "1\nOliver\nx\n" + "1\nJon\no\n" + "0\n0\n" +  "0\n1\n" +  "0\n2\n" +  "1\n0\n" +  "1\n1\n" +  "1\n2\n" +  "2\n0\n" +  "2\n1\n" +  "2\n2\n" ;
        Scanner inputScanner = new Scanner(startingInput);
        Main main = new Main();
        main.addGame(inputScanner);
        return main;
    }
    private Player[] getPlayers(Main main){
        Game game = (Game) main.getGameArray().get(0);
        return game.getPlayerArray();
    }

    @Test
    public void testPlayerStats() {
        System.out.println("Testing TC21 -> Viewing Player statistics");
        Main main = createMain();
        assertDoesNotThrow(() -> main.viewStatistics());
    }

    @Test
    public void testPlayerTrophies() {
        System.out.println("Testing TC22 -> Viewing Player trophies");
        Main main = createMain();
        assertDoesNotThrow(() -> main.viewPlayerTrophies());
    }

    @Test
    public void testShopView() {
        System.out.println("Testing TC23 -> Viewing the shop");
        Main main = createMain();
        Scanner inputScanner = new Scanner("Oliver\n");
        assertDoesNotThrow(() -> main.shopTransaction(2,inputScanner));
    }

    @Test
    public void testPlayerShopSelection() {
        System.out.println("Testing TC24 -> Shop Selection");
        Main main = createMain();
        Player[] players = getPlayers(main);
        players[0].setCurrentCoinAmount(100);
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(2, inputScanner);
        assertTrue(testResult);
        assertTrue(players[0].getPlayerInventory().contains("🥉 Bronze Trophy"));
        
    }

    @Test
    public void testInvalidPlayerShopSelection() {
        System.out.println("Testing TC25 -> Invalid Shop Selection");
        Main main = createMain();
        
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(7, inputScanner);
        assertFalse(testResult);
        
    }

    @Test
    public void testShopExit() {
        System.out.println("Testing TC26 -> exiting the shop");
        Main main = createMain();
        
        Scanner inputScanner = new Scanner("0\n");
        assertDoesNotThrow(() -> main.Shop(inputScanner));

        
    }
    @Test
    public void testPlayerShopSelectionInsufficientCoins() {
        System.out.println("Testing TC27 -> Shop Selection - not enough coins to purchase");
        Main main = createMain();
        Player[] players = getPlayers(main);
        players[0].setCurrentCoinAmount(25);
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(4, inputScanner);
        assertFalse(testResult);
        assertEquals(25, players[0].getCurrentCoinAmount());
        
    }
    @Test
    public void testSuccesfulShopTrans() {
        System.out.println("Testing TC28 -> Succesful shop transaction");
        Main main = createMain();
        Player[] players = getPlayers(main);
        players[0].setCurrentCoinAmount(150);
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = main.shopTransaction(2, inputScanner);
        assertTrue(testResult);
        assertEquals(100, players[0].getCurrentCoinAmount());
        assertTrue(players[0].getPlayerInventory().contains("🥉 Bronze Trophy"));

        
    }
    @Test
    public void testCoinsAdded() {
        System.out.println("Testing TC29 -> Adding Coins");
        Main main = createMain();
        Player[] players = getPlayers(main);
        players[0].setCurrentCoinAmount(25);
        players[0].addPlayerCoins(25);
        assertEquals(50, players[0].getCurrentCoinAmount());
    
        
    }


}