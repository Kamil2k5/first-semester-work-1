<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="neededProduct" scope="request" type="ru.itis.models.Product"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ProductInfo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <div class="main-container">
        <t:product product="${neededProduct}"/>
        <form method="post">
            <input type="text" name="prodId" style="display: None;" value="${neededProduct.productId}"/>
            <button type="submit">Confirm purchase</button>
        </form>
    </div>
</body>
</html>