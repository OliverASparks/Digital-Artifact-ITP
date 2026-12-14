import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {
    @Test
    public void startsWithGameIndexZero() {
        Main main = new Main();
        assertEquals(0, main.getGameIndex());
    }

   
}