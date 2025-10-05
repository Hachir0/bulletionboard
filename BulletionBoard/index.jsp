<%@ page import="java.util.*, main.board.Post" %>
<%@ page session="true" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<html>
<head>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/dark.css">
    <title>Доска объявлений</title>
</head>
<body>
    <h1>Доска объявлений</h1>

    <%
        String user = (String) session.getAttribute("user");
        if (user == null) {
    %>
        <a class="link" href="<%= request.getContextPath() %>/login.jsp">Войти в систему</a>
    <% } else { %>
        <a class="link" href="<%= request.getContextPath() %>/logout">Выйти из системы</a> |
        <a class="link" href="<%= request.getContextPath() %>/addPost.jsp">Добавить объявление</a>
    <% } %>

    <hr>
    <%
        List<Post> posts = (List<Post>) request.getAttribute("posts");
        if (posts != null) {
            for (Post p : posts) {
    %>
        <div class="post">
            <h2 class="title"><%= p.getTitle() %></h2>
            <p class="text"><%= p.getText() %></p>
            <small>Автор: <%= p.getAuthor() %>, <%= p.getTime() %></small>
            
            <% if (user != null && user.equals(p.getAuthor())) { %>
                | <a class="link" href="delete?id=<%= p.getId() %>">Удалить</a>
            <% } %>
        </div>
        <hr>
    <%
            }
        }
    %>
</body>
</html> 