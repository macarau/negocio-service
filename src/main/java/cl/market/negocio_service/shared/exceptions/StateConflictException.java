package cl.market.negocio_service.shared.exceptions;

public class StateConflictException extends RuntimeException{
    public StateConflictException(String message) {
        super(message);
    }    
}