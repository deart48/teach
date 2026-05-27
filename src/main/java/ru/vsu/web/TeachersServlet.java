package ru.vsu.web;

import ru.vsu.service.EducationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "TeachersServlet", urlPatterns = {"/teachers", "/teachers/*"})
public class TeachersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EducationService service = AppContextListener.service(getServletContext());
        String path = req.getPathInfo();
        if (path == null || path.equals("/") || path.isEmpty()) {
            req.setAttribute("teachers", service.getAllTeachers());
            req.getRequestDispatcher("/WEB-INF/jsp/teachers.jsp").forward(req, resp);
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
                case "add" -> service.addTeacher(
                        req.getParameter("name"),
                        Integer.parseInt(req.getParameter("age")));
                case "update" -> service.updateTeacher(
                        req.getParameter("id"),
                        req.getParameter("name"),
                        parseNullableInt(req.getParameter("age")));
                case "delete" -> service.deleteTeacher(req.getParameter("id"));
                default -> {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/teachers");
        } catch (RuntimeException ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("teachers", service.getAllTeachers());
            req.getRequestDispatcher("/WEB-INF/jsp/teachers.jsp").forward(req, resp);
        }
    }

    private static Integer parseNullableInt(String value) {
        if (value == null || value.isBlank()) return null;
        int parsed = Integer.parseInt(value);
        return parsed == 0 ? null : parsed;
    }
}
