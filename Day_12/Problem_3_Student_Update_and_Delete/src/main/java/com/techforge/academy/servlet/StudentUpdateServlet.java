package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import com.techforge.academy.model.Student;
import com.techforge.academy.util.StudentValidator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** POST /student-update : validates and updates full_name, email, age and course. */
@WebServlet("/student-update")
public class StudentUpdateServlet extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    // Updates are only allowed through POST. A plain link (GET) just goes back to the list.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.sendRedirect(request.getContextPath() + "/students");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idText = trim(request.getParameter("studentId"));
        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email"));
        String ageText = trim(request.getParameter("age"));
        String course = trim(request.getParameter("course"));

        // 1. Unknown or invalid ID -> friendly message on the list page
        int id;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/students?message=notfound");
            return;
        }

        try {
            if (studentDAO.findById(id) == null) {
                response.sendRedirect(request.getContextPath() + "/students?message=notfound");
                return;
            }

            // 2. Validate the new values
            List<String> errors = StudentValidator.validate(fullName, email, ageText, course);
            if (!errors.isEmpty()) {
                showForm(request, response, errors, idText, fullName, email, ageText, course);
                return;
            }

            // 3. Update with PreparedStatement (inside the DAO), then redirect
            Student student = new Student(id, fullName, email, Integer.parseInt(ageText), course);
            if (studentDAO.update(student)) {
                response.sendRedirect(request.getContextPath() + "/students?message=updated");
            } else {
                response.sendRedirect(request.getContextPath() + "/students?message=notfound");
            }

        } catch (SQLException e) {
            getServletContext().log("Could not update student " + id, e);
            List<String> dbErrors = new ArrayList<>();
            if (StudentValidator.isDuplicate(e)) {
                dbErrors.add("This email already belongs to another student. Please use a different email.");
            } else {
                dbErrors.add("Database error: the student could not be updated. " + e.getMessage());
            }
            showForm(request, response, dbErrors, idText, fullName, email, ageText, course);
        }
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, List<String> errors,
                          String idText, String fullName, String email, String ageText, String course)
            throws ServletException, IOException {
        request.setAttribute("errors", errors);
        request.setAttribute("formId", idText);
        request.setAttribute("formFullName", fullName);
        request.setAttribute("formEmail", email);
        request.setAttribute("formAge", ageText);
        request.setAttribute("formCourse", course);
        request.getRequestDispatcher(StudentFormServlet.FORM_VIEW).forward(request, response);
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
