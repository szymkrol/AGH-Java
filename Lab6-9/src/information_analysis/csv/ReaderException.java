package information_analysis.csv;

public class ReaderException extends RuntimeException {
    public ReaderException() {
        super();
    }

    public ReaderException(String error) {
        super(error);
    }
}
