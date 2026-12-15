package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/** POST /student-delete : deletes one student by ID. Never deletes through GET. */
@WebServlet("/student-delete")
public class StudentDeleteServlet extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    // A GET link must never delete anything.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setHeader("Allow", "POST");
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                "Delete is only allowed using a POST request.");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String base = request.getContextPath() + "/students?message=";
        String idText = request.getParameter("id");

        int id;
        try {
            id = Integer.parseInt(idText == null ? "" : idText.trim());
        } catch (NumberFormatException e) {
            response.sendRedirect(base + "notfound");
            return;
        }

        try {
            if (studentDAO.delete(id)) {
                response.sendRedirect(base + "deleted");
            } else {
                response.sendRedirect(base + "notfound");   // ID does not exist (maybe already deleted)
            }
        } catch (SQLException e) {
            getServletContext().log("Could not delete student " + id, e);
            response.sendRedirect(base + "dberror");
        }
    }
}
