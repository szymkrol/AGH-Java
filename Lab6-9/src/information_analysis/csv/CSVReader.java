package information_analysis.csv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;

public class CSVReader {
    protected BufferedReader reader;
    protected String delimiter;
    protected boolean hasHeader;
    protected List<String> columnLabels;
    protected Map<String, Integer> columnLabelsToInt;
    protected String[] current;

    public CSVReader(String filename, String delimiter, boolean hasHeader) throws IOException {
        this(new FileReader(filename), delimiter, hasHeader);
    }

    public CSVReader(String filename, String delimiter) throws IOException {
        this(filename, delimiter, false);
    }

    public CSVReader(Reader reader, String delimiter, boolean hasHeader) throws IOException {
        columnLabels = new ArrayList<>();
        columnLabelsToInt = new HashMap<>();
        this.reader = new BufferedReader(reader);
        this.delimiter = delimiter;
        this.hasHeader = hasHeader;
        if (hasHeader) {
            parseHeader();
        }
    }

    public CSVReader(String filename) throws IOException {
        this(filename, ",");
    }

    void parseHeader() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return;
        }
        String[] header = line.split(delimiter);
        for (int i = 0; i < header.length; i++) {
            columnLabels.add(header[i]);
            columnLabelsToInt.put(header[i], i);
        }
    }

    public List<String> getColumnLabels() throws ReaderException {
        if (!hasHeader) {
            throw new ReaderException("This reader has no header.");
        }
        return new ArrayList<>(columnLabels);
    }

    /**
     * Reads the next record from the input.
     *
     * @return true if a record was read, false if EOF reached
     * @throws IOException if reading fails
     */
    public boolean next() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            current = null;
            return false;
        }
        current = line.split(String.format("%s(?=([^\"]*\"[^\"]*\")*[^\"]*$)", delimiter));
        return true;
    }

    public int getRecordLength() {
        if (current == null) {
            return 0;
        }
        return current.length;
    }

    boolean isColumnValid(int columnIndex) {
        return columnIndex >= 0 && columnIndex < getRecordLength();
    }

    boolean isColumnValid(String columnLabel) throws ReaderException {
        if (!hasHeader) {
            throw new ReaderException("This reader has no header.");
        }
        return columnLabelsToInt.containsKey(columnLabel);
    }

    boolean isMissing(int columnIndex) {
        if (!isColumnValid(columnIndex)) {
            return true;
        }
        return Objects.equals(current[columnIndex], "");
    }

    boolean isMissing(String columnLabel) throws ReaderException {
        if (!isColumnValid(columnLabel)) {
            throw new InvalidKeyException(String.format("'%s' key is not in the header.", columnLabel));
        }
        return isMissing(columnLabelsToInt.get(columnLabel));
    }

    /**
     * Returns raw string value at index.
     *
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public String get(int columnIndex) {
        if (isColumnValid(columnIndex)) {
            return current[columnIndex];
        } else {
            throw new IndexOutOfBoundsException(String.format("Index: %d is out of range.", columnIndex));
        }
    }

    /**
     * Returns raw string value for a column label.
     *
     * @throws ReaderException if header is missing or label invalid
     */
    public String get(String columnLabel) throws ReaderException {
        if (isColumnValid(columnLabel)) {
            return current[columnLabelsToInt.get(columnLabel)];
        } else {
            throw new InvalidKeyException(String.format("'%s' key is not in the header.", columnLabel));
        }
    }

    String getValueOrEmpty(int columnIndex) {
        if (!isMissing(columnIndex)) {
            return current[columnIndex].trim();
        } else {
            return "";
        }
    }

    String getValueOrEmpty(String columnLabel) throws ReaderException {
        if (!isMissing(columnLabel)) {
            return current[columnLabelsToInt.get(columnLabel)].trim();
        } else {
            return "";
        }
    }

    private <T> T getT(int columnIndex, Function<String, T> parser) throws MissingValueException {
        String s = getValueOrEmpty(columnIndex);
        if (s.isEmpty()) {
            throw new MissingValueException(String.format("There is no value under %d index.", columnIndex));
        }
        return parser.apply(s);
    }

    private <T> T getT(int columnIndex, Function<String, T> parser, T defaultValue) {
        try {
            return getT(columnIndex, parser);
        } catch (MissingValueException e) {
            return defaultValue;
        }
    }

    private <T> T getT(String columnLabel, Function<String, T> parser) throws ReaderException {
        String s = getValueOrEmpty(columnLabel);
        if (s.isEmpty()) {
            throw new MissingValueException(String.format("There is no value under label: '%s'.", columnLabel));
        }
        return parser.apply(s);
    }

    private <T> T getT(String columnLabel, Function<String, T> parser, T defaultValue) throws ReaderException {
        try {
            return getT(columnLabel, parser);
        } catch (MissingValueException e) {
            return defaultValue;
        }
    }

    public int getInt(int columnIndex) throws MissingValueException {
        return getT(columnIndex, Integer::parseInt);
    }

    public int getInt(int columnIndex, int defaultValue) {
        return getT(columnIndex, Integer::parseInt, defaultValue);
    }

    public int getInt(String columnLabel) throws ReaderException {
        return getT(columnLabel, Integer::parseInt);
    }

    public int getInt(String columnLabel, int defaultValue) throws ReaderException {
        return getT(columnLabel, Integer::parseInt, defaultValue);
    }

    public long getLong(int columnIndex) throws MissingValueException {
        return getT(columnIndex, Long::parseLong);
    }

    public long getLong(int columnIndex, long defaultValue) {
        return getT(columnIndex, Long::parseLong, defaultValue);
    }

    public long getLong(String columnLabel) throws ReaderException {
        return getT(columnLabel, Long::parseLong);
    }

    public long getLong(String columnLabel, long defaultValue) throws ReaderException {
        return getT(columnLabel, Long::parseLong, defaultValue);
    }

    public double getDouble(int columnIndex) throws MissingValueException {
        return getT(columnIndex, Double::parseDouble);
    }

    public double getDouble(int columnIndex, double defaultValue) {
        return getT(columnIndex, Double::parseDouble, defaultValue);
    }

    public double getDouble(String columnLabel) throws ReaderException {
        return getT(columnLabel, Double::parseDouble);
    }

    public double getDouble(String columnLabel, double defaultValue) throws ReaderException {
        return getT(columnLabel, Double::parseDouble, defaultValue);
    }

    public LocalTime getTime(int columnIndex) throws MissingValueException {
        return getT(columnIndex, LocalTime::parse);
    }

    public LocalTime getTime(int columnIndex, LocalTime defaultValue) {
        return getT(columnIndex, LocalTime::parse, defaultValue);
    }

    public LocalTime getTime(String columnLabel) throws ReaderException {
        return getT(columnLabel, LocalTime::parse);
    }

    public LocalTime getTime(String columnLabel, LocalTime defaultValue) throws ReaderException {
        return getT(columnLabel, LocalTime::parse, defaultValue);
    }

    public LocalTime getTime(int columnIndex, DateTimeFormatter format) throws MissingValueException {
        return getT(columnIndex, s -> LocalTime.parse(s, format));
    }

    public LocalTime getTime(int columnIndex, LocalTime defaultValue, DateTimeFormatter format) {
        return getT(columnIndex, s -> LocalTime.parse(s, format), defaultValue);
    }

    public LocalTime getTime(String columnLabel, DateTimeFormatter format) throws ReaderException {
        return getT(columnLabel, s -> LocalTime.parse(s, format));
    }

    public LocalTime getTime(String columnLabel, LocalTime defaultValue, DateTimeFormatter format) throws ReaderException {
        return getT(columnLabel, s -> LocalTime.parse(s, format), defaultValue);
    }

    public LocalDate getDate(int columnIndex) throws MissingValueException {
        return getT(columnIndex, LocalDate::parse);
    }

    public LocalDate getDate(int columnIndex, LocalDate defaultValue) {
        return getT(columnIndex, LocalDate::parse, defaultValue);
    }

    public LocalDate getDate(String columnLabel) throws ReaderException {
        return getT(columnLabel, LocalDate::parse);
    }

    public LocalDate getDate(String columnLabel, LocalDate defaultValue) throws ReaderException {
        return getT(columnLabel, LocalDate::parse, defaultValue);
    }

    public LocalDate getDate(int columnIndex, DateTimeFormatter format) throws MissingValueException {
        return getT(columnIndex, s -> LocalDate.parse(s, format));
    }

    public LocalDate getDate(int columnIndex, LocalDate defaultValue, DateTimeFormatter format) {
        return getT(columnIndex, s -> LocalDate.parse(s, format), defaultValue);
    }

    public LocalDate getDate(String columnLabel, DateTimeFormatter format) throws ReaderException {
        return getT(columnLabel, s -> LocalDate.parse(s, format));
    }

    public LocalDate getDate(String columnLabel, LocalDate defaultValue, DateTimeFormatter format) throws ReaderException {
        return getT(columnLabel, s -> LocalDate.parse(s, format), defaultValue);
    }
}
