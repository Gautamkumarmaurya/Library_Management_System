package com.subString.database.Dao;

import com.subString.database.Entity.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class BookDao {

    private JdbcTemplate jdbcTemplate;


    public BookDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Save book
    public Book saveBook(Book book) {
        String query = "insert into books (title, about , author , language, available, book_price ) values (?,?,?,?,?,?)";

        int rowsEffected = jdbcTemplate.update(
                query,
                book.getTitle(),
                book.getAbout(),
                book.getAuthor(),
                book.getLanguage(),
                book.getAvailable(),
                book.getBook_price()
        );

        System.out.println("Book Added : " + rowsEffected);
        return book;
    }

    // Delete book
    public void deleteBook(int book) {
        String query = "delete from books where id = ?";
        int rowsAffected = jdbcTemplate.update(query, book);
        System.out.println("Book Deleted Successfully " + rowsAffected);

    }

    public void updateBook(int BookId, Book newbook) {
        String query = "update books set title = ? , about = ? , author = ? , language = ?, available = ? where id = ?";
        int rowsAffected = jdbcTemplate.update(query,
                newbook.getTitle(),
                newbook.getAbout(),
                newbook.getAuthor(),
                newbook.getLanguage(),
                newbook.getAvailable(),
                newbook.getId()
        );
        System.out.println("Book Updated Successfully " + rowsAffected);
    }

    // get single book
    public Book getBook(int bookId) {
        String query = "select * from books where id = ?";

        Book book = jdbcTemplate.queryForObject(
                query,
                new BookRowMapper(),
                bookId // PlaceHolder
        );
        return book;
    }

    public List<Book> getAllBooks() {
        String query = "select * from books";
        List<Book> books = jdbcTemplate.query(
                query,
                new BookRowMapper());
        return books;

    }

    public List<Book> searchBook(String titleKeyword) {
        String query = "select * from books where title like ?";
        List<Book> books = jdbcTemplate.query(
                query,
                new BookRowMapper(),
                "%" + titleKeyword +"%"
        );
        return books;

    }


}
