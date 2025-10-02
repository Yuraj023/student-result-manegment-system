<%@ page contentType="text/html;charset=UTF-8" language="java" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <title>Teacher Dashboard</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css"/>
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
    <a href="logout" class="btn btn-primary">Logout</a>
  </div>
  <div class="card">
    <h4>Upload Marks</h4>
    <form method="post" action="upload-marks">
      <label>Roll No</label><br/>
      <input type="text" name="rollNo" required/><br/><br/>
     <label>Subject</label><br/>
        <div style="position: relative; width:100%;">
        <select name="subject" required 
            style="display:block; width:100%; padding:12px 14px; border:2px solid #ccc; border-radius:8px; background:white; appearance:none; cursor:pointer; font-size:14px;">
        <option value="">Select Subject</option>
        <option value="Database Systems" ${subject == 'Database Systems' ? 'selected' : ''}>Database Systems</option>
        <option value="Java Programming" ${subject == 'Java Programming' ? 'selected' : ''}>Java Programming</option>
        <option value="Mathematics" ${subject == 'Mathematics' ? 'selected' : ''}>Mathematics</option>
        <option value="Networking" ${subject == 'Networking' ? 'selected' : ''}>Networking</option>
        <option value="Operating Systems" ${subject == 'Operating Systems' ? 'selected' : ''}>Operating Systems</option>
        </select>
        <span style="position:absolute; top:50%; right:15px; transform:translateY(-50%); pointer-events:none; font-size:12px; color:#333;">▼</span>
        </div><br/><br/>


      <label>Marks</label><br/>
      <input type="number" name="marks" min="0" max="100" required/><br/><br/>
      
      <div class="button-group">
        <button type="submit" class="btn btn-primary">Save</button>
        <a href="add-student" class="btn btn-secondary">Add Student</a>
        <a href="remove-student" class="btn btn-danger">Remove Student</a>
      </div>
    </form>
    <p>You can re-upload the same subject to update marks.</p>
    <c:if test="${not empty param.ok}"><div class="alert">Saved!</div></c:if>
    <c:if test="${not empty error}"><div class="alert">${error}</div></c:if>
  </div>
</div>
</body>
</html>
