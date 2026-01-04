package model;

import java.time.LocalDate;

public class BorrowRecord {
    private int id;
    private int bookId;
    private String borrowerName;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private boolean returned;
    private LocalDate dueDate;

    public BorrowRecord() {}

    public BorrowRecord(int id, int bookId, String borrowerName,
                        LocalDate borrowDate, LocalDate returnDate, boolean returned) {
        this.id = id;
        this.bookId = bookId;
        this.borrowerName = borrowerName;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.returned = returned;
    }

    public BorrowRecord(int bookId, String borrowerName,
                        LocalDate borrowDate, LocalDate returnDate, boolean returned) {
        this.bookId = bookId;
        this.borrowerName = borrowerName;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.returned = returned;
    }

    public BorrowRecord(int id, int bookId, String borrowerName,
                        LocalDate borrowDate, LocalDate returnDate) {
        this(id, bookId, borrowerName, borrowDate, returnDate, false);
    }

    public BorrowRecord(int bookId, String borrowerName,
                        LocalDate borrowDate, LocalDate returnDate) {
        this(0, bookId, borrowerName, borrowDate, returnDate, false);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getBorrowerName() { return borrowerName; }
    public void setBorrowerName(String borrowerName) { this.borrowerName = borrowerName; }

    public LocalDate getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return String.format(
                "BorrowRecord{id=%d, bookId=%d, borrower='%s', borrowDate=%s, returnDate=%s, returned=%s, dueDate=%s}",
                id, bookId, borrowerName, borrowDate, returnDate, returned, dueDate
        );
    }
}
