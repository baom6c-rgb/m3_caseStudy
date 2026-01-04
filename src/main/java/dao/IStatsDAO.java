package dao;

import model.Stats;
import java.util.List;
import model.Book;

public interface IStatsDAO {
    Stats getStats();
    List<Book> getTopBorrowedBooks(int limit);
}
