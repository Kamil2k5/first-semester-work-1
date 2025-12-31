<%@tag description="basic layout" pageEncoding="UTF-8" isELIgnored="false" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@attribute name="title" required="true" %>
<html>
<head>
    <title>${title}</title>
    <t:styles/>
</head>
<body class="body">
<div class="main-container">
    <jsp:doBody/>
</div>
</body>
</html>