import java.security.PEMRecord;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PlayerTest {
    @Test
    public void testAddPlayerCoins() {
        System.out.println("TEST TC-029: ADDING PLAYER COINS");
        Player player = new Player();
        int result = player.addPlayerCoins(10);
        assertEquals(10, result);
    }

   
}