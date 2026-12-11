package catan.game_table.domain.player;

import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.piece.Harbor;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.resource.ResourceInventory;
import catan.game_table.domain.resource.ResourceStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlayerInventory implements ResourceInventory {

  private final List<Piece> pieces;
  private final List<ResourceStack> resources;
  private final List<DevelopmentType> developments;

  public PlayerInventory(List<Piece> initialPieces, List<ResourceStack> initialResources, List<DevelopmentType> initialDevCards) {
    this.pieces = new ArrayList<>(initialPieces);
    this.resources = new ArrayList<>(initialResources);
    this.developments = new ArrayList<>(initialDevCards);
  }

  public void addPiece(Piece piece) {

    if (piece.getClass() == Harbor.class) {
      throw new IllegalArgumentException("player cannot own a harbor");
    }

    this.pieces.add(piece);
  }

  public boolean hasPiece(Piece piece) {
    if (piece.getClass() == Harbor.class) {
      throw new IllegalArgumentException("player cannot own a harbor");
    }

    for (Piece currentPiece : this.pieces) {
      if (currentPiece.getClass().equals(piece.getClass())) {
        return true;
      }
    }

    return false;
  }

  public void removePiece(Piece piece) {

    if (piece.getClass() == Harbor.class) {
      throw new IllegalArgumentException("player cannot own a harbor");
    }

    int indexToRemove = -1;
    int size = this.pieces.size();

    // remove from the end
    for (int i = size - 1; i > -1; i--) {
      if (this.pieces.get(i).getClass().equals(piece.getClass())) {
        indexToRemove = i;
        break;
      }
    }

    if (indexToRemove != -1) {
      this.pieces.remove(indexToRemove);
    }
  }

  @Override
  public void addResources(ResourceStack stack) {
    int len = this.resources.size();
    for (int i = 0; i < len; i++) {
      ResourceStack currentStack = this.resources.get(i);
      if (currentStack.getClass().equals(stack.getClass())) {
        this.resources.set(i, currentStack.add(stack));
        return;
      }
    }

    this.resources.add(stack);
  }

  @Override
  public boolean hasResources(ResourceStack stack) {
    for (ResourceStack currentStack : this.resources) {
      if (currentStack.getClass().equals(stack.getClass()) && currentStack.getSize() >= stack.getSize()) {
        return true;
      }
    }
    return false;
  }

  @Override
  public void removeResources(ResourceStack stack) throws NotEnoughInventoryException {
    int indexToRemove = -1;
    int len = this.resources.size();
    boolean foundAny = false;

    for (int i = 0; i < len; i++) {
      ResourceStack currentStack = this.resources.get(i);

      if (currentStack.getClass().equals(stack.getClass())) {

        int current_size = currentStack.getSize();
        int look_up_size = stack.getSize();
        if (current_size > look_up_size) {
          this.resources.set(i, currentStack.subtract(stack));
          foundAny = true;
          break;
        } else if (current_size == look_up_size) {
          indexToRemove = i;
          foundAny = true;
          break;
        } else {
          throw new NotEnoughInventoryException();
        }
      }
    }

    if (indexToRemove != -1) {
      this.resources.remove(indexToRemove);
    }

    if (!foundAny) {
      throw new NotEnoughInventoryException();
    }

  }

  public void addDevelopment(DevelopmentType development) {
    this.developments.add(development);
  }

  public boolean hasDevelopment(DevelopmentType development) {
    for (DevelopmentType currentDev : this.developments) {
      if (currentDev == development) {
        return true;
      }
    }
    return false;
  }

  public void removeDevelopment(DevelopmentType development) throws NotEnoughInventoryException {
    int indexToRemove = -1;
    int size = this.developments.size();

    for (int i = 0; i < size; i++) {
      DevelopmentType current_development = this.developments.get(i);
      if (current_development == development) {
        indexToRemove = i;
        break;
      }
    }

    if (indexToRemove == -1) {
      throw new NotEnoughInventoryException();
    } else {
      this.developments.remove(indexToRemove);
    }
  }

  // package private so that it is only for testing
  List<Piece> getPieces() {
    return this.pieces;
  }

  public List<ResourceStack> getResources() {
    return List.copyOf(this.resources);
  }

  public List<DevelopmentType> getDevelopments() {
    return List.copyOf(this.developments);
  }

  // only exists so I can test monopoly
  @Override
  public boolean equals(Object o) {
    try {
      PlayerInventory other = (PlayerInventory) o;

      boolean res = true;

      res &= other.getPieces().equals(this.pieces);
      res &= other.getDevelopments().equals(this.developments);
      res &= other.getResources().equals(this.resources);

      return res;

    } catch (Exception e) {
      return false;
    }
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.getClass(), this.pieces, this.developments, this.resources);
  }

}
