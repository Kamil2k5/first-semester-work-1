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
    <form method="post">
        <input name="prodId" style="display: None;" value="${neededProduct.productId}"/>
        <input name="price" type="text" placeholder="Price..." value="${neededProduct.price}"/>
        <input name="inStockCount" type="text" placeholder="In stock count..." value="${neededProduct.inStockCount}"/>
        <button type="submit">Update product position</button>
    </form>
</body>