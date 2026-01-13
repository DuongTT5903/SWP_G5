<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Import Result</title>
</head>
<body>

<h1>Import Result</h1>

<c:if test="${not empty message}">
    <p style="color:green;">${message}</p>
</c:if>

<c:if test="${not empty errors}">
    <p style="color:red;">Some errors occurred during import:</p>
    <ul>
        <c:forEach var="error" items="${errors}">
            <li>${error}</li>
        </c:forEach>
    </ul>
</c:if>

<a href="team?action=list&class_id=${param.class_id}">← Back to Team List</a>

</body>
</html>
