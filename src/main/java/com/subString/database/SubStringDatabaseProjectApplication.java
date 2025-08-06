package com.subString.database;

import com.subString.database.Dao.BookDao;
import com.subString.database.Dao.IssuedBookDao;
import com.subString.database.Dao.UserDao;
import com.subString.database.Entity.Book;
import com.subString.database.Entity.User;
import com.subString.database.Entity.issuedBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class SubStringDatabaseProjectApplication implements CommandLineRunner {

	@Autowired
	private BookDao bookDao;

	@Autowired
	private UserDao userDao;


	@Autowired
	private IssuedBookDao issuedBookDao;


	public static void main(String[] args) {
		SpringApplication.run(SubStringDatabaseProjectApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Application started");

		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in)); // ese value String me li jati hai

		while (true) {
			 try{
				 System.out.println("========== WELCOME TO LIBRARY MANAGEMENT SYSTEM =============");
				 System.out.println("PRESS 1 to Add a Book ");
				 System.out.println("PRESS 2 to View all Book ");
				 System.out.println("PRESS 3 to Search a Book ");
				 System.out.println("PRESS 4 to Update a Book ");
				 System.out.println("PRESS 5 to Delete a Book ");
				 System.out.println("PRESS 6 to All Details for single Book ");
				 System.out.println("PRESS 7 to Issue book to user ");
				 System.out.println("PRESS 8 to Return book from user ");
				 System.out.println("PRESS 9 to View all issued books ");
				 System.out.println("PRESS 10 to Exit ");
				 System.out.println("=============================================================");
				 System.out.println();

				 System.out.print("Please enter your choice: ");
				 int choice = Integer.parseInt(reader.readLine());
				 switch (choice) {
					 case 1:
						 Book bookIsAvailable = new Book();
						 BufferedReader bookReader = new BufferedReader(new InputStreamReader(System.in));
						 System.out.println("Please enter the book Author Name : ");
						 String bookName =bookReader.readLine();
						 System.out.println("Please enter the book Title : ");
						 String bookTitle = bookReader.readLine();
						 System.out.println("Please enter the book About :");
						 String bookAbout = bookReader.readLine();
						 System.out.println("Please enter the book Language : ");
						 String bookLanguage = bookReader.readLine();
						 System.out.println("Please enter the book Available : [ Yes / No ]");
						 String bookAvailable = bookReader.readLine();
						 boolean isAvailable = bookAvailable.equalsIgnoreCase("T");
						 System.out.println("Please enter the book Price : ");
						 int bookPrice = Integer.parseInt(bookReader.readLine());

						 Book book = new Book();
						 book.setAuthor(bookName);
						 book.setAbout(bookAbout);
						 book.setTitle(bookTitle);
						 book.setLanguage(bookLanguage);
						 book.setAvailable(isAvailable);
						 book.setBook_price(bookPrice);
                         bookDao.saveBook(book);
						 System.out.println("Book added successfully...");
						 System.out.println("---------------------------------------------------------");
						 break;

					 case 2:
						 System.out.println("All books in the Library ");
						 System.out.println("----------------------------------------------------------");
						 System.out.println();
						 System.out.println("  ID |  Tittle |  About |  Author |  Language |  Available  |  Price |" );
						 System.out.println("-------------------------------------------------------------");
						 List<Book> allBooks = bookDao.getAllBooks();
						 // It is use lambda Expression
						 allBooks.forEach(book1 -> System.out.println(book1.getId() + " | " + book1.getTitle() + " | " + book1.getAbout() + " | " +book1.getAuthor()+" | "+ book1.getLanguage() + " | " + book1.getAvailable() +" | "+book1.getBook_price()));
						 System.out.println("-------------------------------------------------------------\n");

						 break;

					 case 3:
						 System.out.println("---------------------------------------------------------");
						 System.out.println("Enter the book Tittle : ");
						 String bookTittle = reader.readLine();

						 List<Book> search = bookDao.searchBook(bookTittle);
						 System.out.println("ID |  Tittle |");
						 search.forEach(book1 -> System.out.println(book1.getId() + " | " + book1.getTitle()));
						 System.out.println("-------------------------------------------------------------\n");

						 break;

					 case 4:
						 System.out.println("---------------------------------------------------------");

						 break;

					 case 5:
						 System.out.println("---------------------------------------------------------");
						 System.out.println("Enter the book ID : ");
						 int bookId1 = Integer.parseInt(reader.readLine());
						 bookDao.deleteBook(bookId1);
						 System.out.println("Book deleted successfully...");
						 System.out.println("----------------------------------------------------------\n");


						 break;

					 case 6:
						 System.out.println("All books in the Library ");
						 System.out.println("---------------------------------------------------------");
						 System.out.println("Enter the book ID : ");
						 int bookId = Integer.parseInt(reader.readLine());

						 Book book1 = bookDao.getBook(bookId);
						 System.out.println("-----------------------------------------");
						 System.out.println("Book ID        : " + book1.getId());
						 System.out.println("Book Title     : " + book1.getTitle());
						 System.out.println("Book About     : " + book1.getAbout());
						 System.out.println("Book Author    : " + book1.getAuthor());
						 System.out.println("Book Language  : " + book1.getLanguage());
						 System.out.println("Book Available : " + book1.getAvailable());
						 System.out.println("Book Price     : " + book1.getBook_price());
						 System.out.println("-------------------------------------------\n");

						 break;

						 case 7:
							 System.out.println("----------------------------------------------------------");
							 System.out.println("Enter the book ID : ");
							 int bookid = Integer.parseInt(reader.readLine());

							 Book book2 = bookDao.getBook(bookid);

							 if(!book2.getAvailable()){
								 System.out.println("Book is Not available ...");
								 continue;
							 }

							 // Issue to Book
							 System.out.println("Enter the user id : ");
							 int userid = Integer.parseInt(reader.readLine());

							// User user = userDao.get(userid);

							 LocalDate issueDate = LocalDate.now();
							 System.out.println("Enter the book Date to issue : ");
							 int days = Integer.parseInt(reader.readLine());
							 System.out.println("Enter the book Price : ");
							 int price = Integer.parseInt(reader.readLine());
							 book2.setPriceOfDay(price);
							 int totalPrice = days * book2.getPriceOfDay();

							 LocalDate submitDate = issueDate.plusDays(days);

							 // Let's Create object of issuedBook
							 issuedBook issuedBook1 = new issuedBook();

							 issuedBook1.setBook_id(bookid);
							 issuedBook1.setUser_id(userid);
							 //issuedBook1.setIssued_book_id();
							 issuedBook1.setIssued_date(issueDate);
							 issuedBook1.setSubmit_date(submitDate);
							 issuedBook1.setPenalty_amount(0);
							 issuedBook1.setIssue_for_day(days);
							 issuedBook1.setBook_return(false);
							 issuedBook1.setPrice_total(totalPrice);

							 // save the issued book
                             issuedBookDao.saveIssuedBook(issuedBook1);
							 System.out.println("Book issued successfully...");

							 book2.setAvailable(false);
							 bookDao.updateBook(book2.getId(),book2);

							 System.out.println("------------------------------------------------------------\n");
							 break;

							 case 8:
								 System.out.println("------------------------------------------------------------");
								 System.out.print("Enter Issued Book ID to return: ");
								 int issuedBookId = Integer.parseInt(reader.readLine());
								 boolean isReturned = issuedBookDao.returnBook(issuedBookId);

								 if (isReturned) {
									 System.out.println("Book returned successfully!");
									 System.out.println("------------------------------------------------------------\n");

								 } else {
									 System.out.println("Failed to return book. Check Issued Book ID.");
									 System.out.println("------------------------------------------------------------\n");

								 }

								 break;

								 
								 case 9:
									 System.out.println("---------------------------------------------------------");
									 System.out.println("Enter the book ID : ");
									 int BookIssueId = Integer.parseInt(reader.readLine());

									 issuedBook issuedBook2 = issuedBookDao.getIssuedBooks(BookIssueId);
									 if (issuedBook2 != null) {
										 System.out.println("------------------------------------------------------------");
										 System.out.println("Issued_book ID : "+ issuedBook2.getIssued_book_id());
										 System.out.println("Book ID : "+issuedBook2.getBook_id());
										 System.out.println("Issued_book user_id : "+issuedBook2.getUser_id());
										 System.out.println("Issued_book Date : "+issuedBook2.getIssued_date());
										 System.out.println("Issued_book Price : "+issuedBook2.getPrice_total());
										 System.out.println("Issued_book Penalty Amount : "+issuedBook2.getPenalty_amount());
										 System.out.println("Issued_book For Day : "+issuedBook2.getIssue_for_day());
										 System.out.println("Issued_book Submit Date : "+issuedBook2.getSubmit_date());
										 System.out.println("Issued_book Return book : "+issuedBook2.isBook_return());
										 System.out.println("------------------------------------------------------------\n");
									 } else{
										 System.out.println("Issued book not found!");
									 }
									 break;

					 case 10:
						 System.exit(0);
						 break;
				 }

			 } catch (Exception e) {
				 System.out.println("Error Found: " + e.getMessage());
			 }
		}
	}
}
