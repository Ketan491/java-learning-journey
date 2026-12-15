<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Enquiry Received</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <h1>Enquiry received</h1>
    <p>Thank you, <b>${name}</b>.</p>
    <p>Email: ${email}</p>
    <p>Course: ${course}</p>
    <p>Your name was stored in the HTTP session and a cookie was sent to the browser.</p>
    <p class="note">This enquiry demo does not insert a row into the students database table.</p>
    <a href="${pageContext.request.contextPath}/session-info">Check Session</a>
    |
    <a href="${pageContext.request.contextPath}/student-form">Add Student to Database</a>
    |
    <a href="${pageContext.request.contextPath}/">Home</a>
</main>
</body>
</html>
