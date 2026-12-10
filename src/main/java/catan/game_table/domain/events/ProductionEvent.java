package catan.game_table.domain.events;

public class ProductionEvent extends Event {
  public int rolledToken;
  public ProductionEvent(int rolledToken) {
    this.rolledToken = rolledToken;
  }

    public int getRolledToken() {
     return rolledToken;
    }
}
