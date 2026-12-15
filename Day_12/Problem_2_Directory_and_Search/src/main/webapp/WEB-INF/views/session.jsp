<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Session Demo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <h1>Session Demo</h1>
    <p>${message}</p>
    <p>Cookie value (academyVisitor): <b>${empty cookieName ? "not set" : cookieName}</b></p>
    <a href="${pageContext.request.contextPath}/enquiry">Enquiry Form</a>
    |
    <a href="${pageContext.request.contextPath}/student-form">Add Student to Database</a>
</main>
</body>
</html>
