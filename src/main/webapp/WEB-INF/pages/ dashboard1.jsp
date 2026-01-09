<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>

<style>
    h2 { color: red; }
</style>

</head>
<body>

<h2>Welcome To Dashboard</h2>

<h4>Name: ${user.fullname}</h4>
<h4>Email: ${user.email}</h4>
<h4>City : ${user.address}</h4>

<a href="logout1"><button>Logout</button></a>

</body>
</html>
