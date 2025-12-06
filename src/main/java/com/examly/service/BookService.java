package main.java.com.examly.service;

import main.java.com.examly.entity.Book;
import java.util.*;

public interface BookService{
    boolean addBook(Book book);
    List<Book> getAllBooks();
    boolean updateQuantity(int bookId,int nquantity);
    boolean deleteBook(int bookId);
}