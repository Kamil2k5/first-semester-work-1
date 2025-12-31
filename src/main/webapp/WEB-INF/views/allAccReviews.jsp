<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="reviews" scope="request" type="java.util.List"/>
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
            <c:forEach var="review" items="${reviews}">
                <div style="height: 350px; width: 700px; border: 2px gray;
                border: gray solid 2px; background-color: #e0e0e0;
                border-radius: 10px;">
                    <h1 class="price-font">${review.userName}</h1>
                    <h3 class="price-font">${review.mark}</h3>
                    <p class="naming-text">${review.reviewText}</p>
                    <form action="/editReview" method="get">
                        <input name="reviewId" style="display: None;" value="${review.reviewId}"/>
                        <button type="submit">Edit</button>
                    </form>
                </div>
            </c:forEach>
        </div>
        <div>
            <c:forEach var="product" items="${products}">
                <div style="background-color: white; height: 350px; width: 200px;
                display: grid; margin-top: 0px; margin-bottom: 0px;
                border: gray solid 2px; background-color: #e0e0e0;
                border-radius: 10px;">
                    <a href="/productView?id=${product.productId}">
                        <img src="${pageContext.request.contextPath}/image?name=${product.picRef}"/>
                        <p class="price-font">${product.price}</p>
                        <p class="naming-text">${product.name}</p>
                    </a>
                </div>
            </c:forEach>
        </div>
    </div>
</body>
</html>