
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<hr/>
<h3>URLn=1 or URLn=2</h3>
<form action="Ttt" method="GET">
    <input type="text" name="URLn">
    <button type="submit">click</button>
</form>
<hr/>
<form action="Ccc" method="Post">
    new <input type="radio" name="CBean" value="new" label="New" title=""/>
    old <input type="radio" name="CBean" value="old" label="Old" title=""/><br/>
    <input type="text" name="Value1"style="margin-right:15px " />
    <input type="text" name="Value2" style="margin-right:15px "/>
    <input type="text" name="Value3" /><br/><br/><br/>

    <button type="submit">Click</button>
    <hr/>
</form>
</body>
</html>