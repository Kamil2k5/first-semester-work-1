<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<head>
    <meta charset="UTF-8">
    <title>Catalogue</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <form method="post">
        <input type="text" placeholder="Type product name" name="prodName"/>
        <select name="gender">
            <option value="m">Male</option>
            <option value="f">Female</option>
        </select>
        <select name="age">
            <option value="c">Child</option>
            <option value="t">Teen</option>
            <option value="a">Adult</option>
        </select>
        <select name="size">
            <option value="XXS">XXS</option>
            <option value="XS">XS</option>
            <option value="S">S</option>
            <option value="M">M</option>
            <option value="L">L</option>
            <option value="XL">XL</option>
            <option value="XXL">XXL</option>
        </select>
        <select name="category">
            <option value="T-Shirts">T-Shirts</option>
            <option value="Shirts">Shirts</option>
            <option value="Coats">Coats</option>
            <option value="Jeans">Jeans</option>
            <option value="Shorts">Shorts</option>
            <option value="Jackets">Jackets</option>
            <option value="Hats">Hats</option>
        </select>
        <input type="text" placeholder="Type product price" name="prodPrice"/>
        <input type="text" placeholder="Type in stock count" name="prodCnt"/>
        <input type="file" id="fileInput"/>
        <input id="fileName" name="imgName" style="display: None;"></input>
        <button type="submit">Create position</button>
    </form>
    <script src="/js"></script>
</body>