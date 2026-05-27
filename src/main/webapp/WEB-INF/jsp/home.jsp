<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="active" value="home" scope="request"/>
<c:set var="title" value="Главная" scope="request"/>
<%@ include file="_layout_top.jspf" %>

<section>
    <h2>Добро пожаловать</h2>
    <p>Это веб-версия системы управления образованием. Консольный интерфейс заменён на сервлеты,
        приложение разворачивается на встроенном Tomcat.</p>
    <p>Доступные разделы:</p>
    <ul>
        <li><a href="${pageContext.request.contextPath}/teachers">Преподаватели</a> — добавить, изменить, удалить, посмотреть список.</li>
        <li><a href="${pageContext.request.contextPath}/courses">Курсы</a> — добавить, изменить, удалить, посмотреть список.</li>
        <li><a href="${pageContext.request.contextPath}/links">Связки</a> — назначать и снимать курсы с преподавателей.</li>
        <li><a href="${pageContext.request.contextPath}/reports">Отчёты</a> — список преподавателей, курсов и полный отчёт.</li>
    </ul>
</section>

<%@ include file="_layout_bottom.jspf" %>
