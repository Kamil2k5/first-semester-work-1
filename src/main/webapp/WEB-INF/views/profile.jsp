<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="user" scope="request" type="ru.itis.models.User"/>
<head>
    <meta charset="UTF-8">
    <title>Catalogue</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <div class="main-container">
        <h1 class="header-text">${user.username}</h1>
        <h3 class="general-text">Email: ${user.email}</h3>
        <a href="${pageContext.servletContext.contextPath}/login" class="general-text">Change account</a>
        <a href="${pageContext.servletContext.contextPath}/catalogue" class="general-text">Catalogue</a>
        <form action="/allAccountReviews" method="post">
            <button type="submit">See my reviews</button>
        </form>
        <c:if test="${user.username=='PYT0N1N'}">
            <form action="/productCreator" method="get">
                <button type="submit">Create new product position</button>
            </form>
            <form action="/allPurchases" method="post">
                <button type="submit">View all purchases</button>
            </form>
        </c:if>
    </div>
</body>