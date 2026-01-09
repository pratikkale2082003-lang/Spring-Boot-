<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Profile</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f2f2f2;
    text-align: center;
}
.container {
    width: 400px;
    margin: auto;
    margin-top: 40px;
    padding: 20px;
    background: white;
    border-radius: 10px;
    box-shadow: 0px 0px 10px gray;
}
input {
    width: 90%;
    padding: 8px;
    margin: 10px 0;
}
button {
    padding: 10px 20px;
    background: brown;
    color: white;
    border: none;
    cursor: pointer;
    font-size: 16px;
}
button:hover {
    background: #a83232;
}
a {
    color: blue;
    text-decoration: none;
}
</style>

</head>
<body>

<div class="container">
    <h2>Edit Student Profile</h2>

    <form action="profile_edit" method="post">

        <!-- Hidden ID field -->
        <input type="hidden" name="id" value="${stu.id}">

        <input type="text" name="fullname" value="${stu.fullname}" placeholder="Enter Full Name" required><br>

        <input type="email" name="email" value="${stu.email}" placeholder="Enter Email" required><br>

        <input type="password" name="password" value="${stu.password}" placeholder="Enter Password" required><br>

        <input type="text" name="address" value="${stu.address}" placeholder="Enter Address" required><br>

        <button type="submit">Update</button>
    </form>

    <br>
    <a href="viewdata">Back to List</a>
</div>

</body>
</html>
