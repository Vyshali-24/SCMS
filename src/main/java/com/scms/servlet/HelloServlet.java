package com.scms.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>Welcome to Student Course Management System!</h2>");
        out.println("<p><a href='index.jsp'>Go back to Registration Form</a></p>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String course = request.getParameter("course");

        out.println("<h2>Registration Successful!</h2>");
        out.println("<p>Student Name: " + name + "</p>");
        out.println("<p>Course: " + course + "</p>");
        out.println("<p><a href='index.jsp'>Register Another Student</a></p>");
    }
}
