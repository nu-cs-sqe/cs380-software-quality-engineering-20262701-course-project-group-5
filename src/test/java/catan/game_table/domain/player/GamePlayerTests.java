package catan.game_table.domain.player;

import catan.game_table.domain.Color;
import catan.game_table.domain.award.Award;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.resource.ResourceStack;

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


    @Test
    public void GamePlayer_getPlayerData() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        assertEquals(playerData.name(), player.getPlayerData().name());
        assertEquals(playerData.color(), player.getPlayerData().color());
    }

    @Test
    public void GamePlayer_hasResources_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        ResourceStack stack = EasyMock.createMock(ResourceStack.class);

        EasyMock.expect(inventory.hasResources(stack)).andReturn(true);
        EasyMock.replay(inventory);

        assertTrue(player.hasResources(stack));

        EasyMock.verify(inventory);
    }

    @Test 
    public void GamePlayer_addResources_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        ResourceStack stack = EasyMock.createMock(ResourceStack.class);

        inventory.addResources(stack);
        EasyMock.expectLastCall();
        EasyMock.replay(inventory);

        player.addResources(stack);

        EasyMock.verify(inventory);
    }

    @Test 
    public void GamePlayer_removeResources_Passthrough(){
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);

        ResourceStack stack = EasyMock.createMock(ResourceStack.class);

        // add it so it doesn't throw an exception
        player.addResources(stack);
        // have to clear the add call, otherwise easymock gets confused
        EasyMock.reset(inventory);

        try {

            inventory.removeResources(stack);
            EasyMock.expectLastCall();
            EasyMock.replay(inventory);

            player.removeResources(stack);

            EasyMock.verify(inventory);
        } catch (Exception e) {
            throw new RuntimeException("Unexpected exception thrown during test: " + e.getMessage());
        }
    }

    @Test 
    public void GamePlayer_addPiece_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        Piece piece = EasyMock.createMock(Piece.class);

        inventory.addPiece(piece);
        EasyMock.expectLastCall();
        EasyMock.replay(inventory);

        player.addPiece(piece);

        EasyMock.verify(inventory);
    }

    @Test
    public void GamePlayer_removePiece_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        Piece piece = EasyMock.createMock(Piece.class);

        // add it so it doesn't throw an exception
        player.addPiece(piece);
        // have to clear the add call, otherwise easymock gets confused
        EasyMock.reset(inventory);

        try {
            inventory.removePiece(piece);
            EasyMock.expectLastCall();
            EasyMock.replay(inventory);

            player.removePiece(piece);

            EasyMock.verify(inventory);
        } catch (Exception e) {
            throw new RuntimeException("Unexpected exception thrown during test: " + e.getMessage());
        }
    }

    @Test 
    public void GamePlayer_hasPiece_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        Piece piece = EasyMock.createMock(Piece.class);

        EasyMock.expect(inventory.hasPiece(piece)).andReturn(true);
        EasyMock.replay(inventory);

        assertTrue(player.hasPiece(piece));

        EasyMock.verify(inventory);
    }

    @Test 
    public void GamePlayer_addDevelopment_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        DevelopmentType card = DevelopmentType.MONOPOLY;

        inventory.addDevelopment(card);
        EasyMock.expectLastCall();
        EasyMock.replay(inventory);

        player.addDevelopment(card);

        EasyMock.verify(inventory);
    }

    @Test 
    public void GamePlayer_hasDevelopment_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        DevelopmentType card = DevelopmentType.MONOPOLY;

        EasyMock.expect(inventory.hasDevelopment(card)).andReturn(true);
        EasyMock.replay(inventory);

        assertTrue(player.hasDevelopment(card));

        EasyMock.verify(inventory);
    }

    @Test 
    public void GamePlayer_removeDevelopment_Passthrough() {
        PlayerInventory inventory = EasyMock.createMock(PlayerInventory.class);
        GamePlayer player = new GamePlayer(playerData, inventory);
        
        DevelopmentType card = DevelopmentType.MONOPOLY;


        // add it so it doesn't throw an exception
        player.addDevelopment(card);
        // have to clear the add call, otherwise easymock gets confused
        EasyMock.reset(inventory);

        try {
            inventory.removeDevelopment(card);
            EasyMock.expectLastCall();
            EasyMock.replay(inventory);

            player.removeDevelopment(card);

            EasyMock.verify(inventory);
        } catch (Exception e) {
            throw new RuntimeException("Unexpected exception thrown during test: " + e.getMessage());
        }
    }

}
