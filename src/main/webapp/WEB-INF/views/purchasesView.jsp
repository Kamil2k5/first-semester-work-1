<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="purchases" scope="request" type="java.util.List"/>
<jsp:useBean id="products" scope="request" type="java.util.List"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ProductInfo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <div class="prod-info-cont-2" style="margin-top: 0px; margin-bottom: 0px; padding: 0px; display: inline-block;">
        <div>
            <c:forEach var="purchase" items="${purchases}">
                <t:purchase purchase="${purchase}"/>
            </c:forEach>
        </div>
        <div>
            <c:forEach var="product" items="${products}">
                <t:product product="${product}"/>
            </c:forEach>
        </div>
    </div>
    <div class="button-cont">
        <form method="post">
            <input name="inc" style="display: None;" value="dec"/>
            <button type="submit" class="dir-button">Back</button>
        </form>
        <form method="post">
            <input name="inc" style="display: None;" value="inc"/>
            <button type="submit" class="dir-button">Forward</button>
        </form>
    </div>
</body>
</html>