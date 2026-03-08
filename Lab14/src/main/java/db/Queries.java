package db;

import java.sql.*;

public class Queries {

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(
                Config.JDBC_URL, Config.USER, Config.PASSWORD)) {

            System.out.println("Połączenie z bazą OK");

            top20BooksByRatings(conn);
            englishTolkien(conn);
            tenTwoAuthorsBooks(conn);
            tenRus(conn);
            countDistinctAuthors(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * b) 20 książek o average_rating > 4,
     * posortowane malejąco wg ratings_count
     */
    static void top20BooksByRatings(Connection conn) throws SQLException {
        System.out.println("\n=== Top 20 książek (average_rating > 4) ===");

        String sql = """
                SELECT bookID, title, average_rating, ratings_count
                FROM BOOKS
                WHERE average_rating > 4
                ORDER BY ratings_count DESC
                LIMIT 20
                """;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("%d | %s | %.2f | %d%n",
                        rs.getLong("bookID"),
                        rs.getString("title"),
                        rs.getDouble("average_rating"),
                        rs.getInt("ratings_count"));
            }
        }
    }

    static void englishTolkien(Connection conn) throws SQLException {
        System.out.println("\n=== Książki, których autorem (lub współautorem) jest “J.R.R. Tolkien” i język = “eng” ===");

        String sql = """
                SELECT DISTINCT b.bookID, b.title
                FROM BOOKS b
                JOIN BOOK_AUTHOR a using(bookID)
                WHERE a.author_id = (SELECT author_id FROM authors WHERE name = 'J.R.R. Tolkien')
                  AND b.language_code = 'eng'
                """;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("%d | %s%n",
                        rs.getLong("bookID"),
                        rs.getString("title"));
            }
        }
    }

    static void tenTwoAuthorsBooks(Connection conn) throws SQLException {
        System.out.println("\n=== 10 książek mających co najmniej dwóch autorów, posortowane malejąco wg. text_reviews_count ===");

        String sql = """
                SELECT DISTINCT b.bookID, b.title, b.text_reviews_count
                FROM BOOKS b
                JOIN BOOK_AUTHOR a using(bookID)
                WHERE 2 <= (SELECT count(author_id) FROM book_author WHERE bookID = b.bookID)
                ORDER BY b.text_reviews_count DESC
                LIMIT 10
                """;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("%d | %s | %d%n",
                        rs.getLong("bookID"),
                        rs.getString("title"),
                        rs.getLong("text_reviews_count"));
            }
        }
    }

    static void tenRus(Connection conn) throws SQLException {
        System.out.println("\n=== 10 książek w języku “rus”, posortowane malejąco wg: text_reviews_count i ratings_count ===");

        String sql = """
                SELECT DISTINCT b.bookID, b.title, b.text_reviews_count, b.ratings_count
                FROM BOOKS b
                WHERE b.language_code = 'rus'
                ORDER BY b.text_reviews_count DESC, b.ratings_count DESC
                LIMIT 10
                """;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("%d | %s | %d | %d%n",
                        rs.getLong("bookID"),
                        rs.getString("title"),
                        rs.getLong("text_reviews_count"),
                        rs.getLong("ratings_count"));
            }
        }
    }

    static void countDistinctAuthors(Connection conn) throws SQLException {
        System.out.println("\n===  Ilu autorów (unikalnych) jest w bazie danych? ===");

        String sql = """
                SELECT COUNT(DISTINCT author_id) AS liczba
                FROM AUTHORS
                """;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("%d%n",
                        rs.getLong("liczba"));
            }
        }
    }

}
