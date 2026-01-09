<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bank Accounts</title>

<style>

body{
    font-family: Arial, sans-serif;
    background-color: #f1f1f1;
    text-align:center;
}

table{
    width: 80%;
    margin: auto;
    border-collapse: collapse;
    background: white;
    box-shadow: 0px 0px 10px rgba(0,0,0,0.2);
}

th{
    background: #370575;
    color:white;
    padding:10px;
    font-size:18px;
}

td{
    padding:10px;
    border-bottom:1px solid #ddd;
}

tr:hover{
    background:#f5f5f5;
}

button{
    background:#28a745;
    border:none;
    padding:5px 10px;
    color:white;
    border-radius:4px;
    cursor:pointer;
}

button:hover{
    background:#1e7e34;
}

a{
    background:#dc3545;
    color:white;
    padding:5px 10px;
    border-radius:4px;
    text-decoration:none;
}

a:hover{
    background:#a71d2a;
}

h2{
    margin-top:30px;
}

</style>

</head>
<body>

<h2>Bank Account Details</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Account Number</th>
    <th>Balance</th>
    <th>Deposit</th>
    <th>Withdraw</th>
    <th>Action</th>
</tr>

<c:forEach items="${data}" var="row" varStatus="status">
<tr>
<td>${status.index + 1}</td>
<td>${row.account_name}</td>
<td>${row.account_no}</td>
<td>${row.intial_balance}</td>

<td>
<form action="deposit" method="post">
<input type="hidden" name="id" value="${row.id}">
<input type="number" name="amount" required>
<button type="submit">Deposit</button>
</form>
</td>

<td>
<form action="withdraw" method="post">
<input type="hidden" name="id" value="${row.id}">
<input type="number" name="amount" required>
<button type="submit">Withdraw</button>
</form>
</td>

<td>
<a href="delete6${row.id}" onclick="return confirm('Are you sure?')">Delete</a>
</td>

</tr>
</c:forEach>
</table>

</body>
</html>
