package Piemonte.exceptions;

public class NotFoudException extends RuntimeException {
    public NotFoudException(long id) {

        super("La risorsa con id" + id + " non è stata trovata");
    }
}
