package com.example.student;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class StudentServlet extends HttpServlet {

    // Handle GET request (optional but IMPORTANT)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        response.getWriter().println("<h2>Add Student Servlet is Working</h2>");
        response.getWriter().println("<a href='" + request.getContextPath() + "/'>Back</a>");
    }

    // Handle POST request (form submit)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        response.setContentType("text/html");

        response.getWriter().println("<h2>Student Added Successfully</h2>");
        response.getWriter().println("<p>Name: " + name + "</p>");
        response.getWriter().println("<p>Email: " + email + "</p>");
        response.getWriter().println(
                "<a href='" + request.getContextPath() + "/'>Back</a>"
        );
    }
}

