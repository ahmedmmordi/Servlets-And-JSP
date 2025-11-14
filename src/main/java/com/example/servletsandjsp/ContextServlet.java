package com.example.servletsandjsp;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(
    name = "ContextServlet",
    value = "/ContextServlet",
    initParams = {@WebInitParam(name = "servletAnnotationToken", value = "Annotation1$45#^8jf7ge4h")}
)
public class ContextServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String contextAuthToken = getServletContext().getInitParameter("authToken");
        if (contextAuthToken == null) System.out.println("No contextAuthToken provided");
        else System.out.println("AuthToken: " + contextAuthToken);

        String servletAuthToken = getServletConfig().getInitParameter("servletAuthToken");
        if (servletAuthToken == null) System.out.println("No servletAuthToken provided");
        else System.out.println("ServletAuthToken: " + servletAuthToken);

        String servletAnnotationToken = getServletConfig().getInitParameter("servletAnnotationToken");
        if (servletAnnotationToken == null) System.out.println("No servletAnnotationToken provided");
        else System.out.println("ServletAnnotationToken: " + servletAnnotationToken);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
