<%@tag description="review" pageEncoding="UTF-8" isELIgnored="false"%>
<%@attribute name="review" required="true" type="ru.itis.models.Review" %>
<div class="review-box">
    <h1 class="price-font">${review.userName}</h1>
    <h3 class="price-font">${review.mark}</h3>
    <p class="naming-text">${review.reviewText}</p>
</div>