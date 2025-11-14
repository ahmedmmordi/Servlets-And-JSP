package com.example.servletsandjsp;

import java.io.*;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "cookieServlet", value = "/cookieServlet")
public class cookieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Delete all cookies
        Cookie[] cookies = request.getCookies();
//        if (cookies != null) { // Uncomment them to reset the cookies
//            for (Cookie c : cookies) {
//                c.setValue("");
//                c.setMaxAge(0);
//                c.setPath("/");
//                response.addCookie(c);
//            }
//        }

        // Cookie keys
        String userIDKey = "userID";
        String visitCountKey = "visitCount";
        String firstVisitKey = "firstVisitTime";

        String title;
        String userID = null;
        int visitCount = 0;
        String firstVisitTime = null;

        // Retrieve cookies from request
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals(userIDKey)) {
                    userID = URLDecoder.decode(c.getValue(), StandardCharsets.UTF_8);
                }
                else if (c.getName().equals(visitCountKey)) {
                    try {
                        visitCount = Integer.parseInt(c.getValue());
                    }
                    catch (NumberFormatException e) {
                        visitCount = 0; // Fallback if corrupted
                    }
                }
                else if (c.getName().equals(firstVisitKey)) {
                    firstVisitTime = URLDecoder.decode(c.getValue(), StandardCharsets.UTF_8);
                }
            }
        }

        // Determine if it's a first visit or a return visit
        if (userID == null) {
            // First visit
            title = "Welcome to my website";
            userID = "Ahmed Mordi";
            visitCount = 1;
            firstVisitTime = new Date().toString();

            // Encode the first visit time to remove spaces
            String encodedUserID = URLEncoder.encode(userID, StandardCharsets.UTF_8);
            String encodedTime = URLEncoder.encode(firstVisitTime, StandardCharsets.UTF_8);

            // Create cookies
            Cookie userCookie = new Cookie(userIDKey, encodedUserID);
            Cookie visitCookie = new Cookie(visitCountKey, String.valueOf(visitCount));
            Cookie firstVisitCookie = new Cookie(firstVisitKey, encodedTime);

            // Set cookies to live for 1 day (in seconds)
            int expiry = 24 * 60 * 60;
            userCookie.setMaxAge(expiry);
            visitCookie.setMaxAge(expiry);
            firstVisitCookie.setMaxAge(expiry);

            // Add cookies to response
            response.addCookie(userCookie);
            response.addCookie(visitCookie);
            response.addCookie(firstVisitCookie);
        }
        else {
            // Returning visitor
            title = "Welcome Back to my website";
            visitCount++;

            // Update the visit count cookie
            Cookie visitCookie = new Cookie(visitCountKey, String.valueOf(visitCount));
            visitCookie.setMaxAge(24 * 60 * 60);
            response.addCookie(visitCookie);
        }

        // Set response type
        response.setContentType("text/html");

        // Pass data to JSP
        request.setAttribute("title", title);
        request.setAttribute("userID", userID);
        request.setAttribute("visitCount", visitCount);
        request.setAttribute("cookies", request.getCookies());
        request.setAttribute("firstVisitTime", firstVisitTime);
        request.setAttribute("lastAccessTime", new Date());

        request.getRequestDispatcher("/cookie.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
