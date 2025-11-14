<%@ page contentType="text/html;charset=UTF-8"%>
<html>
    <head>
        <title>Cookie Details Page</title>
    </head>
    <body>
        <h1><%= request.getAttribute("title") %></h1>
        <p>Hello, <%= request.getAttribute("userID") %>.</p>
        <p>Number of visits: <%= request.getAttribute("visitCount") %></p>
        <p>Cookies:</p>
            <%
                Cookie[] cookies = (Cookie[]) request.getAttribute("cookies");
                if (cookies != null) {
                    for (Cookie c : cookies) {
            %>
            <p><%= c.getName() %> = <%= c.getValue() %></p>
            <%
                }
            }
            else {
            %>
            <p>No cookies found.</p>
            <%
                }
            %>
        <br>
        <p>First visited at: <%= request.getAttribute("firstVisitTime") %></p>
        <p>Last access time: <%= request.getAttribute("lastAccessTime") %></p>
    </body>
</html>