package com.techforge.academy.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/session-info")
public class SessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Object name = session == null ? null : session.getAttribute("enquirerName");

        request.setAttribute("cookieName", readVisitorCookie(request));

        request.setAttribute("message", name == null
                ? "No enquiry session. Submit the enquiry form first."
                : "Welcome back, " + name + "!");

        request.getRequestDispatcher("/WEB-INF/views/session.jsp").forward(request, response);
    }

    // The cookie value was URL-encoded in EnquiryServlet, so decode it here.
    private String readVisitorCookie(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return null;
        }
        for (Cookie c : cookies) {
            if ("academyVisitor".equals(c.getName())) {
                return URLDecoder.decode(c.getValue(), StandardCharsets.UTF_8);
            }
        }
        return null;
    }
}
