<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel ="stylesheet" href= "/resources/css/login.css">
</head>
<body>
<h2>Login Form</h2>
 
 <form action="login" method= "post">
 
 <input type = "email" name="email" placeholder= "Enter Email"><br><br>
 <input type = "password" name="password" placeholder= "Enter PassWord"><br><br>
 
 <button type= "submit">Login</button>
 </form>
 
 <c:if test = "${ not empty msg}">
 <p style = "color: brown">${msg}</p>
 </c:if>
 
</body>
</html>