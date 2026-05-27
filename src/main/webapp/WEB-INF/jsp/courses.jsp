<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="active" value="courses" scope="request"/>
<c:set var="title" value="Курсы" scope="request"/>
<%@ include file="_layout_top.jspf" %>

<section>
    <h2>Добавить курс</h2>
    <form class="row" method="post" action="${pageContext.request.contextPath}/courses">
        <input type="hidden" name="action" value="add"/>
        <input type="text" name="title" placeholder="Название курса" required/>
        <input type="number" name="hours" placeholder="Часы" min="1" required/>
        <button type="submit">Добавить</button>
    </form>
</section>

<section>
    <h2>Список курсов</h2>
    <c:choose>
        <c:when test="${empty courses}">
            <p class="muted">Список пуст. Добавьте первый курс.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Название</th>
                    <th>Часы</th>
                    <th>Действия</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="c" items="${courses}">
                    <tr>
                        <td class="id"><c:out value="${c.id}"/></td>
                        <td><c:out value="${c.title}"/></td>
                        <td><c:out value="${c.hours}"/></td>
                        <td>
                            <form class="row" method="post" action="${pageContext.request.contextPath}/courses">
                                <input type="hidden" name="action" value="update"/>
                                <input type="hidden" name="id" value="${c.id}"/>
                                <input type="text" name="title" placeholder="новое название" value="${c.title}"/>
                                <input type="number" name="hours" placeholder="часы" value="${c.hours}" min="0"/>
                                <button type="submit" class="secondary">Сохранить</button>
                            </form>
                            <form class="inline" method="post" action="${pageContext.request.contextPath}/courses"
                                  onsubmit="return confirm('Удалить курс?');">
                                <input type="hidden" name="action" value="delete"/>
                                <input type="hidden" name="id" value="${c.id}"/>
                                <button type="submit" class="danger">Удалить</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</section>

<%@ include file="_layout_bottom.jspf" %>
