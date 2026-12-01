<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>StudentWeb</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; color: #222; }
        a { display: inline-block; margin: 6px 12px 0 0; }
        .info { color: #777; font-size: 13px; margin-top: 30px; }
    </style>
</head>
<body>
    <h1>StudentWeb</h1>
    <p>TP2 - Programmation Web Avancée - MP2-GL</p>

    <a href="students.jsp">Voir students.jsp</a>
    <a href="students">Voir /students (mapping web.xml)</a>

    <p class="info">Page demandée : ${pageContext.request.requestURI}</p>
</body>
</html>
