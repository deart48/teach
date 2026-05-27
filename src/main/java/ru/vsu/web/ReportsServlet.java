package ru.vsu.web;

import ru.vsu.service.EducationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ReportsServlet", urlPatterns = {"/reports"})
public class ReportsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EducationService service = AppContextListener.service(getServletContext());
        String kind = req.getParameter("kind");
        if (kind == null || kind.isBlank()) {
            kind = "full";
        }
        req.setAttribute("kind", kind);
        req.setAttribute("teachers", service.getAllTeachers());
        req.setAttribute("courses", service.getAllCourses());
        req.getRequestDispatcher("/WEB-INF/jsp/reports.jsp").forward(req, resp);
    }
}
