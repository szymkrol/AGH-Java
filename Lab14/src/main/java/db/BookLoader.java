package db;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class BookLoader {
    static void createTables(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();

        stmt.execute("DROP TABLE IF EXISTS BOOK_AUTHOR");
        stmt.execute("DROP TABLE IF EXISTS AUTHORS");
        stmt.execute("DROP TABLE IF EXISTS BOOKS");

        stmt.execute("""
            CREATE TABLE BOOKS (
                bookID BIGINT PRIMARY KEY,
                title VARCHAR(500),
                average_rating DOUBLE,
                isbn VARCHAR(20),
                isbn13 VARCHAR(20),
                language_code VARCHAR(10),
                num_pages INT,
                ratings_count INT,
                text_reviews_count INT
            )
        """);

        stmt.execute("""
            CREATE TABLE AUTHORS (
                author_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(200) UNIQUE
            )
        """);

        stmt.execute("""
            CREATE TABLE BOOK_AUTHOR (
                bookID BIGINT,
                author_id BIGINT,
                PRIMARY KEY (bookID, author_id),
                FOREIGN KEY (bookID) REFERENCES BOOKS(bookID),
                FOREIGN KEY (author_id) REFERENCES AUTHORS(author_id)
            )
        """);
    }
}
