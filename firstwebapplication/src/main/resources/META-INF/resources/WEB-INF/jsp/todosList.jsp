<html>
<link rel="stylesheet" href="webjars\bootstrap\5.3.3\css\bootstrap.min.css">
<body>
<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<%@ include file="/WEB-INF/jsp/common/navigation.jspf" %>

<h1>Hi,${username}!Welocme to ToDo Management</h1>


<div.class="container">Here is your ToDo-List</div>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Description</th>
        <th>Username</th>
        <th>Target Date</th>
        <th>Done</th>
        <th></th>
        <th></th>
    </tr>

    <c:forEach var="todo" items="${todos}">
        <tr>
            <td>${todo.id}</td>
            <td>${todo.description}</td>
            <td>${todo.username}</td>
            <td>${todo.targetDate}</td>
            <td>${todo.done}</td>
            <td><a href= "delete-todo?id=${todo.id}" class="btn btn-danger">Delete</a></td>
            <td><a href= "update-todo?id=${todo.id}" class="btn btn-success">Update</a></td>
        </tr>
    </c:forEach>
</table>
<a href="add-todo" class="btn-success">Add Todo</a>
</div>
<script src="webjars\bootstrap\5.3.3\js\bootstrap.min.js"></script>
<script src = "webjars\jquery\3.6.0\jquery.min.js"></script>
</body>
</html>
