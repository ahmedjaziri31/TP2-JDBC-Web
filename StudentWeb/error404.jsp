<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur 404</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; color: #222; }
        h1 { color: #b00; }
    </style>
</head>
<body>
    <h1>Erreur 404 - Page introuvable</h1>
    <p>La page demandée n'existe pas :
        <b>${requestScope['javax.servlet.error.request_uri']}</b></p>
    <a href="${pageContext.request.contextPath}/">Retour à l'accueil</a>
</body>
</html>
