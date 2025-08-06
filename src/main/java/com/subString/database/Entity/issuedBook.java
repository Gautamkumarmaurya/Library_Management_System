package com.subString.database.Entity;

import java.time.LocalDate;

public class issuedBook {

    private int issued_book_id;
    private int book_id;
    private int user_id;
    private LocalDate issued_date;
    private int price_total;
    private int issue_for_day;
    private LocalDate submit_date;
    private int penalty_amount;
    private boolean book_return;

    public int getIssued_book_id() {
        return issued_book_id;
    }

    public void setIssued_book_id(int issued_book_id) {
        this.issued_book_id = issued_book_id;
    }

    public int getBook_id() {
        return book_id;
    }

    public void setBook_id(int book_id) {
        this.book_id = book_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public LocalDate getIssued_date() {
        return issued_date;
    }

    public void setIssued_date(LocalDate issued_date) {
        this.issued_date = issued_date;
    }

    public int getPrice_total() {
        return price_total;
    }

    public void setPrice_total(int price_total) {
        this.price_total = price_total;
    }

    public int getIssue_for_day() {
        return issue_for_day;
    }

    public void setIssue_for_day(int issue_for_day) {
        this.issue_for_day = issue_for_day;
    }

    public LocalDate getSubmit_date() {
        return submit_date;
    }

    public void setSubmit_date(LocalDate submit_date) {
        this.submit_date = submit_date;
    }

    public int getPenalty_amount() {
        return penalty_amount;
    }

    public void setPenalty_amount(int penalty_amount) {
        this.penalty_amount = penalty_amount;
    }

    public boolean isBook_return() {
        return book_return;
    }

    public void setBook_return(boolean book_return) {
        this.book_return = book_return;
    }
}
