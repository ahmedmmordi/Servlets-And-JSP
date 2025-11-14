package com.example.servletsandjsp;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "PresidentServlet", value = "/presidents")
public class PresidentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
         System.out.println("Forwarding.");
         getServletContext().getRequestDispatcher("/presidents.jsp").forward(request, response); // Forwarding Request

         // System.out.println("Redirecting.");
         // response.sendRedirect("https://www.google.com");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
