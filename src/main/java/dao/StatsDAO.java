package dao;

import model.Book;
import model.Stats;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StatsDAO implements IStatsDAO {

    @Override
    public Stats getStats() {

        String sqlTotalBooks = "SELECT COUNT(*) FROM book";
        String sqlAvailableBooks = "SELECT COUNT(*) FROM book WHERE available = 1";
        String sqlTotalBorrow = "SELECT COUNT(*) FROM borrow";
        String sqlCurrentlyBorrowing = "SELECT COUNT(*) FROM borrow WHERE return_date IS NULL";
        String sqlOverdue = "SELECT COUNT(*) FROM borrow WHERE return_date IS NULL AND borrow_date < DATE_SUB(CURDATE(), INTERVAL 14 DAY)";

        int totalBooks = 0, availableBooks = 0, totalBorrow = 0, currentlyBorrowing = 0, overdue = 0;

        try (Connection conn = DBUtil.getConnection()) {

            ResultSet rs = conn.createStatement().executeQuery(sqlTotalBooks);
            if (rs.next()) totalBooks = rs.getInt(1);

            rs = conn.createStatement().executeQuery(sqlAvailableBooks);
            if (rs.next()) availableBooks = rs.getInt(1);

            rs = conn.createStatement().executeQuery(sqlTotalBorrow);
            if (rs.next()) totalBorrow = rs.getInt(1);

            rs = conn.createStatement().executeQuery(sqlCurrentlyBorrowing);
            if (rs.next()) currentlyBorrowing = rs.getInt(1);

            rs = conn.createStatement().executeQuery(sqlOverdue);
            if (rs.next()) overdue = rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new Stats(
                totalBooks,
                availableBooks,
                totalBooks - availableBooks,
                totalBorrow,
                currentlyBorrowing,
                overdue
        );
    }


    @Override
    public List<Book> getTopBorrowedBooks(int limit) {

        String sql =
                "SELECT b.id, b.title, b.author, b.publish_year, b.category, b.available, COUNT(*) AS countBorrow " +
                        "FROM borrow br " +
                        "JOIN book b ON br.book_id = b.id " +
                        "GROUP BY br.book_id " +
                        "ORDER BY countBorrow DESC " +
                        "LIMIT ?";

        List<Book> list = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Book b = new Book();
                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPublishYear(rs.getInt("publish_year"));
                b.setCategory(rs.getString("category"));
                b.setAvailable(rs.getBoolean("available"));

                list.add(b);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
