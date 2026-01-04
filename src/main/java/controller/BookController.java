package controller;

import model.Book;
import service.IBookService;
import service.BookService;
import service.IBorrowService;
import service.BorrowService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/books/*")
public class BookController extends HttpServlet {

    private IBookService bookService = new BookService();
    private IBorrowService borrowService = new BorrowService();   // ✅ để đếm số lượt mượn

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String path = req.getPathInfo();

        if (path == null || "/".equals(path)) {
            listBooks(req, resp);
            return;
        }

        switch (path) {

            case "/add":
                req.getRequestDispatcher("/book/add.jsp").forward(req, resp);
                break;

            case "/edit":
                showEditForm(req, resp);
                break;

            case "/delete":
                showDeleteConfirm(req, resp);
                break;

            case "/detail":        // ✅ THÊM VIEW CHI TIẾT
                showDetail(req, resp);
                break;

            default:
                listBooks(req, resp);
        }
    }

    private void listBooks(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String keyword = req.getParameter("keyword");
        List<Book> books = (keyword != null && !keyword.isEmpty())
                ? bookService.searchBooks(keyword)
                : bookService.getAllBooks();

        req.setAttribute("books", books);
        req.setAttribute("keyword", keyword);
        req.getRequestDispatcher("/book/list.jsp").forward(req, resp);
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        Book book = bookService.getBookById(id);

        req.setAttribute("book", book);
        req.getRequestDispatcher("/book/edit.jsp").forward(req, resp);
    }

    private void showDetail(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        Book book = bookService.getBookById(id);

        // ✅ Đếm số lượt mượn
        int borrowCount = borrowService.countBorrowByBookId(id);

        req.setAttribute("book", book);
        req.setAttribute("borrowCount", borrowCount);

        req.getRequestDispatcher("/book/detail.jsp").forward(req, resp);
    }

    private void deleteBook(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        bookService.deleteBook(id);

        resp.sendRedirect(req.getContextPath() + "/books");
    }

    private void showDeleteConfirm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idStr = req.getParameter("id");
        if (idStr == null) {
            resp.sendRedirect(req.getContextPath() + "/books");
            return;
        }

        int id = Integer.parseInt(idStr);
        Book book = bookService.getBookById(id);

        req.setAttribute("book", book);
        req.getRequestDispatcher("/book/delete.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String path = req.getPathInfo();

        switch (path) {

            case "/add":
                addBook(req, resp);
                break;

            case "/edit":
                updateBook(req, resp);
                break;

            case "/delete":
                deleteBook(req, resp);
                break;

            default:
                resp.sendRedirect(req.getContextPath() + "/books");
        }
    }

    private void addBook(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String title = req.getParameter("title");
        String author = req.getParameter("author");
        int publishYear = Integer.parseInt(req.getParameter("publishYear"));
        String category = req.getParameter("category");
        String description = req.getParameter("description");   // ✅ NEW

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublishYear(publishYear);
        book.setCategory(category);
        book.setDescription(description);                       // ✅ NEW
        book.setAvailable(true);

        bookService.addBook(book);

        resp.sendRedirect(req.getContextPath() + "/books");
    }

    private void updateBook(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        int publishYear = Integer.parseInt(req.getParameter("publishYear"));
        String category = req.getParameter("category");
        boolean available = "on".equals(req.getParameter("available"));
        String description = req.getParameter("description");   // ✅ NEW

        Book book = new Book(id, title, author, publishYear, category, available);
        book.setDescription(description);                       // ✅ NEW

        bookService.updateBook(book);

        resp.sendRedirect(req.getContextPath() + "/books");
    }
}
