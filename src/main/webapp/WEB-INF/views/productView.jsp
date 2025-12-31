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
        <div class="review-cont">
            <h3 class="general-text" style="font-size: 22px;">Product name: ${neededProduct.name}</h3>
            <h3 class="general-text" style="font-size: 22px;">Gender: ${neededProduct.gender}</h3>
            <h3 class="general-text" style="font-size: 22px;">Age: ${neededProduct.age}</h3>
            <h3 class="general-text" style="font-size: 22px;">Size: ${neededProduct.size}</h3>
            <h3 class="general-text" style="font-size: 22px;">Price: ${neededProduct.price}</h3>
            <h3 class="general-text" style="font-size: 22px;">Category: ${neededProduct.category}</h3>
            <h3 class="general-text" style="font-size: 22px;">In stock: ${neededProduct.inStockCount}</h3>
        </div>
        <form action="/productReview" method="post">
            <input name="product_id" type="text" style="display: None;" value=${neededProduct.productId}></input>
            <input name="inc" type="text" style="display: None;" value=${neededProduct.productId}></input>
            <button type="submit" class="dir-button" style="margin-left: 30px;">Reviews</button>
        </form>
        <form action="/productPurchase" method="get">
            <input name="prodId" type="text" style="display: None;" value=${neededProduct.productId}></input>
            <button type="submit" class="dir-button">Buy</button>
        </form>
    </div>
</body>
</html>