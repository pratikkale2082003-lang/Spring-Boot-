<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f2f2f2;
    text-align: center;
}
table {
    margin: 20px auto;
    border-collapse: collapse;
    width: 80%;
    background-color: white;
}
th, td {
    border: 1px solid #ccc;
    padding: 10px;
    text-align: center;
}
th {
    background-color: brown;
    color: white;
}

.Form {
    display: none;
    position: fixed;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    background: white;
    padding: 20px;
    border: 2px solid #444;
    box-shadow: 0px 0px 10px gray;
    border-radius: 10px;
    text-align: center;
}
.Form input {
    margin: 5px;
    padding: 5px;
    width: 90%;
}
button {
    padding: 8px 15px;
    background: #218278;
    color: white;
    border: none;
    cursor: pointer;
    border-radius: 5px;
}
</style>

<script>
function openForm() {
    document.getElementById("popupForm").style.display = "block";
}
function closeForm() {
    document.getElementById("popupForm").style.display = "none";
}

// Select All Checkbox
function toggleSelectAll(source) {
    let checkboxes = document.getElementsByClassName("selectRow");
    for (let box of checkboxes) {
        box.checked = source.checked;
    }
}
</script>
</head>

<body>

<h1>View Data</h1>
<h3>Student Registration Successful</h3>

<button onclick="openForm()">Add Student</button>

<!-- SEARCH BAR -->
<form action="/search" method="get" style="margin:20px;">
    <input type="search" name="keyword" placeholder="Search by Name" 
           style="padding:5px; width:200px;">
    <button type="submit">Search</button>
</form>

<!-- POPUP FORM -->
<div id="popupForm" class="Form">
    <form action="saveform" method="post">
        <input type="text" name="fullname" placeholder="Enter Full Name"><br>
        <input type="email" name="email" placeholder="Enter Email"><br>
        <input type="password" name="password" placeholder="Enter Password"><br>
        <input type="text" name="address" placeholder="Enter Address"><br>

        <button type="submit">Submit</button>
        <button type="button" onclick="closeForm()">Cancel</button>
    </form>
</div>

<!-- MULTIPLE DELETE FORM -->
<form action="delete-multiple" method="post">

<table>
<tr>
    <th><input type="checkbox" onclick="toggleSelectAll(this)"></th>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Password</th>
    <th>Address</th>
    <th>Action</th>
</tr>

<c:forEach var="s" items="${student}" varStatus="status">
<tr>
    <td><input type="checkbox" name="selectedIds" value="${s.id}" class="selectRow"></td>
    <td>${status.index + 1}</td>
    <td>${s.fullname}</td>
    <td>${s.email}</td>
    <td>${s.password}</td>
    <td>${s.address}</td>
    <td>
        <a href="delete9/${s.id}" onclick="return confirm('Are you sure?')">Delete</a> |
        <a href="profile_edit?id=${s.id}">Edit</a>
    </td>
</tr>
</c:forEach>

</table>

<br>
<button type="submit" onclick="return confirm('Delete selected records?')">Delete Selected</button>

</form>

</body>
</html>
