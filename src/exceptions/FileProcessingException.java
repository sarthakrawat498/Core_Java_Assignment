package exceptions;

public class FileProcessingException extends RuntimeException {
    public FileProcessingException(String message, Throwable e) {
        super(message,e);
    }
    public FileProcessingException(String message) {
        super(message);
    }

}
