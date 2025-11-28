package excepcion;
public class NotaInvalidaRuntimeException extends RuntimeException {
    
    // Constructor para encapsular la causa original.
    public NotaInvalidaRuntimeException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    // Constructor simple.
    public NotaInvalidaRuntimeException(String mensaje) {
        super(mensaje);
    }
}