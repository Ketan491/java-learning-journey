<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Enquiry</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <a href="${pageContext.request.contextPath}/">Home</a>
    <h1>Student Enquiry Form</h1>
    <p class="error">${error}</p>
    <form method="post" action="${pageContext.request.contextPath}/enquiry">
        <label>Name</label><input name="name" required>
        <label>Email</label><input type="email" name="email" required>
        <label>Course</label>
        <select name="course" required>
            <option value="">Select</option>
            <option>Java Full Stack</option><option>Spring Boot</option>
            <option>Angular</option><option>React</option>
        </select>
        <button type="submit">Submit Enquiry</button>
    </form>
    <p class="note">Training demo: this enquiry is stored in session/cookie only, not in MySQL.</p>
</main>
</body>
</html>
