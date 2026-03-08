package information_analysis.csv;

public class MissingValueException extends ReaderException {
    public MissingValueException() {
        super();
    }

    public MissingValueException(String error) {
        super(error);
    }
}
