package dao;

import model.BorrowRecord;
import util.DBUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BorrowDAO implements IBorrowDAO {

    @Override
    public void insert(BorrowRecord b) {
        String sql = "INSERT INTO borrow (book_id, borrower_name, borrow_date, return_date, returned) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBorrowerName());
            ps.setDate(3, Date.valueOf(b.getBorrowDate()));

            if (b.getReturnDate() != null) {
                ps.setDate(4, Date.valueOf(b.getReturnDate()));
            } else {
                ps.setNull(4, Types.DATE);
            }

            ps.setBoolean(5, b.isReturned());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<BorrowRecord> getAll() {
        List<BorrowRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM borrow ORDER BY id DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BorrowRecord br = new BorrowRecord(
                        rs.getInt("id"),
                        rs.getInt("book_id"),
                        rs.getString("borrower_name"),
                        rs.getDate("borrow_date").toLocalDate(),
                        rs.getDate("return_date") == null ? null : rs.getDate("return_date").toLocalDate(),
                        rs.getBoolean("returned")
                );
                list.add(br);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public BorrowRecord getById(int id) {
        BorrowRecord br = null;
        String sql = "SELECT * FROM borrow WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    br = new BorrowRecord(
                            rs.getInt("id"),
                            rs.getInt("book_id"),
                            rs.getString("borrower_name"),
                            rs.getDate("borrow_date").toLocalDate(),
                            rs.getDate("return_date") == null ? null : rs.getDate("return_date").toLocalDate(),
                            rs.getBoolean("returned")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return br;
    }

    @Override
    public void updateReturnDate(int id, LocalDate date) {
        String sql = "UPDATE borrow SET return_date = ?, returned = TRUE WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(date));
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(BorrowRecord b) {
        String sql = "UPDATE borrow SET borrower_name = ?, borrow_date = ?, return_date = ?, returned = ? WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getBorrowerName());
            ps.setDate(2, Date.valueOf(b.getBorrowDate()));

            if (b.getReturnDate() != null) {
                ps.setDate(3, Date.valueOf(b.getReturnDate()));
            } else {
                ps.setNull(3, Types.DATE);
            }

            ps.setBoolean(4, b.isReturned());
            ps.setInt(5, b.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int countByBookId(int bookId) {
        String sql = "SELECT COUNT(*) FROM borrow WHERE book_id = ?";
        int count = 0;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return count;
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM borrow WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
