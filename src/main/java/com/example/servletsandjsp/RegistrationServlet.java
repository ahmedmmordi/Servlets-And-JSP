package com.example.servletsandjsp;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "RegistrationServlet", value = "/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("Request Received");

        String email = request.getParameter("theEmail");
        String password = request.getParameter("thePass");
        String confirmPassword = request.getParameter("theConfirmPass");

        System.out.println("User info:");
        System.out.println(" - Email: " + email);
        System.out.println(" - Password: " + password);
        System.out.println(" - Confirmation Password: " + confirmPassword);

        if (!password.equals(confirmPassword)) {
            System.out.println("Passwords do not match");
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<script>alert('Passwords do not match.'); window.location.href='register.jsp';</script>");
        }
        else {
            System.out.println("Registration Successful");
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<script>alert('Registered Successfully'); window.location.href='register.jsp';</script>");
        }
    }
}
