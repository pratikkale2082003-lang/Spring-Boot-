<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
</head>
<body>

<h2> Student Registration Database</h2>

<table border="1" cellpadding="10">
<tr>
    <th>ID</th>
    <th>Fullname</th>
    <th>Email</th>
    <th>Password</th>
    <th>Address</th>
    <th>Action</th>
</tr>

<c:forEach var="s" items="${register}" varStatus="status">
<tr>
   <td>${status.index + 1}</td>
    <td>${s.fullname}</td>
    <td>${s.email}</td>
    <td>${s.password}</td>
    <td>${s.address}</td>
    <td>
        <a href="delete7/${s.id}" onclick="return confirm('Are you sure?')">
            Delete
        </a>
    </td>
</tr>
</c:forEach>

</table>

</body>
</html>
