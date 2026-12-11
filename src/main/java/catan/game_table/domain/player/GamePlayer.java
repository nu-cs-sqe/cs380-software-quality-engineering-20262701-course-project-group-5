package catan.game_table.domain.player;

import catan.game_table.domain.award.Award;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.resource.ResourceStack;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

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

  public int getAmountOfVictoryPointCards() {
    return (int)this.inventory
            .getDevelopments()
            .stream()
            .filter((DevelopmentType i) -> i == DevelopmentType.VICTORY_POINT)
            .count();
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

  public void addPiece(Piece piece) {
    this.inventory.addPiece(piece);
  }

  public boolean hasPiece(Piece piece) {
    return this.inventory.hasPiece(piece);
  }

  public void removePiece(Piece piece) {
    this.inventory.removePiece(piece);
  }

  public void addResources(ResourceStack stack) {
    this.inventory.addResources(stack);
  }

  public boolean hasResources(ResourceStack stack) {
    return this.inventory.hasResources(stack);
  }

  public void removeResources(ResourceStack stack) throws NotEnoughInventoryException {
    this.inventory.removeResources(stack);
  }

  public void addDevelopment(DevelopmentType development) {
    this.inventory.addDevelopment(development);
  }

  public boolean hasDevelopment(DevelopmentType development) {
    return this.inventory.hasDevelopment(development);
  }

  public void removeDevelopment(DevelopmentType development) throws NotEnoughInventoryException {
    this.inventory.removeDevelopment(development);
  }

  // this exists so I can test the monopoly dev card
  public PlayerInventory getInventory() {
    return this.inventory;
  }

  // this exists so I can test the monopoly dev card
  @Override
  public boolean equals(Object o) {
    try {
      GamePlayer other = (GamePlayer) o;

      boolean res = true;

      PlayerData otherData = other.getPlayerData();
      PlayerData mine = this.playerData;

      res &= otherData.name().equals(mine.name());
      res &= otherData.color().equals(mine.color());

      res &= other.getAwards().equals(this.getAwards());

      res &= other.getVictoryPoints() == this.victoryPoints;

      res &= other.getInventory().equals(this.inventory);


      return res;

    } catch (Exception e) {
      return false;
    }
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.getClass(), this.playerData, this.awards, this.inventory, this.victoryPoints);
  }
}
