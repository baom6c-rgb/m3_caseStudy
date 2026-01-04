package dao;

import model.BorrowRecord;
import java.time.LocalDate;
import java.util.List;

public interface IBorrowDAO {
    void insert(BorrowRecord b);
    List<BorrowRecord> getAll();
    BorrowRecord getById(int id);
    void updateReturnDate(int id, LocalDate date);
    void update(BorrowRecord b);
    int countByBookId(int bookId);
    void delete(int id);
}
