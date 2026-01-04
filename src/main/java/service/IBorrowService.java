package service;

import model.BorrowRecord;
import java.time.LocalDate;
import java.util.List;

public interface IBorrowService {
    void borrowBook(BorrowRecord b);
    List<BorrowRecord> getAllBorrow();
    BorrowRecord getBorrowById(int id);
    void returnBook(int id, LocalDate returnDate);
    void updateBorrow(BorrowRecord updated);
    int countBorrowByBookId(int bookId);
    void deleteBorrow(int id);
}
