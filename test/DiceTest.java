// File: test/DiceTest.java
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DiceTest {
    @Test
    public void testRoll() {
        for (int i = 0; i < 1000; i++) {
            int roll = Dice.roll();
            assertTrue(roll >= 1 && roll <= 6);
        }
    }
}