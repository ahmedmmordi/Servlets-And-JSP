package com.example.servletsandjsp;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "getAtt", value = "/getAtt")
public class getAttServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String firstName = (String) request.getAttribute("UserFirstName");
        String lastName = (String) request.getAttribute("UserLastName");

        if (firstName == null || lastName == null) System.out.println("Info missed.");
        else System.out.println("Full name: " + firstName + " " + lastName);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
