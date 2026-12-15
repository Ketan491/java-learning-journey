package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("students", studentDAO.findAll());
            request.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(
                    "Could not read students. Check MySQL, db.properties and the deployed JDBC driver.", e);
        }
    }
}
