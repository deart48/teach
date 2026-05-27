package ru.vsu.web;

import ru.vsu.factory.EducationApplicationFactory;
import ru.vsu.service.EducationService;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {

    public static final String SERVICE_ATTRIBUTE = "educationService";

    @Override
    public void contextInitialized(ServletContextEvent event) {
        EducationService service = new EducationApplicationFactory().createService();
        ServletContext ctx = event.getServletContext();
        ctx.setAttribute(SERVICE_ATTRIBUTE, service);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        event.getServletContext().removeAttribute(SERVICE_ATTRIBUTE);
    }

    public static EducationService service(ServletContext ctx) {
        Object value = ctx.getAttribute(SERVICE_ATTRIBUTE);
        if (value instanceof EducationService service) {
            return service;
        }
        throw new IllegalStateException("EducationService не инициализирован");
    }
}
