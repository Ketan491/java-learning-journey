<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Problem 3 - Student Update and Delete</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <h1>The Tech Forge Academy</h1>
    <h2>Problem 3 - Student Update and Delete</h2>

    <section>
        <h3>Day 13 — Student Enquiry</h3>
        <p>Servlet lifecycle, GET/POST, request forwarding, HTTP session and cookies.</p>
        <a href="${pageContext.request.contextPath}/enquiry">Open Enquiry Form</a>
        |
        <a href="${pageContext.request.contextPath}/session-info">Check Session</a>
    </section>

    <section>
        <h3>Day 14 — Student Directory</h3>
        <p>JSP, EL, JSTL, MVC architecture and JDBC CRUD operations.</p>
        <a href="${pageContext.request.contextPath}/students">Open Student Directory</a>
        |
        <a href="${pageContext.request.contextPath}/student-form">Register Student</a>
    </section>
</main>
</body>
</html>
