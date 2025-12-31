<%@tag description="product" pageEncoding="UTF-8" isELIgnored="false"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@attribute name="purchase" required="true" type="ru.itis.models.Purchase" %>
<div class="prod-cont" style="background-color: white;">
    <h1 class="naming-text">${purchase.purchaseId}</h1>
    <p class="naming-text">${purchase.userId}</p>
    <p class="naming-text">${purchase.productId}</p>
    <p class="naming-text">${purchase.price}</p>
</div>
