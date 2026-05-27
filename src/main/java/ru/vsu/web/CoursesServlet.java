package ru.vsu.web;

import ru.vsu.service.EducationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "CoursesServlet", urlPatterns = {"/courses", "/courses/*"})
public class CoursesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EducationService service = AppContextListener.service(getServletContext());
        String path = req.getPathInfo();
        if (path == null || path.equals("/") || path.isEmpty()) {
            req.setAttribute("courses", service.getAllCourses());
            req.getRequestDispatcher("/WEB-INF/jsp/courses.jsp").forward(req, resp);
            return;
        }
        resp.sendError(HttpServletResponse.SC_NOT_FOUND);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EducationService service = AppContextListener.service(getServletContext());
        String action = req.getParameter("action");
        try {
            switch (action == null ? "" : action) {
                case "add" -> service.addCourse(
                        req.getParameter("title"),
                        Integer.parseInt(req.getParameter("hours")));
                case "update" -> service.updateCourse(
                        req.getParameter("id"),
                        req.getParameter("title"),
                        parseNullableInt(req.getParameter("hours")));
                case "delete" -> service.deleteCourse(req.getParameter("id"));
                default -> {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/courses");
        } catch (RuntimeException ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("courses", service.getAllCourses());
            req.getRequestDispatcher("/WEB-INF/jsp/courses.jsp").forward(req, resp);
        }
    }

    private static Integer parseNullableInt(String value) {
        if (value == null || value.isBlank()) return null;
        int parsed = Integer.parseInt(value);
        return parsed == 0 ? null : parsed;
    }
}
