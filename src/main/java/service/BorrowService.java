package service;

import dao.BorrowDAO;
import dao.IBorrowDAO;
import model.BorrowRecord;

import java.time.LocalDate;
import java.util.List;

public class BorrowService implements IBorrowService {

    private final IBorrowDAO borrowDAO = new BorrowDAO();

    @Override
    public void borrowBook(BorrowRecord b) {
        borrowDAO.insert(b);
    }

    @Override
    public List<BorrowRecord> getAllBorrow() {
        return borrowDAO.getAll();
    }

    @Override
    public BorrowRecord getBorrowById(int id) {
        return borrowDAO.getById(id);
    }

    @Override
    public void returnBook(int id, LocalDate returnDate) {
        borrowDAO.updateReturnDate(id, returnDate);
    }

    @Override
    public void updateBorrow(BorrowRecord b) {
        borrowDAO.update(b);
    }

    @Override
    public int countBorrowByBookId(int bookId) {
        return borrowDAO.countByBookId(bookId);
    }

    @Override
    public void deleteBorrow(int id) {
        borrowDAO.delete(id);
    }
}
