<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

</head>
<body>

<h2>Add Employee</h2>

<form action="employer" method="post">
    <input type="text" name="name" placeholder="Enter name"><br><br>
    <input type="email" name="email" placeholder="Enter email"><br><br>
     <input type="text" name="company" placeholder="Enter Company name"><br><br>
    <input type="number" name="salary" placeholder="Enter salary"><br><br>

    <button type="submit">Submit</button>
</form>

</body>
</html>