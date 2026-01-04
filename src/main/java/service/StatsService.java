package service;

import dao.IStatsDAO;
import dao.StatsDAO;
import model.Stats;
import model.Book;
import java.util.List;

public class StatsService implements IStatsService {

    private IStatsDAO statsDAO = new StatsDAO();

    @Override
    public Stats getStats() {
        return statsDAO.getStats();
    }

    @Override
    public List<Book> getTopBooks() {
        return statsDAO.getTopBorrowedBooks(5);
    }
}
