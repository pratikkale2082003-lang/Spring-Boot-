<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/registration.css">
</head>
<body>

<div  class="login-container">

<h2>Registration Form</h2>
   <form action="registration" method="post">

 <input type="text" name="fullname" placeholder="Enter Full Name"><br><br>
 <input type="email" name="email" placeholder="Enter Email"><br><br>
<input type="password" name="password" placeholder="Enter Password"><br><br>
<input type="text" name="address" placeholder="Enter Address"><br><br>

<button type="submit">Submit</button>
</from>
</div>
</body>
</html>