package dao;

import model.Book;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO implements IBookDAO {

    private static final String INSERT_BOOK_SQL =
            "INSERT INTO book (title, author, publish_year, category, available, description) VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SELECT_BOOK_BY_ID =
            "SELECT * FROM book WHERE id = ?";

    private static final String SELECT_ALL_BOOKS =
            "SELECT * FROM book";

    private static final String SEARCH_BOOKS_SQL =
            "SELECT * FROM book WHERE title LIKE ? OR author LIKE ?";

    private static final String UPDATE_BOOK_SQL =
            "UPDATE book SET title=?, author=?, publish_year=?, category=?, available=?, description=? WHERE id=?";

    private static final String DELETE_BOOK_SQL =
            "DELETE FROM book WHERE id=?";

    private static final String COUNT_BORROW_SQL =
            "SELECT COUNT(*) FROM borrow WHERE book_id = ?";


    @Override
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_BOOKS)) {

            while (rs.next()) {
                books.add(extractBookFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    @Override
    public Book getById(int id) {
        Book book = null;
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BOOK_BY_ID)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    book = extractBookFromResultSet(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return book;
    }

    @Override
    public List<Book> searchBooks(String keyword) {
        List<Book> books = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SEARCH_BOOKS_SQL)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(extractBookFromResultSet(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    @Override
    public void insert(Book book) {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_BOOK_SQL)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishYear());
            ps.setString(4, book.getCategory());
            ps.setBoolean(5, book.isAvailable());
            ps.setString(6, book.getDescription());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Book book) {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_BOOK_SQL)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishYear());
            ps.setString(4, book.getCategory());
            ps.setBoolean(5, book.isAvailable());
            ps.setString(6, book.getDescription());
            ps.setInt(7, book.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_BOOK_SQL)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int countBorrowByBookId(int bookId) {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(COUNT_BORROW_SQL)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Book extractBookFromResultSet(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setPublishYear(rs.getInt("publish_year"));
        book.setCategory(rs.getString("category"));
        book.setAvailable(rs.getBoolean("available"));
        book.setDescription(rs.getString("description"));   // ✅ lấy thêm mô tả
        return book;
    }

}
