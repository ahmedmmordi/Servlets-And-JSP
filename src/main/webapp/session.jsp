<%@ page contentType="text/html;charset=UTF-8"%>
<html>
    <head>
        <title>Session Details Page</title>
    </head>
    <body>
        <h1><%= request.getAttribute("title") %></h1>
        <p>Hello, <%= request.getAttribute("userID") %>.</p>
        <p>Number of visits: <%= request.getAttribute("visitCount") %></p>
        <p>Session created at: <%= request.getAttribute("createTime") %></p>
        <p>Session ID: <%= request.getAttribute("sessionID") %></p>
        <p>Last access time: <%= request.getAttribute("lastAccessTime") %></p>
    </body>
</html>