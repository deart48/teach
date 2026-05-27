<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="active" value="teachers" scope="request"/>
<c:set var="title" value="Преподаватели" scope="request"/>
<%@ include file="_layout_top.jspf" %>

<section>
    <h2>Добавить преподавателя</h2>
    <form class="row" method="post" action="${pageContext.request.contextPath}/teachers">
        <input type="hidden" name="action" value="add"/>
        <input type="text" name="name" placeholder="ФИО" required/>
        <input type="number" name="age" placeholder="Возраст" min="1" max="120" required/>
        <button type="submit">Добавить</button>
    </form>
</section>

<section>
    <h2>Список преподавателей</h2>
    <c:choose>
        <c:when test="${empty teachers}">
            <p class="muted">Список пуст. Добавьте первого преподавателя.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>ФИО</th>
                    <th>Возраст</th>
                    <th>Курсы</th>
                    <th>Действия</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="t" items="${teachers}">
                    <tr>
                        <td class="id"><c:out value="${t.id}"/></td>
                        <td><c:out value="${t.name}"/></td>
                        <td><c:out value="${t.age}"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${empty t.courses}">
                                    <span class="muted">нет</span>
                                </c:when>
                                <c:otherwise>
                                    <ul class="courses">
                                        <c:forEach var="c" items="${t.courses}">
                                            <li><c:out value="${c.title}"/> (<c:out value="${c.hours}"/> ч.)</li>
                                        </c:forEach>
                                    </ul>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <form class="row" method="post" action="${pageContext.request.contextPath}/teachers">
                                <input type="hidden" name="action" value="update"/>
                                <input type="hidden" name="id" value="${t.id}"/>
                                <input type="text" name="name" placeholder="новое имя" value="${t.name}"/>
                                <input type="number" name="age" placeholder="возраст" value="${t.age}" min="0" max="120"/>
                                <button type="submit" class="secondary">Сохранить</button>
                            </form>
                            <form class="inline" method="post" action="${pageContext.request.contextPath}/teachers"
                                  onsubmit="return confirm('Удалить преподавателя?');">
                                <input type="hidden" name="action" value="delete"/>
                                <input type="hidden" name="id" value="${t.id}"/>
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
