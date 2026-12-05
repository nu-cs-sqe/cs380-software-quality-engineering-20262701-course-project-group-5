package catan.game_table.domain.player;

import catan.game_table.domain.Color;
import catan.game_table.domain.award.Award;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class GamePlayerTests {

    // since this is a records class, easy mock throws a hissy fit if it is mocked
    // so just have a garbage one
    static PlayerData playerData = new PlayerData(Color.BLUE, "Blue");

    @ParameterizedTest
    @CsvSource({"1,1", "2,2", "0, 0"})
    public void GamePlayer_addVictoryPoints_tests(int delta, int after) {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        player.addVictoryPoints(delta);

        assertEquals(after, player.getVictoryPoints());
    }

    @Test 
    public void GamePlayer_addVictoryPoints_negative_throws_exception() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        assertThrows(IllegalArgumentException.class, () -> player.addVictoryPoints(-1));
    }

    @ParameterizedTest
    @CsvSource({"5,1,4", "2,2,0", "0,0,0"})
    public void GamePlayer_removeVictoryPoints_tests(int initial, int delta, int after) {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        player.addVictoryPoints(initial);


        player.removeVictoryPoints(delta);
        
        assertEquals(after, player.getVictoryPoints());
    }

    @Test 
    public void GamePlayer_removeVictoryPoints_negative_throws_exception() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        assertThrows(IllegalArgumentException.class, () -> player.removeVictoryPoints(-1));
    }

    @Test
    public void GamePlayer_removeVictoryPoints_exceeding_current_throws_exception() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        int initial_points = player.getVictoryPoints();

        assertThrows(IllegalArgumentException.class, () -> player.removeVictoryPoints(initial_points + 1));
    }

    @Test
    public void GamePlayer_addAward() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        // make sure it is emty at first
        List<Award> initial_awards = player.getAwards();
        assertEquals(0, initial_awards.size());

        Award award1 = EasyMock.createMock(Award.class);

        player.addAward(award1);

        List<Award> awards = player.getAwards();

        assertEquals(1, awards.size());
        assertTrue(awards.contains(award1));
    }

    @Test
    public void GamePlayer_addAward_twice() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        // make sure it is emty at first
        List<Award> initial_awards = player.getAwards();
        assertEquals(0, initial_awards.size());

        Award award1 = EasyMock.createMock(Award.class);
        Award award2 = EasyMock.createMock(Award.class);

        player.addAward(award1);
        player.addAward(award2);

        List<Award> awards = player.getAwards();

        assertEquals(2, awards.size());
        assertTrue(awards.contains(award1));
        assertTrue(awards.contains(award2));
    }

    @Test 
    public void GamePlayer_removeAward_RemoveOne_From_List_With_One_Award() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        Award award1 = EasyMock.createMock(Award.class);

        player.addAward(award1);
        player.removeAward(award1);

        List<Award> awards = player.getAwards();

        assertEquals(0, awards.size());
    }

    @Test 
    public void GamePlayer_removeAward_RemoveOne_From_List_With_Two_Awards() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        Award award1 = EasyMock.createMock(Award.class);
        Award award2 = EasyMock.createMock(Award.class);

        player.addAward(award1);
        player.addAward(award2);

        player.removeAward(award1);

        List<Award> awards = player.getAwards();

        assertEquals(1, awards.size());
        assertFalse(awards.contains(award1));
        assertTrue(awards.contains(award2));
    }

    @Test 
    public void GamePlayer_removeAward_RemoveFromEmptyList_ThrowsException() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        Award award1 = EasyMock.createMock(Award.class);

        assertThrows(NoSuchElementException.class, () -> player.removeAward(award1));
    }

    @Test 
    public void GamePlayer_removeAward_RemoveOne_From_List_With_Different_Awards_ThrowsException() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        Award award1 = EasyMock.createMock(Award.class);
        Award award2 = EasyMock.createMock(Award.class);

        // make sure it is emty at first
        List<Award> initial_awards = player.getAwards();
        assertEquals(0, initial_awards.size());

        player.addAward(award2);

        assertThrows(NoSuchElementException.class, () -> player.removeAward(award1));
    }

    // the following two tests are just so the pitest test coverage gets to 100%
    // there isn't really a point to testing the logic of the getters since they are just returning the values of the fields

    @Test 
    public void GamePlayer_getInventory() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        assertEquals(inventory, player.getInventory());
    }

    @Test
    public void GamePlayer_getPlayerData() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        assertEquals(playerData.name(), player.getPlayerData().name());
        assertEquals(playerData.color(), player.getPlayerData().color());
    }
}
