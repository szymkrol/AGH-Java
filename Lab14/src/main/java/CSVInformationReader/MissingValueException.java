package CSVInformationReader;

public class MissingValueException extends ReaderException {
    public MissingValueException() {
        super();
    }

    public MissingValueException(String error) {
        super(error);
    }
}
