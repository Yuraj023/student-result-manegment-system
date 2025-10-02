<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <title>Student Dashboard</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<div class="container">
  <div class="nav">
    <h3>Student Dashboard</h3>
    <a href="logout" class="btn btn-primary">Logout</a>
  </div>
  <div class="card">
    <h4>View Your Result</h4>
    <form method="post" action="view-result">
      <label>Roll No</label><br/>
      <input type="text" name="rollNo" required/><br/><br/>
      <button type="submit" class="btn btn-primary">View</button>
    </form>
  </div>
</div>
</body>
</html>
