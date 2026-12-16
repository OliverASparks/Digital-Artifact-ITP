import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlayerTest {

    @Test
    public void testPlayerOnboarding() {
        System.out.println("Testing TC-002: onboarding a new player");
        Player player = new Player();
        Scanner inputScanner = new Scanner("1\nOliver\nx\n");
        player.onboard(inputScanner);
        assertEquals("Oliver", player.getPlayerName());
        assertEquals("x", player.getPlayerSymbol());
    }
    @Test
    public void testPlayerNameBlocking() {
        System.out.println("Testing TC-003: Player Name Blocking");
        Player player = new Player();
        Scanner inputScanner = new Scanner("1\n" + "\n" + "Oliver [VIP]\n" + "Oliver\n" + "x\n");
        player.onboard(inputScanner);
        assertNotEquals("", player.getPlayerName());
        assertNotEquals("Oliver [VIP]", player.getPlayerName());
        assertEquals("Oliver", player.getPlayerName());
        
    }
    @Test
    public void testValidPlayerSymbol() { // test players can add symbols to the game
        System.out.println("Testing TC-004: Player Symbol Blocking");
        Player player = new Player();
        Scanner inputScanner = new Scanner("1\nOliver\nx\n");
        player.onboard(inputScanner);
        assertEquals("x", player.getPlayerSymbol());
    }
    @Test
    public void testInvalidPlayerSymbol() { // test players cannot enter symbols longer than 1 char
        System.out.println("Testing TC-005: Invalid Player Symbol Blocking");
        Player player = new Player();
        Scanner inputScanner = new Scanner("1\nOliver\nhello world\nx\n");
        player.onboard(inputScanner);
        assertNotEquals("hello world", player.getPlayerSymbol());
        assertEquals("x", player.getPlayerSymbol());
    }
    @Test
    public void testDuplicatePlayerSymbols(){ // test players cannot use the same symbol
        System.out.println("Testing TC-006: Duplicate player symbol blocks");
        List <String> playerUsedSymbols = new ArrayList<>();
        playerUsedSymbols.add("x");
        Player player = new Player(null,0,0,0,0, playerUsedSymbols);
        Scanner inputScanner = new Scanner("1\nOliver\nx\no\n");
        player.onboard(inputScanner);
        assertEquals("o", player.getPlayerSymbol());
    }
    @Test
    public void testLoadPlayerSaveData() throws Exception{
        System.out.println("Testing TC-007: Load Player Save Data");
        String playerName = "Oliver";
        Path fileSavePath = Path.of(playerName + ".txt");

        Files.writeString(fileSavePath, "12\n" + "2\n" + " 450\n" + "60 \n" + "x\n" + "☕ Cup Of Tea \n");
        Player player = new Player();
        Scanner inputScanner = new Scanner("Oliver\n");
        boolean testResult = player.loadPlayerSaveData(player, inputScanner);
        assertTrue(testResult);
        assertEquals("x", player.getPlayerSymbol());
        assertEquals(450, player.getPlayerXP());

        Files.deleteIfExists(fileSavePath);
    }
   @Test
   public void testPlayerSymbolAlreadyUsed() { 
        System.out.println("Testing TC-008: Player Symbol Already Used");
        List <String> playerUsedSymbols = new ArrayList<>();
        playerUsedSymbols.add("x");
        Player player = new Player(null,0,0,0,0, playerUsedSymbols);
        Scanner inputScanner = new Scanner("1\nOliver\nx\no\n");
        player.onboard(inputScanner);
        assertEquals("o", player.getPlayerSymbol());
    }

   
}