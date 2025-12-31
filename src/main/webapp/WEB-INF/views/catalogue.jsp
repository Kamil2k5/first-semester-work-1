<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:useBean id="products" scope="request" type="java.util.List"/>
<jsp:useBean id="prodName" scope="request" type="java.lang.String"/>
<jsp:useBean id="gender" scope="request" type="java.lang.Character"/>
<jsp:useBean id="age" scope="request" type="java.lang.Character"/>
<jsp:useBean id="size" scope="request" type="java.lang.String"/>
<jsp:useBean id="category" scope="request" type="java.lang.String"/>
<head>
    <meta charset="UTF-8">
    <title>Catalogue</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css">
</head>
<body>
    <div class="main-header">
        <h1 class="header-text">Catalogue</h1>
        <form action="/profile">
            <button class="dir-button">Profile</button>
        </form>
    </div>
    <div class="main-container">
        <t:layout title="Products">
            <c:if test="${empty products}">
                <h1 class="general-text">Oops, no products are available to view</h1>
            </c:if>
            <c:if test="${not empty products}">
                <c:forEach var="prod" items="${products}">
                    <t:product product="${prod}"/>
                </c:forEach>
            </c:if>
        </t:layout>
    </div>
    <div class="button-cont">
        <form method="post">
            <input name="inc" style="display: None;" value="dec"/>
            <div style="display: None;">
                <input name="prodName" value=${prodName}></input>
                <input name="gender" value=${gender}></input>
                <input name="age" value=${age}></input>
                <input name="size" value=${size}></input>
                <input name="category" value=${category}></input>
            </div>
            <button type="submit" class="dir-button">Back</button>
        </form>
        <form method="post">
            <input type="text" placeholder="Type the naming..." name="prodName" value=${prodName}></input>
            <select name="gender">
                <option value=${gender}>Previous</option>
                <option value="m">Male</option>
                <option value="f">Female</option>
                <option value="u">Any</option>
            </select>
            <select name="age">
                <option value=${age}>Previous</option>
                <option value="c">Child</option>
                <option value="t">Teen</option>
                <option value="a">Adult</option>
                <option value="u">Any</option>
            </select>
            <select name="size">
                <option value=${size}>Previous</option>
                <option value="XXS">XXS</option>
                <option value="XS">XS</option>
                <option value="S">S</option>
                <option value="M">M</option>
                <option value="L">L</option>
                <option value="XL">XL</option>
                <option value="XXL">XXL</option>
                <option value="">Any</option>
            </select>
            <select name="category">
                <option value=${category}>Previous</option>
                <option value="T-Shirts">T-Shirts</option>
                <option value="Shirts">Shirts</option>
                <option value="Coats">Coats</option>
                <option value="Jeans">Jeans</option>
                <option value="Shorts">Shorts</option>
                <option value="Jackets">Jackets</option>
                <option value="Hats">Hats</option>
                <option value="">Any</option>
            </select>
            <button type="submit">Submit</button>
        </form>
        <form method="post">
            <input name="inc" style="display: None;" value="inc"/>
            <div style="display: None;">
                <input name="prodName" value=${prodName}></input>
                <input name="gender" value=${gender}></input>
                <input name="age" value=${age}></input>
                <input name="size" value=${size}></input>
                <input name="category" value=${category}></input>
            </div>
            <button type="submit" class="dir-button">Forward</button>
        </form>
    </div>
    <script src="/js"></script>
</body>