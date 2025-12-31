<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="user" scope="request" type="ru.itis.models.User"/>
<jsp:useBean id="neededProduct" scope="request" type="ru.itis.models.Product"/>
<head>
    <meta charset="UTF-8">
    <title>Catalogue</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <div class="main-cont">
        <form method="post">
            <input name="userName" style="display: None;" value="${user.username}"/>
            <input name="prodId" style="display: None;" value="${neededProduct.productId}"/>
            <select name="mark">
                <option value='1'>1</option>
                <option value='2'>2</option>
                <option value='3'>3</option>
                <option value='4'>4</option>
                <option value='5'>5</option>
            </select>
            <input type="text" name="reviewText"/>
            <button type="submit">Send review</button>
        </form>
        <c:if test="${user.username=='PYT0N1N'}">
            <form action="/productRedactor" method="get">
                <input name="prodId" style="display: None;" value="${neededProduct.productId}"/>
                <button type="submit">Edit product</button>
            </form>
        </c:if>
        <a href="${pageContext.servletContext.contextPath}/catalogue" class="general-text">Catalogue</a>
    </div>
    <script src="/js"></script>
</body>