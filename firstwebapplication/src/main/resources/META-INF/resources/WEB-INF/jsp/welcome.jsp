<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<%@ include file="/WEB-INF/jsp/common/navigation.jspf" %>

    <h1>Welcome!</h1>
    <p>Thank you for visiting our page.</p>
    <div> your Username is :${username} </div>
    <div> your Password is :${password} </div>
    <div> <a href="{$pageContext.request.contextPath}/todos-list">manage</a>ToDos</div>

</body>
</html>
