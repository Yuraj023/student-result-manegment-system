<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Remove Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <style>
        .button-group {
        display: flex;
        gap: 10px;
        margin-top: 10px;
    }
    </style>
</head>
<body>
<div class="container">
    <div class="nav">
        <h3>Teacher Dashboard</h3>
        <a href="teacher-dashboard" class="btn btn-primary" style="float: right; margin-left: 520px;">Back</a>
        <a href="logout" class="btn btn-primary">Logout</a>
    </div>

    <div class="card" style="padding:20px; border:1px solid #ccc; border-radius:8px; box-shadow:0 0 10px rgba(0,0,0,0.1);">
        <h4>Remove Student</h4>

<form method="post" action="remove-student">
    <!-- Select student -->
    <label>Select Student:</label><br/>
    <select name="rollno" id="studentSelect" required 
    style="display:block; width:100%; padding:12px 14px; border:2px solid #ccc; border-radius:8px; background:white; appearance:none; cursor:pointer; font-size:14px;"
    onchange="updateUsername()">
        <option value=""> Select a student </option>
        <c:forEach var="s" items="${students}">
            <option value="${s.rollNo}" data-username="${s.name.toLowerCase().replace(' ', '.')}">
                ${s.rollNo} - ${s.name} (${s.studentClass})
            </option>
        </c:forEach>
    </select>

    <!-- Hidden field for username -->
    <input type="hidden" name="username" id="username" />

    <!-- Or manually enter -->
    <label>Or enter Roll Number manually:</label><br/>
    <input type="text" name="manualRoll" id="manualRoll" placeholder="Enter roll number"
           style="width:98%; padding:10px; margin-bottom:15px; border-radius:6px; border:1px solid #ccc;"
           oninput="clearUsername()"/>

    <button type="submit"
            style="padding:10px 20px; background:#dc3545; color:white; border:none; border-radius:6px; cursor:pointer;">
        Remove Student
    </button>
</form>

<script>
function updateUsername() {
    var select = document.getElementById('studentSelect');
    var selectedOption = select.options[select.selectedIndex];
    var username = selectedOption.getAttribute('data-username');
    document.getElementById('username').value = username;
    
    // Clear manual roll field when selecting from dropdown
    document.getElementById('manualRoll').value = '';
    
    console.log("Username set to: " + username);
}

function clearUsername() {
    // Clear username when manually typing roll number
    document.getElementById('username').value = '';
    // Clear dropdown selection
    document.getElementById('studentSelect').selectedIndex = 0;
}
</script>

        <!-- Messages -->
        <c:if test="${not empty success}">
            <div style="margin-top:15px; color:green;">${success}</div>
        </c:if>
        <c:if test="${not empty error}">
            <div style="margin-top:15px; color:red;">${error}</div>
        </c:if>

        <h4>Existing Students</h4>
        <table style="width:100%; border-collapse: collapse; margin-top:20px;">
            <thead>
                <tr>
                    <th style="border:1px solid #ccc; padding:8px;">Roll No</th>
                    <th style="border:1px solid #ccc; padding:8px;">Name</th>
                    <th style="border:1px solid #ccc; padding:8px;">Class</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="s" items="${students}">
                    <tr>
                        <td style="border:1px solid #ccc; padding:8px;">${s.rollNo}</td>
                        <td style="border:1px solid #ccc; padding:8px;">${s.name}</td>
                        <td style="border:1px solid #ccc; padding:8px;">${s.studentClass}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
