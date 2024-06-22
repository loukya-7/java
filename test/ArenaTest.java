// File: test/ArenaTest.java
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArenaTest {
    private Arena arena;
    private Player player1;
    private Player player2;

    @BeforeEach
    public void setUp() {
        player1 = new Player("Player1", 50, 5, 10);
        player2 = new Player("Player2", 100, 10, 5);
        arena = new Arena(player1, player2);
    }

    @Test
    public void testArenaCreation() {
        assertNotNull(arena);
    }

    @Test
    public void testStartFight() {
        arena.startFight();
        assertFalse(player1.isAlive() && player2.isAlive());
    }
}