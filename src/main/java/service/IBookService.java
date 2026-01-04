package service;

import model.Book;
import java.util.List;

public interface IBookService {
    List<Book> getAllBooks();
    List<Book> searchBooks(String keyword);
    void addBook(Book b);
    Book getBookById(int id);   // đây là service, vẫn gọi getBookById()
    void updateBook(Book b);
    void deleteBook(int id);
}
