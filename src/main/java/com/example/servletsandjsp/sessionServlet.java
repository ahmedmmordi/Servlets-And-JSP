package com.example.servletsandjsp;

import java.io.*;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "sessionServlet", value = "/sessionServlet")
public class sessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Create a session object if it is already not created
        HttpSession session = request.getSession(true);
        // Get the unique session ID
        String sessionID = session.getId();
        // Get session creation time
        Date createTime = new Date(session.getCreationTime());
        // Get last access time of this web page
        Date lastAccessTime = new Date(session.getLastAccessedTime());

        String title;
        String userIDKey = "userID";
        String visitCountKey = "visitCount";

        // Retrieve attributes (if exist)
        Integer visitCount = (Integer) session.getAttribute(visitCountKey);
        String userID = (String) session.getAttribute(userIDKey);

        if (session.isNew() || visitCount == null) {
            // First visit
            title = "Welcome to my website";
            userID = "Ahmed Mordi";
            visitCount = 1;
            session.setAttribute(userIDKey, userID);
            session.setAttribute(visitCountKey, visitCount);
        }
        else {
            // Returning visitor
            title = "Welcome Back to my website";
            visitCount += 1;
            session.setAttribute(visitCountKey, visitCount);
        }

        // Set response content type
        response.setContentType("text/html");

        // Pass data to JSP
        request.setAttribute("title", title);
        request.setAttribute("userID", userID);
        request.setAttribute("visitCount", visitCount);
        request.setAttribute("createTime", createTime);
        request.setAttribute("lastAccessTime", lastAccessTime);
        request.setAttribute("sessionID", sessionID);

        request.getRequestDispatcher("/session.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
