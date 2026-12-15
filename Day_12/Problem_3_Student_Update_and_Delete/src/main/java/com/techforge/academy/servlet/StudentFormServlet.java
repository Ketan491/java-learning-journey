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

/**
 * GET  /student-form        -> empty registration form
 * GET  /student-form?id=ID  -> loads one record into the form for editing
 * POST /student-form        -> registers a NEW student (updates go to /student-update)
 */
@WebServlet("/student-form")
public class StudentFormServlet extends HttpServlet {

    static final String FORM_VIEW = "/WEB-INF/views/student-form.jsp";

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idText = request.getParameter("id");

        if (idText != null && !idText.isBlank()) {
            int id;
            try {
                id = Integer.parseInt(idText.trim());
            } catch (NumberFormatException e) {
                // Unknown / invalid ID: go back to the list with a friendly message
                response.sendRedirect(request.getContextPath() + "/students?message=notfound");
                return;
            }

            try {
                Student student = studentDAO.findById(id);
                if (student == null) {
                    response.sendRedirect(request.getContextPath() + "/students?message=notfound");
                    return;
                }
                request.setAttribute("formId", student.getStudentId());
                request.setAttribute("formFullName", student.getFullName());
                request.setAttribute("formEmail", student.getEmail());
                request.setAttribute("formAge", student.getAge());
                request.setAttribute("formCourse", student.getCourse());
            } catch (SQLException e) {
                getServletContext().log("Could not load student " + id, e);
                response.sendRedirect(request.getContextPath() + "/students?message=dberror");
                return;
            }
        }

        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email"));
        String ageText = trim(request.getParameter("age"));
        String course = trim(request.getParameter("course"));

        List<String> errors = StudentValidator.validate(fullName, email, ageText, course);
        if (!errors.isEmpty()) {
            showForm(request, response, errors, fullName, email, ageText, course);
            return;
        }

        try {
            studentDAO.insert(new Student(0, fullName, email, Integer.parseInt(ageText), course));
            response.sendRedirect(request.getContextPath() + "/students?message=saved");
        } catch (SQLException e) {
            getServletContext().log("Could not save student", e);
            List<String> dbErrors = new ArrayList<>();
            if (StudentValidator.isDuplicate(e)) {
                dbErrors.add("This email is already registered. Please use a different email.");
            } else {
                dbErrors.add("Database error: the student could not be saved. " + e.getMessage());
            }
            showForm(request, response, dbErrors, fullName, email, ageText, course);
        }
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, List<String> errors,
                          String fullName, String email, String ageText, String course)
            throws ServletException, IOException {
        request.setAttribute("errors", errors);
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
