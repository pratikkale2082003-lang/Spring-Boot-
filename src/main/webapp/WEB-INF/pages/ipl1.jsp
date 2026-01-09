<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Player List</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f2f2f2;
    text-align: center;
}
h2 {
    color: #333;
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
     text-align: center;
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
    margin: 5px;
    padding: 8px 15px;
    background: #218278;
    color: white;
    border: none;
    cursor: pointer;
    border-radius: 5px;
   
}
</style>
<script>
function openForm(){
	
	document.getElementById("popupForm").style.display = "block";
	
}

 function closeForm(){
	 
	 document.getElementById("popupForm").style.display = "none";
 }

</script>


</head>
<body>

<h2>IPL Auction  Database</h2>

<!-- Add button -->

<button onclick="openForm()">Add Player</button>

<br><br>
<!-- POPUP -->
<div id="popupForm" 
     style="display:none; border:1px solid black; padding:20px; width:300px; background:white;">
 

<form action="india1" method="post">
    <input type="text" name="name" placeholder="Enter Player name"><br><br>
    <input type="text" name="team" placeholder="Enter team"><br><br>
     <input type="number" name="run" placeholder="Enter run"><br><br>
      <input type="number" name="jesno" placeholder="Enter jesaryno"><br><br>
       <input type="number" name="salary" placeholder="Enter salary"><br><br>
    <button type="submit">Submit</button>
      <button type="button" onclick="closeForm()">Cancel</button>
      </form>
</div>


<table border="1" cellpadding="10">
<tr>
    <th>ID</th>
    <th>Player_name</th>
    <th>Team</th>
    <th>Run</th>
    <th>JesNo</th>
    <th>Salary</th>
    <th>Action</th>
</tr>

<c:forEach var="s" items="${india}" varStatus="status">
<tr>
   <td>${status.index + 1}</td>
    <td>${s.name}</td>
    <td>${s.team}</td>
    <td>${s.run}</td>
    <td>${s.jesno}</td>
    <td>${s.salary}</td>
    <td>
        <a href="delete8/${s.id}" onclick="return confirm('Are you sure?')">Delete</a>
    </td>
</tr>
</c:forEach>

</table>

</body>
</html>
