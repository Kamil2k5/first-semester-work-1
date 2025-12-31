<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="neededProduct" scope="request" type="ru.itis.models.Product"/>
<jsp:useBean id="reviews" scope="request" type="java.util.List"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ProductInfo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <div class="prod-info-cont">
        <div class="prod-cont-view">
            <img src="${pageContext.request.contextPath}/image?name=${neededProduct.picRef}"/>
            <c:if test="${neededProduct.ratingCount=='0'}">
                <h1 class="price-font">Rating 0</h1>
            </c:if>
            <c:if test="${neededProduct.ratingCount!='0'}">
                <h1 class="price-font">Rating ${neededProduct.ratingSum/neededProduct.ratingCount}</h1>
            </c:if>
            <a href="${pageContext.servletContext.contextPath}/catalogue" class="price-font">Catalogue</a>
        </div>
        <div class="review-cont"  style="margin-top: 20px; margin-bottom: 20px;">
            <c:forEach var="rev" items="${reviews}">
                <t:review review="${rev}"/>
            </c:forEach>
        </div>
        <div>
            <form action="/createReview" method="get">
                <input name="product_id" style="display: None;" value="${neededProduct.productId}"/>
                <button type="submit" class="dir-button" style="margin-left: 30px;">Create review</button>
            </form>
        </div>
    </div>
    <div class="button-cont">
        <form method="post">
            <input name="inc" style="display: None;" value="dec"/>
            <input name="product_id" style="display: None;" value="${neededProduct.productId}"/>
            <button type="submit" class="dir-button">Back</button>
        </form>
        <form method="post">
            <input name="inc" style="display: None;" value="inc"/>
            <input name="product_id" style="display: None;" value="${neededProduct.productId}"/>
            <button type="submit" class="dir-button">Forward</button>
        </form>
    </div>
</body>
</html>