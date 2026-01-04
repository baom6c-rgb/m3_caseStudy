package service;

import model.Stats;
import model.Book;
import java.util.List;

public interface IStatsService {
    Stats getStats();
    List<Book> getTopBooks();
}
