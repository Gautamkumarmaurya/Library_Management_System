package com.subString.database.Dao;

import com.subString.database.Entity.Book;
import com.subString.database.Entity.issuedBook;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BookRowMapper implements RowMapper<Book> {
    @Override
    public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setTitle(rs.getString("title"));
        book.setAbout(rs.getString("about"));
        book.setAuthor(rs.getString("author"));
        book.setLanguage(rs.getString("language"));
        book.setAvailable(rs.getBoolean("available"));
        book.setBook_price(rs.getInt("book_price"));
        return book;
    }

}
