package controller;

import model.Stats;
import model.Book;
import service.IStatsService;
import service.StatsService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/stats")
public class StatsController extends HttpServlet {

    private IStatsService statsService = new StatsService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Stats stats = statsService.getStats();
        List<Book> top = statsService.getTopBooks();

        req.setAttribute("stats", stats);
        req.setAttribute("topBooks", top);

        req.getRequestDispatcher("/stats/index.jsp").forward(req, resp);
    }
}
