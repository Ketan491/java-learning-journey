package com.academy.servlet;

import com.academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setAttribute("students", studentDAO.getAllStudents());
            request.setAttribute("registered", "1".equals(request.getParameter("registered")));
        } catch (SQLException ex) {
            getServletContext().log("Could not load students from the academy database.", ex);
            request.setAttribute("error", "Could not load students. Check the database setup and try again.");
        }
        request.getRequestDispatcher("/students.jsp").forward(request, response);
    }
}
