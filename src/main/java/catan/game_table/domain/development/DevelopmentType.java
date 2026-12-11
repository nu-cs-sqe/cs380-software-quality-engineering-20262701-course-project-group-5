package catan.game_table.domain.development;

public enum DevelopmentType {
  MONOPOLY("Monopoly"),
  VICTORY_POINT("Victory Point"),
  YEAR_OF_PLENTY("Year of Plenty");

  private final String name;

  DevelopmentType(String name) {
    this.name = name;
  }

  @Override
  public String toString() {
    return this.name;
  }
}
