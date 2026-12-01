<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Student list</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; color: #222; }
        h2 { font-size: 18px; margin-top: 28px; border-bottom: 1px solid #ddd; padding-bottom: 4px; }
        .warning { color: #b00; }
        .info { color: #777; font-size: 13px; margin-top: 30px; }
    </style>
</head>
<body>
    <h1>Student list</h1>

    <%-- Bonus Q1 : valeur du paramètre name avec EL --%>
    <h2>1. Paramètre name (EL)</h2>
    <p>\${param.name} = ${param.name}</p>

    <%-- Bonus Q2 : c:if + empty, puis c:out --%>
    <h2>2. c:if / c:out</h2>
    <c:if test="${empty param.name}">
        <p class="warning">Aucun nom reçu. Essayez /students?name=Ali</p>
    </c:if>
    <c:if test="${not empty param.name}">
        <p>Bonjour <c:out value="${param.name}"/> !</p>
    </c:if>

    <%-- Bonus Q3 : c:forEach de 1 à 5, puis c:set --%>
    <h2>3. c:forEach / c:set</h2>
    <p>
        <c:forEach var="i" begin="1" end="5">${i} </c:forEach>
    </p>
    <c:set var="section" value="GL"/>
    <p>Variable section (c:set) = ${section}</p>

    <p class="info">Page demandée : ${pageContext.request.requestURI}</p>
</body>
</html>
