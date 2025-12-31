<%@tag description="pic" pageEncoding="UTF-8" isELIgnored="false"%>
<div>
    <img src="${pageContext.request.contextPath}/image?name=${product.picRef}"/>
    <p class="price-font">${product.price}</p>
    <p class="naming-text">${product.name}</p>
</div>