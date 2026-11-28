
package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameTest {

    Game game = new Game();

    Player player1 = new Player(1, "Alex", 100);
    Player player2 = new Player(2, "Max", 150);
    Player player3 = new Player(3, "Ivan", 100);

    @BeforeEach
    public void setUp() {
        game.register(player1);
        game.register(player2);
        game.register(player3);
    }

    @Test
    public void shouldFirstPlayerWin() {
        int expected = 1;
        int actual = game.round("Max", "Alex");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSecondPlayerWin() {
        int expected = 2;
        int actual = game.round("Alex", "Max");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldBeDraw() {
        int expected = 0;
        int actual = game.round("Alex", "Ivan");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionIfFirstPlayerNotRegistered() {
        Assertions.assertThrows(
                NotRegisteredException.class,
                () -> game.round("Petr", "Alex")
        );
    }

    @Test
    public void shouldThrowExceptionIfSecondPlayerNotRegistered() {
        Assertions.assertThrows(
                NotRegisteredException.class,
                () -> game.round("Alex", "Petr")
        );
    }

    @Test
    public void shouldThrowExceptionIfBothPlayersNotRegistered() {
        Assertions.assertThrows(
                NotRegisteredException.class,
                () -> game.round("Petr", "Oleg")
        );
    }

    @Test
    public void shouldThrowExceptionIfNoPlayersRegistered() {
        Game emptyGame = new Game();

        Assertions.assertThrows(
                NotRegisteredException.class,
                () -> emptyGame.round("Alex", "Max")
        );
    }
}