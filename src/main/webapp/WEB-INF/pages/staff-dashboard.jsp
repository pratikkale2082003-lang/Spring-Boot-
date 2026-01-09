<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<!DOCTYPE html>
<html>
<head>

    <title>Staff Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>

<div class="container mt-4">

    <h2>Staff Dashboard</h2>
    <hr>

    <!-- SHOW ASSIGN SECTION IF ADMIN CLICKED ASSIGN -->
    <c:if test="${not empty ticket}">
        <div class="card shadow p-4 mb-4">
            <h4 class="mb-3">Assign Ticket: ${ticket.title}</h4>

            <form action="/assignTicket" method="post">

                <input type="hidden" name="ticketId" value="${ticket.id}">

                <div class="mb-3">
                    <label class="form-label">Select Staff:</label>
                    <select name="staffId" class="form-control" required>
                        <c:forEach var="s" items="${staffList}">
                            <option value="${s.id}">${s.username}</option>
                        </c:forEach>
                    </select>
                </div>

                <button type="submit" class="btn btn-primary">Assign Ticket</button>
                <a href="/admin-dashboard" class="btn btn-secondary">Cancel</a>

            </form>
        </div>
    </c:if>


    <!-- NORMAL STAFF DASHBOARD CONTENT -->
    <c:if test="${empty ticket}">
        <h4>Your Assigned Tickets</h4>

        <table class="table table-bordered mt-3">
            <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Customer</th>
                <th>Title</th>
                <th>Status</th>
                <th>View<th>
            </tr>
            </thead>

            <tbody>
            <c:forEach var="t" items="${tickets}">
                <tr>
                    <td>${t.id}</td>
                    <td>${t.customer.username}</td>
                    <td>${t.title}</td>
                    <td>${t.status}</td>
                     <td><a href="/ticket/${t.id}" class="btn btn-info btn-sm">Open</a></td>
                    
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

</div>

</body>
</html>
