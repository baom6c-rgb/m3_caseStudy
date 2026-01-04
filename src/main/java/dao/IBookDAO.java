package dao;

import model.Book;
import java.util.List;

public interface IBookDAO {
    List<Book> getAllBooks();
    List<Book> searchBooks(String keyword);
    void insert(Book b);
    Book getById(int id);
    void update(Book b);
    void delete(int id);
    int countBorrowByBookId(int bookId);
}
