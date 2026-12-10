package catan.game_table.domain.development;

public enum DevelopmentType {
  MONOPOLY {
    public String toString() {
      return "Monopoly";
    }
  },
  VICTORY_POINT{
    public String toString() {
      return "Victory Point";
    }
  },
  YEAR_OF_PLENTY{
    public String toString() {
      return "Year of Plenty";
    }
  }
}
