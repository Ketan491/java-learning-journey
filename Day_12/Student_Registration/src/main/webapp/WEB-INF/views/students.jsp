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
    <c:if test="${param.message == 'deleted'}"><p class="success">Student deleted successfully.</p></c:if>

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
                          onsubmit="return confirm('Delete this student?');">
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
