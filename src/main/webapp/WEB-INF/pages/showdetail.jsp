<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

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
 document.getElementById("addForm").style.display = "block";
  }
  
   function closeForm(){
  document.getElementById("addForm").style.display = "none";
   }
 </script>

</head>
<body>

<h2>Employee Details </h2>

<button onclick="openForm()">Add Employee</button>

<div class = "Form" id = "addForm">
<form action="employer" method="post">
    <input type="text" name="name" placeholder="Enter name"><br><br>
    <input type="email" name="email" placeholder="Enter email"><br><br>
     <input type="text" name="company" placeholder="Enter Company name"><br><br>
    <input type="number" name="salary" placeholder="Enter salary"><br><br>

    <button type="submit">Submit</button>
     <button type="button" onclick="closeForm()">Cancel</button>
</form>



</div>





<table border = "1" cellpadding = "10">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Comapny</th>
    <th>Salary</th>
    <th>Action</th>
</tr>


<c:forEach var="s" items="${employee}" varStatus="status">
<tr>
     <td>${status.index + 1}</td>
    <td>${s.name}</td>
    <td>${s.email}</td>
    <td>${s.company}</td>
    <td>${s.salary}</td>
    <td>
    <a href="delete4${s.id}" onclick="return confirm('Are you sure?')"><button>Delete</button></a>
    </td>
    
    </tr>
</c:forEach>
</table>

</body>
</html>