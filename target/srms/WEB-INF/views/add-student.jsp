<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<div class="container">
    <div class = "nav">
        <h3>Teacher Dashboard</h3>
        <a href="teacher-dashboard" class="btn btn-primary" style="float: right; margin-left: 520px;">Back</a>
        <a href="logout" class="btn btn-primary">Logout</a>
    </div>

    <div class ="card" style="padding:20px; border:1px solid #ccc; border-radius:8px; box-shadow:0 0 10px rgba(0,0,0,0.1);">
        <h4>Add Student</h4>

        <form method="post" action="add-student">
            <!-- Name -->
            <label>Student Name</label><br/>
            <input type="text" name="name" value="${name}" required
                   style="width:100%; padding:10px; margin:5px 0 15px 0; border-radius:6px; border:1px solid #ccc;"/>
            <!-- Username -->
            <label>Username</label><br/>
            <input type="text" name="username" value="${username}" required
                   style="width:100%; padding:10px; margin:5px 0 15px 0; border-radius:6px; border:1px solid #ccc;"/>


            <!-- Roll -->
            <label>Roll Number</label><br/>
            <input type="text" name="roll" value="${roll}" required
                   style="width:100%; padding:10px; margin:5px 0 15px 0; border-radius:6px; border:1px solid #ccc;"/>

            <!-- Password -->
            <label>Password</label><br/>
            <input type="password" name="password" value="${password}" required
                   style="width:100%; padding:10px; margin:5px 0 15px 0; border-radius:6px; border:1px solid #ccc;"/>

            <!-- Class -->
            <label>Class</label><br/>
            <div style="position:relative; width:100%; margin-bottom:15px;">
                <select name="class" required
                        style="display:block; width:100%; padding:10px; font-size:16px; border:2px solid #ccc; border-radius:8px; appearance:none; cursor:pointer;">
                    <option value="">Select Class</option>
                    <option value="BSc-IT Sem 1" ${studentClass == 'BSc-IT Sem 1' ? 'selected' : ''}>BSc-IT Sem 1</option>
                    <option value="BSc-IT Sem 2" ${studentClass == 'BSc-IT Sem 2' ? 'selected' : ''}>BSc-IT Sem 2</option>
                    <option value="BSc-IT Sem 3" ${studentClass == 'BSc-IT Sem 3' ? 'selected' : ''}>BSc-IT Sem 3</option>
                    <option value="BSc-IT Sem 4" ${studentClass == 'BSc-IT Sem 4' ? 'selected' : ''}>BSc-IT Sem 4</option>
                    <option value="BSc-IT Sem 5" ${studentClass == 'BSc-IT Sem 5' ? 'selected' : ''}>BSc-IT Sem 5</option>
                    <option value="BSc-IT Sem 6" ${studentClass == 'BSc-IT Sem 6' ? 'selected' : ''}>BSc-IT Sem 6</option>
                </select>
                <span style="position:absolute; top:50%; right:15px; transform:translateY(-50%); pointer-events:none; font-size:12px; color:#333;">▼</span>
            </div>

            <button type="submit" 
                    style="padding:10px 20px; background:#007bff; color:white; border:none; border-radius:6px; cursor:pointer;">
                Add Student
            </button>
        </form>

        <!-- Messages -->
        <c:if test="${msg == 'success'}">
            <div style="margin-top:15px; color:green;">Student added successfully!</div>
        </c:if>
        <c:if test="${msg == 'error'}">
            <div style="margin-top:15px; color:red;">Failed to add student!</div>
        </c:if>
        <c:if test="${msg == 'exception'}">
            <div style="margin-top:15px; color:red;">Exception occurred! Check logs.</div>
        </c:if>
    </div>
</div>
</body>
</html>
