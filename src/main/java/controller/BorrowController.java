package controller;

import model.BorrowRecord;
import service.BookService;
import service.BorrowService;
import service.IBookService;
import service.IBorrowService;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(name = "BorrowController", urlPatterns = {"/borrow", "/borrow/*"})
public class BorrowController extends HttpServlet {

    private final IBorrowService borrowService = new BorrowService();
    private final IBookService bookService = new BookService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null) path = "";

        switch (path) {
            case "":
            case "/":
                showList(req, resp);
                break;

            case "/borrowBook":
                req.setAttribute("books", bookService.getAllBooks());
                req.getRequestDispatcher("/borrowBook.jsp").forward(req, resp);
                break;

            case "/edit":
                int eid = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("borrow", borrowService.getBorrowById(eid));
                req.setAttribute("books", bookService.getAllBooks());
                req.getRequestDispatcher("/editBorrow.jsp").forward(req, resp);
                break;

            case "/returnBook":
                int rid = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("borrow", borrowService.getBorrowById(rid));
                req.getRequestDispatcher("/returnBook.jsp").forward(req, resp);
                break;

            case "/detail":
                int did = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("borrow", borrowService.getBorrowById(did));
                req.getRequestDispatcher("/detail.jsp").forward(req, resp);
                break;

            case "/delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                borrowService.deleteBorrow(delId);
                resp.sendRedirect(req.getContextPath() + "/borrow");
                break;

            default:
                showList(req, resp);
        }
    }

    private void showList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<BorrowRecord> list = borrowService.getAllBorrow();
        req.setAttribute("borrowList", list);
        req.getRequestDispatcher("/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null) path = "";

        switch (path) {

            case "/borrowBook":
                int bookId = Integer.parseInt(req.getParameter("bookId"));
                String name = req.getParameter("borrowerName");
                LocalDate borrowDate = LocalDate.parse(req.getParameter("borrowDate"));
                LocalDate returnDate = req.getParameter("returnDate") == null || req.getParameter("returnDate").isEmpty()
                        ? null : LocalDate.parse(req.getParameter("returnDate"));

                BorrowRecord record = new BorrowRecord(bookId, name, borrowDate, returnDate, false);
                borrowService.borrowBook(record);
                resp.sendRedirect(req.getContextPath() + "/borrow");
                break;

            case "/edit":
                int id = Integer.parseInt(req.getParameter("id"));
                int editBookId = Integer.parseInt(req.getParameter("bookId"));
                String borrowerName = req.getParameter("borrowerName");
                LocalDate bDate = LocalDate.parse(req.getParameter("borrowDate"));
                LocalDate rDate = req.getParameter("returnDate") == null || req.getParameter("returnDate").isEmpty()
                        ? null : LocalDate.parse(req.getParameter("returnDate"));

                BorrowRecord updated = new BorrowRecord(id, editBookId, borrowerName, bDate, rDate, false);
                borrowService.updateBorrow(updated);
                resp.sendRedirect(req.getContextPath() + "/borrow");
                break;

            case "/returnBook":
                int rid = Integer.parseInt(req.getParameter("id"));
                LocalDate ret = LocalDate.parse(req.getParameter("returnDate"));
                borrowService.returnBook(rid, ret);
                resp.sendRedirect(req.getContextPath() + "/borrow");
                break;

            default:
                resp.sendRedirect(req.getContextPath() + "/borrow");
        }
    }
}
