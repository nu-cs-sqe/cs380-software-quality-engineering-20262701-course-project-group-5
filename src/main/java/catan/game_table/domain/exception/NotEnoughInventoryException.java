package catan.game_table.domain.exception;

public class NotEnoughInventoryException extends Exception{
    public NotEnoughInventoryException(){

    }

    public NotEnoughInventoryException(String message) {
        super(message);
    }
}
