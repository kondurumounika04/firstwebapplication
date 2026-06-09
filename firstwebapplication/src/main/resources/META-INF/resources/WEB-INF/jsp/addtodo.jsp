<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<title>My Page</title></head>
<link rel="stylesheet" href="webjars\bootstrap\5.3.3\css\bootstrap.min.css">
<body class="container mt-4">
<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<%@ include file="/WEB-INF/jsp/common/navigation.jspf" %>

    <div class="container">
    <h1>Hello!,${username}!! welcome to our addtodo page</h1>
    <form:form method="POST" modelAttribute="todo">
    Description:<form:input type="text" path="description" />
    <form:errors path="description" cssClass="text-danger" />
    <form:input type="hidden" path="id" />
    <form:input type="hidden" path="done" />
    <input type="submit" class="btn-success"/>
    </form:form>
    </div>

<script src="webjars\bootstrap\5.3.3\js\bootstrap.bundle.min.js"></script>
<script src="webjars\jquery\3.6.0\jquery.min.js"></script>
</body>

</html>

