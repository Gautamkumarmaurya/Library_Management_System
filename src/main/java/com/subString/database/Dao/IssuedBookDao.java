package com.subString.database.Dao;

import com.subString.database.Entity.issuedBook;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public class IssuedBookDao {

    private JdbcTemplate jdbcTemplate;
    public IssuedBookDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveIssuedBook(issuedBook issueBook) {
         String query = "insert into Issued_book(book_id,user_id,issued_date,price_total,issue_for_day,submit_Date,penalty_amount,returned) values(?,?,?,?,?,?,?,?)";
        int update = jdbcTemplate.update(query,
                issueBook.getBook_id(),
                issueBook.getUser_id(),
                issueBook.getIssued_date(),
                issueBook.getPrice_total(),
                issueBook.getIssue_for_day(),
                issueBook.getSubmit_date(),
                issueBook.getPenalty_amount(),
                issueBook.isBook_return()
        );
         return update;
    }


    public issuedBook getIssuedBooks(int bookIssueId) {
        String sql = "select * from Issued_book where issued_book_id = ?";

        try{
            issuedBook issuedBook1 = jdbcTemplate.queryForObject(sql,
                    new IssuedBookRowMapper(),
                    bookIssueId
            );
            return issuedBook1;
        } catch (EmptyResultDataAccessException e) {
            System.out.println("No record found for issued_book_id: " + bookIssueId);
            return null; // Agar koi record nahi hai to null return kare
        }catch (Exception e) {
            System.out.println("Error while fetching issued book: " + e.getMessage());
            return null;

        }
    }
    public boolean returnBook(int issuedBookId) {
        // Fetch issued book record
        String fetchSql = "SELECT * FROM Issued_book WHERE issued_book_id = ?";
        issuedBook book = jdbcTemplate.queryForObject(fetchSql, new IssuedBookRowMapper(), issuedBookId);

        if (book == null) {
            System.out.println("Issued book not found!");
            return false;
        }

        LocalDate issuedDate = book.getIssued_date();
        int issueDays = book.getIssue_for_day();
        LocalDate dueDate = issuedDate.plusDays(issueDays);
        LocalDate returnDate = LocalDate.now();

        // Calculate penalty
        int penalty = 0;
        if (returnDate.isAfter(dueDate)) {
            long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, returnDate);
            penalty = (int) daysLate * 10; // 10 Rupee per day late
        }

        // Update DB with returned flag, submit date, and penalty
        String updateSql = "UPDATE Issued_book SET returned = TRUE, submit_Date = ?, penalty_amount = ? WHERE issued_book_id = ?";
        int rowsUpdated = jdbcTemplate.update(updateSql, java.sql.Date.valueOf(returnDate), penalty, issuedBookId);

        System.out.println("Book returned. Penalty: ₹" + penalty);
        return rowsUpdated > 0;
    }

}
