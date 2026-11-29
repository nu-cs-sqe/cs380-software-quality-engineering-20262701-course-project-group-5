package catan.game_table.domain.exception;

public class InvalidTradeException extends RuntimeException {
  public InvalidTradeException(String message) {
    super(message);
  }
  public InvalidTradeException() { super(""); }
}
