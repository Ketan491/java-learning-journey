package com.academy.servlet;

import com.academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.regex.Pattern;

@WebServlet("/students/register")
public class StudentServlet extends HttpServlet {
    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private final StudentDAO studentDAO = new StudentDAO();

    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String fullName = value(request, "fullName");
        String email = value(request, "email").toLowerCase();
        String ageText = value(request, "age");
        String course = value(request, "course");
        String error = null;
        int age = -1;
        if (fullName.isBlank() || email.isBlank() || ageText.isBlank() || course.isBlank()) error = "Please complete every field.";
        else if (!EMAIL.matcher(email).matches()) error = "Enter a valid email address.";
        else {
            try { age = Integer.parseInt(ageText); }
            catch (NumberFormatException ex) { error = "Age must be a whole number between 16 and 100."; }
            if (error == null && (age < 16 || age > 100)) error = "Age must be between 16 and 100.";
        }
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("fullName", fullName);
            request.setAttribute("email", email);
            request.setAttribute("age", ageText);
            request.setAttribute("course", course);
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }
        try {
            studentDAO.addStudent(fullName, email, age, course);
            response.sendRedirect(request.getContextPath() + "/students?registered=1");
        } catch (SQLException ex) {
            getServletContext().log("Could not register a student in the academy database.", ex);
            request.setAttribute("error", ex.getSQLState() != null && ex.getSQLState().startsWith("23")
                ? "That email address is already registered." : "Could not save the student. Check the database setup and try again.");
            request.setAttribute("fullName", fullName);
            request.setAttribute("email", email);
            request.setAttribute("age", ageText);
            request.setAttribute("course", course);
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
    private String value(HttpServletRequest request, String key) {
        String value = request.getParameter(key);
        return value == null ? "" : value.trim();
    }
}
