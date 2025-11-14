<%--    JSP Directive Tags    --%>
<%@ page import="java.util.Date" %>
<%@ page contentType="text/html;charset=UTF-8"%>


<%! // Declaration Tag //
    // a field shared by all requests
    private int counter = 0;

    // a reusable helper method
    public String greetUser(String name) {
        return "Hello, " + name + "!";
    }
%>


<html>
    <head>
        <title>More on JSP Page</title>
    </head>
    <body>
        <%--    A JSP Comment    --%>
        <p>A JSP Expression Tag is used to output the value of a Java expression directly into the response (HTML page).</p>
        <p>Here are some examples:</p>
        <%--    JSP Expresssions    --%>
        <p> - Current Date and Time: <%= new Date() %></p>
        <p> - Sum of two numbers: <%= Math.addExact(5, 6) %></p>
        <p> - Evaluating a Boolean: <%= Math.random() >= 0.5 %></p>

        <%--    Scriptlet Tags    --%>
        <% int number = (int) (Math.random() * 10); %>
        <p>Number Parity:
            <%
                if (number % 2 == 0) {
            %>
                Even
            <%
                } else {
            %>
                Odd
            <%
                }
            %>
        </p>

        <h3>Loop running <%= number %> times:</h3>
        <ul>
            <%
                for (int i = 1; i <= number; i++) {
            %>
            <li>Iteration <%= i %></li>
            <%
                }
            %>
        </ul>


        <p>Counter: <%= ++counter %></p> <!-- increments each request -->
        <p><%= greetUser("Ahmed") %></p>
    </body>
</html>