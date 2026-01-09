<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>

<style>
body {
	font-family: Arial, sans-serif;
	background: #f2f2f2;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
}

.box {
	width: 350px;
	background: white;
	padding: 25px;
	border-radius: 10px;
	box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.2);
	text-align: center;
}

h2 {
	margin-bottom: 15px;
	color: #333;
}

input {
	width: 90%;
	padding: 10px;
	margin: 10px 0;
	border: 1px solid #ccc;
	border-radius: 5px;
	font-size: 15px;
}

button {
	width: 95%;
	padding: 10px;
	background: #007bff;
	color: white;
	border: none;
	border-radius: 5px;
	font-size: 16px;
	cursor: pointer;
}

button:hover {
	background: #0056b3;
}

.error {
	color: red;
	margin-top: 10px;
	font-weight: bold;
}
</style>

</head>
<body>

	<div class="box">
		<h2>Login Page</h2>

		<form action="login1" method="post">
			<input type="text" name="email" placeholder="Enter email"> <input
				type="password" name="password" placeholder="Enter password">
			<button type="submit">Submit</button>
		</form>

		<c:if test="${not empty error}">
			<p class="error">${error}</p>
		</c:if>
	</div>

</body>
</html>
