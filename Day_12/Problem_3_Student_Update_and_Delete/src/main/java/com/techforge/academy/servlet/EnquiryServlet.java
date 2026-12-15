package com.techforge.academy.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/enquiry")
public class EnquiryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/enquiry.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        if (isBlank(name) || isBlank(email) || isBlank(course)) {
            request.setAttribute("error", "Please complete all fields.");
            request.getRequestDispatcher("/WEB-INF/views/enquiry.jsp").forward(request, response);
            return;
        }

        request.getSession().setAttribute("enquirerName", name.trim());

        // Tomcat 11 follows RFC 6265: a cookie value cannot contain spaces, commas,
        // semicolons, quotes or non-ASCII characters. URL-encode the name first
        // (e.g. "Ketan Patil" -> "Ketan+Patil"); SessionServlet decodes it again.
        String safeName = URLEncoder.encode(name.trim(), StandardCharsets.UTF_8);

        Cookie cookie = new Cookie("academyVisitor", safeName);
        cookie.setMaxAge(7 * 24 * 60 * 60);
        cookie.setHttpOnly(true);
        cookie.setPath(request.getContextPath().isEmpty() ? "/" : request.getContextPath());
        response.addCookie(cookie);

        request.setAttribute("name", name.trim());
        request.setAttribute("email", email.trim());
        request.setAttribute("course", course.trim());
        request.getRequestDispatcher("/WEB-INF/views/enquiry-success.jsp").forward(request, response);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
