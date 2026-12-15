package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import com.techforge.academy.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String keyword = request.getParameter("keyword");
            keyword = (keyword == null) ? "" : keyword.trim();

            // Empty keyword -> all students; otherwise search by name or course
            List<Student> students = keyword.isEmpty()
                    ? studentDAO.findAll()
                    : studentDAO.search(keyword);

            request.setAttribute("students", students);
            request.setAttribute("keyword", keyword);
            request.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(
                    "Could not read students. Check MySQL, db.properties and the deployed JDBC driver.", e);
        }
    }
}
