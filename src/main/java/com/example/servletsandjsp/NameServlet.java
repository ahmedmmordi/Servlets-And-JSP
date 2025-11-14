package com.example.servletsandjsp;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "NameServlet", value = "/NameServlet")
public class NameServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        System.out.println("From GET.");

        String firstName = request.getParameter("fName");
        String lastName = request.getParameter("lName");

        StringBuilder error = new StringBuilder();

        if (firstName == null &&  lastName == null) {
            System.out.println("Nothing provided.");
            error.append("Nothing provided.");
        }
        else if (firstName == null) {
            System.out.println("First name does not provided.");
            error.append("First name does not provided.");
        }
        else if (lastName == null) {
            System.out.println("Last name does not provided.");
            error.append("Last name does not provided.");
        }
        else System.out.println("Hello, "  + firstName + " " + lastName);

        if (error.isEmpty()) error.append("All provided.");
        String errorMessage = error.toString();
        System.out.println("Final: " + error);

        request.setAttribute("UserFirstName", firstName);
        request.setAttribute("UserLastName", lastName);
        request.setAttribute("errorMessage", errorMessage);

        getServletContext().getRequestDispatcher("/getAtt").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
