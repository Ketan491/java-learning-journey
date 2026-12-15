<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <a href="${pageContext.request.contextPath}/students">Student Directory</a>
    <h1><c:out value="${empty formId ? 'Student Registration' : 'Update Student'}"/></h1>

    <c:if test="${not empty errors}">
        <div class="error-box">
            <strong>Please fix the following:</strong>
            <ul>
                <c:forEach var="err" items="${errors}">
                    <li><c:out value="${err}"/></li>
                </c:forEach>
            </ul>
        </div>
    </c:if>

    <form method="post"
          action="${pageContext.request.contextPath}${empty formId ? '/student-form' : '/student-update'}">
        <c:if test="${not empty formId}">
            <label>Student ID</label>
            <input type="text" value="<c:out value='${formId}'/>" readonly>
            <input type="hidden" name="studentId" value="<c:out value='${formId}'/>">
        </c:if>

        <label>Full name</label>
        <input name="fullName" value="<c:out value='${formFullName}'/>" maxlength="120" required>

        <label>Email</label>
        <input type="email" name="email" value="<c:out value='${formEmail}'/>" maxlength="150" required>

        <label>Age (16 to 100)</label>
        <input type="number" name="age" value="<c:out value='${formAge}'/>" min="16" max="100" required>

        <label>Course</label>
        <input name="course" value="<c:out value='${formCourse}'/>" maxlength="120" required>

        <button type="submit"><c:out value="${empty formId ? 'Register Student' : 'Update Student'}"/></button>
    </form>
</main>
</body>
</html>
