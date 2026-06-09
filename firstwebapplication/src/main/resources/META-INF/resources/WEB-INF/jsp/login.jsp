<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<%@ include file="/WEB-INF/jsp/common/navigation.jspf" %>

    <h1>Login </h1>

    <form action="/login" method="post">

        <input type="text" name="username" placeholder="Enter Username"><br><br>

        <input type="password" name="password" placeholder="Enter Password"><br><br>

        <button type="submit">login</button>

    </form>

</body>
</html>

