package model;

public class Stats {
    private int totalBooks;
    private int availableBooks;
    private int unavailableBooks;
    private int totalBorrow;
    private int currentlyBorrowing;
    private int overdueBorrow;

    public Stats(int totalBooks, int availableBooks, int unavailableBooks,
                 int totalBorrow, int currentlyBorrowing, int overdueBorrow) {
        this.totalBooks = totalBooks;
        this.availableBooks = availableBooks;
        this.unavailableBooks = unavailableBooks;
        this.totalBorrow = totalBorrow;
        this.currentlyBorrowing = currentlyBorrowing;
        this.overdueBorrow = overdueBorrow;
    }

    public int getTotalBooks() { return totalBooks; }
    public int getAvailableBooks() { return availableBooks; }
    public int getUnavailableBooks() { return unavailableBooks; }
    public int getTotalBorrow() { return totalBorrow; }
    public int getCurrentlyBorrowing() { return currentlyBorrowing; }
    public int getOverdueBorrow() { return overdueBorrow; }
}
