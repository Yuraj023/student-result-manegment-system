<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
  <title>View Result</title>
  <link rel="stylesheet" href="assets/css/style.css"/>
</head>
<body>
<div class="container">
  <div class="nav">
    <h3>Result</h3>
    <a href="student-dashboard" class="btn btn-primary">Back</a>
  </div>
  <div class="card">
    <c:if test="${not empty error}">
      <div class="alert">${error}</div>
    </c:if>

    <c:if test="${empty results}">
      <p>Enter your roll number in the Student Dashboard to view results.</p>
    </c:if>

    <c:if test="${not empty results}">
      <p><b>Name:</b> ${studentName} &nbsp; <b>Class:</b> ${studentClass}</p>
      <table class="table">
        <thead><tr><th>Subject</th><th>Marks</th></tr></thead>
        <tbody>
          <c:forEach var="row" items="${results}">
            <tr><td>${row.subject}</td><td>${row.marks}</td></tr>
          </c:forEach>
        </tbody>
      </table>
      <p><b>Average:</b> ${average}</p>
    </c:if>
  </div>
</div>
</body>
</html>
