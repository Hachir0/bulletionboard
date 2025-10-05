<%@ page session="true" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<html>
<head>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/dark.css">
    <title>Добавить объявление</title>
</head>
<body>
    <h1>Добавить объявление</h1>
    <form method="post" action="add">
        Заголовок: <input type="text" name="title"><br>
        Текст:<br>
        <textarea name="text" rows="5" cols="40"></textarea><br>
        <input type="submit" value="Опубликовать">
    </form>
</body>
</html>
