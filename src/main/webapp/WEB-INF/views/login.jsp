<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>

    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

  <title>SRMS - Login</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">

<body>
<div class="container">
    <div class="nav">
    <h2>Student Result Management System</h2>
    </div>
  <div class="card">
    <form method="post" action="login">
      <label>Username</label><br/>
      <input type="text" name="username" required/><br/><br/>
      <label>Password</label><br/>
      <input type="password" name="password" required/><br/><br/>
      <button type="submit" class="btn btn-primary">Login</button>
    </form>
    
    <c:if test="${not empty error}">
      <div class="alert">${error}</div>
    </c:if>
    
  </div>
</div>
</body>
</html>
