package ru.vsu.web;

import ru.vsu.service.EducationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "LinksServlet", urlPatterns = {"/links"})
public class LinksServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EducationService service = AppContextListener.service(getServletContext());
        req.setAttribute("teachers", service.getAllTeachers());
        req.setAttribute("courses", service.getAllCourses());
        req.getRequestDispatcher("/WEB-INF/jsp/links.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EducationService service = AppContextListener.service(getServletContext());
        String action = req.getParameter("action");
        String teacherId = req.getParameter("teacherId");
        String courseId = req.getParameter("courseId");
        try {
            switch (action == null ? "" : action) {
                case "assign" -> service.assignCourseToTeacher(teacherId, courseId);
                case "remove" -> service.removeCourseFromTeacher(teacherId, courseId);
                default -> {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/links");
        } catch (RuntimeException ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("teachers", service.getAllTeachers());
            req.setAttribute("courses", service.getAllCourses());
            req.getRequestDispatcher("/WEB-INF/jsp/links.jsp").forward(req, resp);
        }
    }
}
