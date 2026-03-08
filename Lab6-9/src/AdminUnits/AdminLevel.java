package AdminUnits;

public enum AdminLevel {
    WOJ("Województwo", 4),
    POW("Powiat", 6),
    GMI("Gmina", 7),
    MIA("Miasto", 8),
    DZI("Dzielnica", 9),
    PRZ("Przysiółek", 10),
    OSI("Osiedla", 11),
    UNK("Nieznane", -1);
    private final String label;
    private final int numeric;

    AdminLevel(String value, int numeric) {
        this.label = value;
        this.numeric = numeric;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return this.getLabel();
    }

    public int getNumeric() {
        return numeric;
    }

}
