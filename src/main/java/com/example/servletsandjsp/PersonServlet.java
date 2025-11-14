package com.example.servletsandjsp;

import java.io.*;

import com.example.servletsandjsp.model.Person;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "PersonServlet", value = "/PersonServlet")
public class PersonServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String firstName = request.getParameter("fName");
        String lastName = request.getParameter("lName");
        Person person = new Person();

        if (firstName != null && lastName != null) {
            person.setFirstName(firstName);
            person.setLastName(lastName);
        }

        request.setAttribute("person", person);
        getServletContext().getRequestDispatcher("/person.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
