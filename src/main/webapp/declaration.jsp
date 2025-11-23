<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ENTITY.Panne" %>
<%@ page import="ENTITY.Machine" %>
<%@ page import="ENTITY.Employe" %>
<html>
<head>
    <title>Declare Panne</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
            padding-bottom: 10px;
            border-bottom: 1px solid #ddd;
        }
        .user-info {
            text-align: right;
        }
        .form-section {
            margin-bottom: 30px;
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 5px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        select, textarea, input[type="text"] {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 3px;
            box-sizing: border-box;
        }
        textarea {
            height: 100px;
            resize: vertical;
        }
        .btn {
            background-color: #4CAF50;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 3px;
            cursor: pointer;
            font-size: 16px;
        }
        .btn:hover {
            background-color: #45a049;
        }
        .message {
            padding: 10px;
            margin-bottom: 15px;
            border-radius: 3px;
        }
        .success {
            background-color: #dff0d8;
            color: #3c763d;
            border: 1px solid #d6e9c6;
        }
        .error {
            background-color: #f2dede;
            color: #a94442;
            border: 1px solid #ebccd1;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
            font-weight: bold;
        }
        tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        .logout {
            color: #337ab7;
            text-decoration: none;
        }
        .logout:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<div class="container">
    <!-- Header with user info -->
    <div class="header">
        <h2>Declare New Panne</h2>
        <div class="user-info">
            <%
                Employe employe = (Employe) session.getAttribute("employe");
                if (employe != null) {
            %>
            User: <strong><%= employe.getNomPrenom() %></strong>
            | <a href="login.jsp" class="logout">Se deconnecter</a>
            <%
                } else {
                    response.sendRedirect("login.jsp");
                    return;
                }
            %>
        </div>
    </div>

    <!-- Messages -->
    <%
        String message = (String) request.getAttribute("message");
        String error = (String) request.getAttribute("error");

        if (message != null && !message.isEmpty()) {
    %>
    <div class="message success"><%= message %></div>
    <%
        }
        if (error != null && !error.isEmpty()) {
    %>
    <div class="message error"><%= error %></div>
    <%
        }
    %>

    <!-- Add Panne Form -->
    <div class="form-section">
        <h3>Declare a New Breakdown</h3>
        <form action="HelloServlet" method="post">
            <input type="hidden" name="action" value="addPanne">

            <div class="form-group">
                <label for="machine">Machine:</label>
                <select name="machine" id="machine" required>
                    <option value="">Select a Machine</option>
                    <%
                        List<Machine> machines = (List<Machine>) request.getAttribute("machines");
                        if (machines != null) {
                            for (Machine machine : machines) {
                    %>
                    <option value="<%= machine.getId_machine() %>">
                        <%= machine.getLibelle() %> - <%= machine.getEmplacement() %>
                    </option>
                    <%
                            }
                        }
                    %>
                </select>
            </div>

            <div class="form-group">
                <label for="descriptif">Description:</label>
                <textarea name="descriptif" id="descriptif" required
                          placeholder="Describe the breakdown issue..."></textarea>
            </div>

            <input type="submit" value="Add" class="btn">
        </form>
    </div>

    <!-- Unresolved Pannes Table -->
    <div class="form-section">
        <h3>My Unresolved Declarations</h3>
        <%
            List<Panne> pannesNonResolues = (List<Panne>) request.getAttribute("pannesNonResolues");
            if (pannesNonResolues != null && !pannesNonResolues.isEmpty()) {
        %>
        <table>
            <thead>
            <tr>
                <th>Date</th>
                <th>Machine</th>
                <th>Description</th>
            </tr>
            </thead>
            <tbody>
            <%
                for (Panne panne : pannesNonResolues) {
            %>
            <tr>
                <td><%= panne.getDatePan() != null ? panne.getDatePan() : "N/A" %></td>
                <td><%= panne.getMachine() != null ? panne.getMachine().getLibelle() : "Unknown Machine" %></td>
                <td><%= panne.getDescriptif() != null ? panne.getDescriptif() : "No description" %></td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
        <%
        } else {
        %>
        <p>No unresolved breakdown declarations found.</p>
        <%
            }
        %>
    </div>
</div>
</body>
</html>