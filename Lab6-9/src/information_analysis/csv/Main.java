package information_analysis.csv;

import java.io.FileReader;
import java.io.StringReader;
import java.nio.charset.Charset;

public class Main {
    static void correctReading() {
        System.out.println("Correct reading all as String:");
        try {
            CSVReader reader = new CSVReader(new FileReader("data/with-header.csv", Charset.forName("Cp1250")), ";", true);
            while (reader.next()) {
                System.out.println(
                        "ID: " + reader.get(0) +
                                ", Imię: " + reader.get(1) +
                                ", Nazwisko: " + reader.get("nazwisko") +
                                ", Ulica: " + reader.get("ulica") +
                                ", Dom: " + reader.get("nrdomu") +
                                ", Mieszkanie: " + reader.get("nrmieszkania")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void correctReadingWithInt() {
        System.out.println("Correct reading with int:");
        try {
            CSVReader reader = new CSVReader(new FileReader("data/with-header.csv", Charset.forName("Cp1250")), ";", true);
            while (reader.next()) {
                System.out.println(
                        "ID: " + reader.get(0) +
                                ", Imię: " + reader.get(1) +
                                ", Nazwisko: " + reader.get("nazwisko") +
                                ", Mieszkanie * 2: " + (reader.getInt(5) * 2)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void readingDifferentDatatypes() {
        System.out.println("Correct reading of different datatypes:");
        try {
            CSVReader reader = new CSVReader("data/accelerator.csv", ";", true);
            while (reader.next()) {
                System.out.println(
                        "X+Y+Z: " + (reader.getDouble(0) + reader.getDouble(1) + reader.getDouble(2)) +
                                ", lat: " + reader.getDouble("latitude") +
                                ", lon: " + reader.getDouble(4) +
                                ", speed: " + reader.getLong("speed")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void indexOutOfRange() {
        System.out.println("Index out of range:");
        try {
            CSVReader reader = new CSVReader(new FileReader("data/with-header.csv", Charset.forName("Cp1250")), ";", true);
            while (reader.next()) {
                System.out.println(reader.get(100));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void noKeyInHeader() {
        System.out.println("No such key in the header:");
        try {
            CSVReader reader = new CSVReader(new FileReader("data/with-header.csv", Charset.forName("Cp1250")), ";", true);
            while (reader.next()) {
                System.out.println(reader.get("xyz"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void keyWithNoHeader() {
        System.out.println("No header:");
        try {
            CSVReader reader = new CSVReader(new FileReader("data/no-header.csv", Charset.forName("Cp1250")), ";", false);
            while (reader.next()) {
                System.out.println(reader.get("xyz"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void missingValues() {
        System.out.println("File with missing values:");
        try {
            CSVReader reader = new CSVReader(new FileReader("data/missing-values.csv", Charset.forName("Cp1250")), ";", true);
            while (reader.next()) {
                try {
                    System.out.print("Miejscowość: " + reader.get("name") + ", ");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    System.out.print("Gęstość zaludnienia: " + reader.getDouble("density") + ", ");
                } catch (Exception e) {
                    System.out.print("Brak informacji o gęstości zaludnienia, ");
                }
                try {
                    System.out.println("Id: " + reader.get("id"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void readFromString() {
        System.out.println("Read from string:");
        String text = "a,b,c\n123.4,567.8,91011.12";
        try {
            CSVReader reader = new CSVReader(new StringReader(text), ",", true);
            while (reader.next()) {
                System.out.println(reader.getDouble("a"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void readTitanic() {
        System.out.println("Titanic:");
        try {
            CSVReader reader = new CSVReader(new FileReader("data/titanic-part.csv", Charset.forName("Cp1250")), ",", true);
            while (reader.next()) {
                System.out.println(reader.get("Name") + (reader.getInt("Survived") == 1 ? " Survived" : " Didn't survive"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main() {
        correctReading();
        correctReadingWithInt();
        readingDifferentDatatypes();
        indexOutOfRange();
        noKeyInHeader();
        keyWithNoHeader();
        missingValues();
        readFromString();
        readTitanic();
    }

}
