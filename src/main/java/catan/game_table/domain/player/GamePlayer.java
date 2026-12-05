package catan.game_table.domain.player;

import catan.game_table.domain.award.Award;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class GamePlayer {

    private final PlayerData playerData;
    private final PlayerInventory inventory;
    private final List<Award> awards;
    private int victoryPoints;

    public GamePlayer(PlayerData playerData, PlayerInventory inventory) {
        this.playerData = playerData;
        this.inventory = inventory;
        this.awards = new ArrayList<>();
        this.victoryPoints = 0;
    }

    public int getVictoryPoints() {
        return this.victoryPoints;
    }

    public void addVictoryPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points to add must be non-negative");
        }
        this.victoryPoints += points;
    }

    public void removeVictoryPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points to remove must be non-negative");
        }
        if (points > this.victoryPoints) {
            throw new IllegalArgumentException("Points to remove must not exceed current victory points");
        }
        this.victoryPoints -= points;
    }

    public PlayerInventory getInventory() {
        return this.inventory;
    }

    public PlayerData getPlayerData() {
        return this.playerData;
    }

    public List<Award> getAwards() {
        return List.copyOf(this.awards);
    }

    public void addAward(Award award) {
        this.awards.add(award);
    }

    public void removeAward(Award award) {

        if (this.awards.isEmpty() || !this.awards.contains(award)) {
            throw new NoSuchElementException("Award not found in player's awards");
        }

        this.awards.remove(award);
    }
}
