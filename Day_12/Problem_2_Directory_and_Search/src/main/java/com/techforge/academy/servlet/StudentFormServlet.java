package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import com.techforge.academy.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Problem 1 - Academy Student Registration.
 * GET  /student-form        -> show empty registration form
 * GET  /student-form?id=5   -> show form filled for editing
 * POST /student-form        -> read values with getParameter(), validate,
 *                              save using StudentDAO, then redirect to the list.
 */
@WebServlet("/student-form")
public class StudentFormServlet extends HttpServlet {

    private static final int MIN_AGE = 16;
    private static final int MAX_AGE = 100;
    private static final String FORM_VIEW = "/WEB-INF/views/student-form.jsp";

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idText = request.getParameter("id");

        if (idText != null && !idText.isBlank()) {
            try {
                int id = Integer.parseInt(idText.trim());
                Student student = studentDAO.findById(id);
                if (student == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Student not found.");
                    return;
                }
                request.setAttribute("formId", student.getStudentId());
                request.setAttribute("formFullName", student.getFullName());
                request.setAttribute("formEmail", student.getEmail());
                request.setAttribute("formAge", student.getAge());
                request.setAttribute("formCourse", student.getCourse());
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid student ID.");
                return;
            } catch (SQLException e) {
                throw new ServletException("Could not load student for editing.", e);
            }
        }

        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // 1. Read all values using request.getParameter()
        String idText = trim(request.getParameter("studentId"));
        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email"));
        String ageText = trim(request.getParameter("age"));
        String course = trim(request.getParameter("course"));
        boolean isUpdate = !idText.isEmpty();

        // 2. Validate required values and age (16-100)
        List<String> errors = new ArrayList<>();

        if (fullName.isEmpty()) {
            errors.add("Full name is required.");
        } else if (fullName.length() > 120) {
            errors.add("Full name must be 120 characters or less.");
        }

        if (email.isEmpty()) {
            errors.add("Email is required.");
        } else if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            errors.add("Please enter a valid email address.");
        } else if (email.length() > 150) {
            errors.add("Email must be 150 characters or less.");
        }

        if (course.isEmpty()) {
            errors.add("Course is required.");
        } else if (course.length() > 120) {
            errors.add("Course must be 120 characters or less.");
        }

        int age = 0;
        if (ageText.isEmpty()) {
            errors.add("Age is required.");
        } else {
            try {
                age = Integer.parseInt(ageText);
                if (age < MIN_AGE || age > MAX_AGE) {
                    errors.add("Age must be between " + MIN_AGE + " and " + MAX_AGE + ".");
                }
            } catch (NumberFormatException e) {
                errors.add("Age must be a whole number.");
            }
        }

        int studentId = 0;
        if (isUpdate) {
            try {
                studentId = Integer.parseInt(idText);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid student ID.");
                return;
            }
        }

        if (!errors.isEmpty()) {
            showForm(request, response, errors, idText, fullName, email, ageText, course);
            return;
        }

        // 3. Save using StudentDAO (PreparedStatement is used inside the DAO)
        try {
            Student student = new Student(studentId, fullName, email, age, course);

            if (isUpdate) {
                if (!studentDAO.update(student)) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "No student was updated. Check the ID.");
                    return;
                }
            } else {
                studentDAO.insert(student);
            }

            // 4. After success, redirect to the student list (stops double-saving on refresh)
            response.sendRedirect(request.getContextPath() + "/students?message=saved");

        } catch (SQLException e) {
            getServletContext().log("Could not save student", e);

            List<String> dbErrors = new ArrayList<>();
            if (isDuplicate(e)) {
                dbErrors.add("This email is already registered. Please use a different email.");
            } else {
                dbErrors.add("Database error: the student could not be saved. " + e.getMessage());
            }
            showForm(request, response, dbErrors, idText, fullName, email, ageText, course);
        }
    }

    // MySQL error 1062 = duplicate entry for a UNIQUE key (our unique email).
    private boolean isDuplicate(SQLException e) {
        return e.getErrorCode() == 1062 || "23000".equals(e.getSQLState());
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, List<String> errors,
                          String idText, String fullName, String email, String ageText, String course)
            throws ServletException, IOException {
        request.setAttribute("errors", errors);
        request.setAttribute("formId", idText.isEmpty() ? null : idText);
        request.setAttribute("formFullName", fullName);
        request.setAttribute("formEmail", email);
        request.setAttribute("formAge", ageText);
        request.setAttribute("formCourse", course);
        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
