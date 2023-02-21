<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>$Title$</title>
  </head>
  <body>
  <a href="Task2?urlN=1" >Task2, urlN=1</a>
  <br>
  <a href="Task2?urlN=2" >Task2, urlN=2</a>
  <a href="Task2?urlN=4" >Task2, urlN=4</a>
  <br>
  <a href="task3.jsp" >Task3: parameter values</a>
  <br>
  <a href="Ccc?CBean=new&value1=11&value2=15&value3=44">Ccc?CBean=new&value1=11&value2=15&value3=44</a>
  <br>
  <a href="Ccc?CBean=old&value1=129">Ccc?CBean=old&value1=129</a>
  <br>
  <a href="Ccc?CBean=old">Ccc</a>
  <br>
  <form action="Ccc">
    <input value="new" name="CBean">
    <input value="104" name="value1">
    <input value="124" name="value2">
    <input value="134" name="value3">
    <input type="submit" value="Submit">
  </form>

  <form action="Ccc">
    <input value="old" name="CBean">
    <input type="submit" value="Submit">
  </form>
  </body>
</html>
