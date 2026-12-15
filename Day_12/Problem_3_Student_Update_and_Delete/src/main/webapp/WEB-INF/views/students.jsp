<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Directory</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <a href="${pageContext.request.contextPath}/">Home</a>
    <h1>Student Directory</h1>

    <c:if test="${param.message == 'saved'}"><p class="success">Student saved successfully.</p></c:if>
    <c:if test="${param.message == 'updated'}"><p class="success">Student updated successfully.</p></c:if>
    <c:if test="${param.message == 'deleted'}"><p class="success">Student deleted successfully.</p></c:if>
    <c:if test="${param.message == 'notfound'}"><p class="error-box">That student was not found. It may have been deleted already.</p></c:if>
    <c:if test="${param.message == 'dberror'}"><p class="error-box">Database error. Please check the MySQL connection and try again.</p></c:if>

    <form class="search-form" method="get" action="${pageContext.request.contextPath}/students">
        <input type="text" name="keyword" value="<c:out value='${keyword}'/>"
               placeholder="Search by name or course">
        <button type="submit">Search</button>
        <c:if test="${not empty keyword}">
            <a href="${pageContext.request.contextPath}/students">Clear</a>
        </c:if>
    </form>

    <c:if test="${not empty keyword}">
        <p class="note">Showing results for "<c:out value="${keyword}"/>": ${students.size()} found.</p>
    </c:if>

    <p><a class="button-link" href="${pageContext.request.contextPath}/student-form">Register Student</a></p>

    <table>
        <thead>
        <tr>
            <th>Student ID</th><th>Full Name</th><th>Email</th><th>Age</th><th>Course</th><th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="student" items="${students}">
            <tr>
                <td><c:out value="${student.studentId}"/></td>
                <td><c:out value="${student.fullName}"/></td>
                <td><c:out value="${student.email}"/></td>
                <td><c:out value="${student.age}"/></td>
                <td><c:out value="${student.course}"/></td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/student-form?id=${student.studentId}">Edit</a>
                    <form class="inline" method="post" action="${pageContext.request.contextPath}/student-delete"
                          onsubmit="return confirm('Delete this student? This cannot be undone.');">
                        <input type="hidden" name="id" value="${student.studentId}">
                        <button type="submit" class="danger">Delete</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty students}">
            <tr><td colspan="6">No student records found.</td></tr>
        </c:if>
        </tbody>
    </table>
</main>
</body>
</html>
