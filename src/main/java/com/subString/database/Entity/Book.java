package com.subString.database.Entity;

public class Book {

    private int id;
    private String Title;
    private String about;
    private String author;
    private String language;
    private boolean available = true;
    private int PriceOfDay;
    private int book_price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getBook_price() {
        return book_price;
    }

    public void setBook_price(int book_price) {
        this.book_price = book_price;
    }

    public boolean getAvailable() {
        return true;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getPriceOfDay() {
        return PriceOfDay;
    }

    public void setPriceOfDay(int priceOfDay) {
        PriceOfDay = priceOfDay;
    }
}
