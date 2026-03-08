package db;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "BOOKS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "authors")
@EqualsAndHashCode(of = "id")
public class Book {

    @Id
    @Column(name = "bookID")
    private Long id;

    private String title;

    private double averageRating;

    private String languageCode;

    private int numPages;

    private int ratingsCount;

    private int textReviewsCount;

    @ManyToMany
    @JoinTable(
            name = "BOOK_AUTHOR",
            joinColumns = @JoinColumn(name = "bookID"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> authors = new HashSet<>();
}
