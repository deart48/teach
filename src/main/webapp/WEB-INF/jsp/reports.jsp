<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="active" value="reports" scope="request"/>
<c:set var="title" value="Отчёты" scope="request"/>
<%@ include file="_layout_top.jspf" %>

<section>
    <h2>Тип отчёта</h2>
    <p>
        <a class="${kind eq 'teachers' ? '' : ''}"
           href="${pageContext.request.contextPath}/reports?kind=teachers">Преподаватели</a> |
        <a href="${pageContext.request.contextPath}/reports?kind=courses">Курсы</a> |
        <a href="${pageContext.request.contextPath}/reports?kind=full">Полный отчёт</a>
    </p>
</section>

<c:if test="${kind eq 'teachers'}">
    <section>
        <h2>Преподаватели</h2>
        <c:choose>
            <c:when test="${empty teachers}">
                <p class="muted">Список пуст.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead><tr><th>ID</th><th>ФИО</th><th>Возраст</th></tr></thead>
                    <tbody>
                    <c:forEach var="t" items="${teachers}">
                        <tr>
                            <td class="id"><c:out value="${t.id}"/></td>
                            <td><c:out value="${t.name}"/></td>
                            <td><c:out value="${t.age}"/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </section>
</c:if>

<c:if test="${kind eq 'courses'}">
    <section>
        <h2>Курсы</h2>
        <c:choose>
            <c:when test="${empty courses}">
                <p class="muted">Список пуст.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead><tr><th>ID</th><th>Название</th><th>Часы</th></tr></thead>
                    <tbody>
                    <c:forEach var="c" items="${courses}">
                        <tr>
                            <td class="id"><c:out value="${c.id}"/></td>
                            <td><c:out value="${c.title}"/></td>
                            <td><c:out value="${c.hours}"/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </section>
</c:if>

<c:if test="${kind eq 'full'}">
    <section>
        <h2>Полный отчёт</h2>
        <c:choose>
            <c:when test="${empty teachers}">
                <p class="muted">Преподавателей нет.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="t" items="${teachers}">
                    <div style="margin-bottom:16px;">
                        <strong><c:out value="${t.name}"/></strong>
                        (<c:out value="${t.age}"/> лет)
                        <span class="id">— <c:out value="${t.id}"/></span>
                        <c:choose>
                            <c:when test="${empty t.courses}">
                                <div class="muted">— курсов нет</div>
                            </c:when>
                            <c:otherwise>
                                <ul class="courses">
                                    <c:forEach var="c" items="${t.courses}">
                                        <li><c:out value="${c.title}"/> (<c:out value="${c.hours}"/> ч.)</li>
                                    </c:forEach>
                                </ul>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </section>
</c:if>

<%@ include file="_layout_bottom.jspf" %>
