package service;

import dao.IBookDAO;
import dao.BookDAO;
import model.Book;
import java.util.List;

public class BookService implements IBookService {

    private IBookDAO bookDAO = new BookDAO();

    @Override
    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }

    @Override
    public List<Book> searchBooks(String keyword) {
        return bookDAO.searchBooks(keyword);
    }

    @Override
    public void addBook(Book b) {
        bookDAO.insert(b);
    }

    @Override
    public Book getBookById(int id) {
        return bookDAO.getById(id);
    }

    @Override
    public void updateBook(Book b) {
        bookDAO.update(b);
    }

    @Override
    public void deleteBook(int id) { // UC05
        bookDAO.delete(id);
    }
}
