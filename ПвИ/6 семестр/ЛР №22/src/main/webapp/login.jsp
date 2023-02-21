<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
  <h1>Login</h1>
  <form method="post" action="j_security_check">
      <input type="text" name="j_username" placeholder="Username"/>
      <input type="password" name="j_password" placeholder="Password"/>
      <button type="submit">Log in</button>
  </form>
</body>
</html>
