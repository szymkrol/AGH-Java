package db;

import CSVInformationReader.CSVReader;

import java.io.IOException;
import java.sql.*;
import java.util.HashSet;
import java.util.List;

import static db.BookLoader.createTables;

public class Main {
    public static void main(String[] args) {

        try (Connection conn = DriverManager.getConnection(Config.JDBC_URL, Config.USER, Config.PASSWORD)) {

            conn.setAutoCommit(false); // transakcja

            createTables(conn);

            // Przygotuj obiekty prepared statement dla kwerend
            PreparedStatement insertBook = conn.prepareStatement(
                    "INSERT INTO BOOKS VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            PreparedStatement insertAuthorIfNotExists = conn.prepareStatement(
                    """
                        INSERT INTO AUTHORS(name)
                        SELECT ?
                        WHERE NOT EXISTS (
                            SELECT 1 FROM AUTHORS WHERE name = ?
                        )
                    """);

            PreparedStatement selectAuthorId = conn.prepareStatement(
                    "SELECT author_id FROM AUTHORS WHERE name = ?"
            );

            PreparedStatement insertAuthor = conn.prepareStatement(
                    "INSERT INTO AUTHORS(name) VALUES (?)",
                    Statement.RETURN_GENERATED_KEYS
            );

            PreparedStatement insertBookAuthor = conn.prepareStatement(
                    "INSERT INTO BOOK_AUTHOR (bookID, author_id) VALUES (?, ?)"
            );

            // Utwórz CSVreader
            CSVReader reader = new CSVReader("src/main/resources/good_reads.csv", ",", true);

            while (reader.next()) {
                //odczytaj rekord z CSV

                //dodaj zawartość do tablic BOOKS
                long bookId = reader.getLong("bookID");
                insertBook.setLong(1, bookId);
                insertBook.setString(2, reader.get("title"));
                insertBook.setDouble(3, reader.getDouble("average_rating"));
                insertBook.setString(4, reader.get("isbn")); //  "isbn"
                insertBook.setString(5, reader.get("isbn13")); //  "isbn13"
                insertBook.setString(6, reader.get("language_code")); //  "language_code"
                insertBook.setInt(7, reader.getInt("num_pages")); //  "num_pages"
                insertBook.setInt(8, reader.getInt("ratings_count")); //  "ratings_count"
                insertBook.setInt(9, reader.getInt("text_reviews_count")); //  "text_reviews_count"
                insertBook.executeUpdate();
                //dodaj zawartość do tablic AUTHORS
                String raw_authors = reader.get("authors");
                raw_authors = raw_authors.trim();
                HashSet<String> authors = new HashSet<>(List.of(raw_authors.split("-")));
                for (String authorName : authors) {
                    // ustaw parametry i wykonaj insertAuthorIfNotExists;
                    insertAuthorIfNotExists.setString(1, authorName);
                    insertAuthorIfNotExists.setString(2, authorName);
                    insertAuthorIfNotExists.executeUpdate();

                    // Odczytaj authorId
                    selectAuthorId.setString(1, authorName);
                    ResultSet rs = selectAuthorId.executeQuery();
                    rs.next();
                    long authorId = rs.getLong("author_id");
                    rs.close();

                    // ustaw parametry i wykonaj insertBookAuthor
                    insertBookAuthor.setLong(1, bookId);
                    insertBookAuthor.setLong(2, authorId);
                    insertBookAuthor.executeUpdate();
                }
                //dodaj połączenia BOOK_AUTHOR
                conn.commit();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
