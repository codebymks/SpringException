package assignment.exceptionhandling.exception;

public class InvalidFileNameException extends RuntimeException {
    public InvalidFileNameException(String fileName) {
        super("File contains illegal characters: " + fileName);
    }
}
