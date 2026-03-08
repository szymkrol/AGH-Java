package db;

import org.hibernate.Session;

import java.util.List;

public class HibernateQueries {
    static void test(){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            System.out.println("Hibernate działa: sesja otwarta " + session.isConnected());
        }
    }
    public static void main(String[] args) {
        test();
        booksByTolkien();
        topTenAuthors();
        booksCountByLanguage();
        topSpanishBooksByReviews();
        topBooksByWeightedRating();
    }
    static void booksByTolkien() {
        String hql = """
            select distinct b
            from Book b
            join b.authors a
            where a.name = :name
        """;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Book> books = session.createQuery(hql, Book.class)
                    .setParameter("name", "J.R.R. Tolkien")
                    .getResultList();

            System.out.println("Książki Tolkiena:");
            for (Book b : books) {
                System.out.println(b.getId() + " | " + b.getTitle());
            }
        }
    }

    static void topTenAuthors(){
        String hql = """
            select a, count(b)
            from Author a
            join a.books b
            group by a
            order by count(b) desc
            """;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Object[]> result = session.createQuery(hql, Object[].class)
                    .setMaxResults(10)
                    .getResultList();

            System.out.println("Top 10 autorów (liczba książek):");

            for (Object[] row : result) {
                Author a = (Author) row[0];
                Long count = (Long) row[1];

                System.out.printf("%s | %d%n", a.getName(), count);
            }
        }
    }

    static void booksCountByLanguage() {
        String hql = """
        select b.languageCode, count(b)
        from Book b
        group by b.languageCode
        order by count(b) desc
    """;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Object[]> result = session.createQuery(hql, Object[].class)
                    .getResultList();

            System.out.println("Liczba książek wg języka:");

            for (Object[] row : result) {
                String lang = (String) row[0];
                Long count = (Long) row[1];
                System.out.printf("%s | %d%n", lang, count);
            }
        }
    }
    static void topSpanishBooksByReviews() {
        String hql = """
        select distinct b
        from Book b
        where b.languageCode = :lang
        order by b.textReviewsCount desc
    """;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Book> books = session.createQuery(hql, Book.class)
                    .setParameter("lang", "spa")
                    .setMaxResults(10)
                    .getResultList();

            System.out.println("Top 10 książek (spa, wg text_reviews_count):");

            for (Book b : books) {
                System.out.printf(
                        "%s | recenzje: %d | autorów: %d%n",
                        b.getTitle(),
                        b.getTextReviewsCount(),
                        b.getAuthors().size()
                );
            }
        }
    }

    static void topBooksByWeightedRating() {
        String hql = """
        select b
        from Book b
        order by (b.averageRating * b.ratingsCount) desc,
                 b.numPages asc
    """;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Book> books = session.createQuery(hql, Book.class)
                    .setMaxResults(10)
                    .getResultList();

            System.out.println("Top 10 książek wg ważonej oceny:");

            for (Book b : books) {
                double score = b.getAverageRating() * b.getRatingsCount();
                System.out.printf(
                        "%s | score=%.2f | pages=%d%n",
                        b.getTitle(),
                        score,
                        b.getNumPages()
                );
            }
        }
    }
}
