package com.subString.database.Dao;

import com.subString.database.Entity.issuedBook;
import org.springframework.jdbc.core.RowMapper;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

public class IssuedBookRowMapper implements RowMapper<issuedBook> {
    @Override
    public issuedBook mapRow(ResultSet rs, int rowNum) throws SQLException {
        issuedBook book = new issuedBook();
        book.setIssued_book_id(rs.getInt("issued_book_id"));
        book.setBook_id(rs.getInt("book_id"));
        book.setUser_id(rs.getInt("user_id"));

        Date issuedDate = rs.getDate("issued_date");
        if (issuedDate != null) {
            book.setIssued_date(issuedDate.toLocalDate());
        }

        book.setPrice_total(rs.getInt("price_total"));
        book.setIssue_for_day(rs.getInt("issue_for_day"));

        Date submitDate = rs.getDate("submit_Date");
        if (submitDate != null) {
            book.setSubmit_date(submitDate.toLocalDate());
        }

        book.setPenalty_amount(rs.getInt("penalty_amount"));
        book.setBook_return(rs.getBoolean("returned"));
        return book;
    }
}
