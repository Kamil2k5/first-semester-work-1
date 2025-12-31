<%@tag description="product" pageEncoding="UTF-8" isELIgnored="false"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@attribute name="product" required="true" type="ru.itis.models.Product" %>
<div class="prod-cont" style="background-color: white;">
    <a href="/productView?id=${product.productId}">
        <img src="${pageContext.request.contextPath}/image?name=${product.picRef}"/>
        <c:if test="${product.inStockCount==0}">
            <p class="price-font">Out of stock</p>
        </c:if>
        <c:if test="${product.inStockCount!=0}">
            <p class="price-font">${product.price}</p>
        </c:if>
        <p class="naming-text">${product.name}</p>
    </a>
</div>
