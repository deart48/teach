<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="active" value="links" scope="request"/>
<c:set var="title" value="Связки" scope="request"/>
<%@ include file="_layout_top.jspf" %>

<section>
    <h2>Назначить курс преподавателю</h2>
    <c:choose>
        <c:when test="${empty teachers or empty courses}">
            <p class="muted">Сначала добавьте хотя бы одного преподавателя и один курс.</p>
        </c:when>
        <c:otherwise>
            <form class="row" method="post" action="${pageContext.request.contextPath}/links">
                <input type="hidden" name="action" value="assign"/>
                <select name="teacherId" required>
                    <option value="">— выберите преподавателя —</option>
                    <c:forEach var="t" items="${teachers}">
                        <option value="${t.id}"><c:out value="${t.name}"/> (<c:out value="${t.age}"/> лет)</option>
                    </c:forEach>
                </select>
                <select name="courseId" required>
                    <option value="">— выберите курс —</option>
                    <c:forEach var="c" items="${courses}">
                        <option value="${c.id}"><c:out value="${c.title}"/> (<c:out value="${c.hours}"/> ч.)</option>
                    </c:forEach>
                </select>
                <button type="submit">Назначить</button>
            </form>
        </c:otherwise>
    </c:choose>
</section>

<section>
    <h2>Текущие связки</h2>
    <c:choose>
        <c:when test="${empty teachers}">
            <p class="muted">Преподаватели отсутствуют.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Преподаватель</th>
                    <th>Назначенные курсы</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="t" items="${teachers}">
                    <tr>
                        <td>
                            <strong><c:out value="${t.name}"/></strong><br/>
                            <span class="id"><c:out value="${t.id}"/></span>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${empty t.courses}">
                                    <span class="muted">курсов нет</span>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="c" items="${t.courses}">
                                        <div style="margin-bottom:6px;">
                                            <c:out value="${c.title}"/> (<c:out value="${c.hours}"/> ч.)
                                            <form class="inline" method="post"
                                                  action="${pageContext.request.contextPath}/links">
                                                <input type="hidden" name="action" value="remove"/>
                                                <input type="hidden" name="teacherId" value="${t.id}"/>
                                                <input type="hidden" name="courseId" value="${c.id}"/>
                                                <button type="submit" class="danger">снять</button>
                                            </form>
                                        </div>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</section>

<%@ include file="_layout_bottom.jspf" %>
