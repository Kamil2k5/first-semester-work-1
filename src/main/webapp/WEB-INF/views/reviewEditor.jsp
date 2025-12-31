<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="review" scope="request" type="ru.itis.models.Review"/>
<head>
    <meta charset="UTF-8">
    <title>Catalogue</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <div class="main-container">
        <form method="post">
            <input name="operation" style="display: None;" value="editing"/>
            <input name="reviewId" style="display: None;" value="${review.reviewId}"/>
            <input name="reviewText" value="${review.reviewText}"/>
            <select name="mark">
                <option value="${review.mark}">Do not change mark</option>
                <option value='1'>1</option>
                <option value='2'>2</option>
                <option value='3'>3</option>
                <option value='4'>4</option>
                <option value='5'>5</option>
            </select>
            <button type="submit">Submit changes</button>
        </form>
        <form method="post">
            <input name="operation" style="display: None;" value="deleting"/>
            <input name="reviewId" style="display: None;" value="${review.reviewId}"/>
            <button type="submit">Delete review</button>
        </form>
    </div>
</body>