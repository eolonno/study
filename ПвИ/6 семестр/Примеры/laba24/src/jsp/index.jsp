<%@ page language="java" contentType="text/html;charset=ISO-8859-1"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Lab_24</title>

</head>
<body>
<hr>
<form action="Sss" method="POST">
	<input name="dir-name" type="text"/>
		<input name="type" value="create dir" type="submit" size="20" maxlength="20"/>
</form>
<hr>
<br>
<form method="POST" action="Sss" enctype="multipart/form-data">
	<input type="file" name="choose file" />
	<input type="submit" value="upload" name="type" />
</form>
<hr><br>
<form method="POST" action="Sss" >
	<input type="text" name="file"/>
	<input type="submit" value="download file" name="type" />
</form>
<hr><br>
<form method="POST" action="Sss" enctype="multipart/form-data">
	file dir:
	<input type="text" name="dir1"/>
	file name:
	<input type="text" name="file"/>
	new file dir:
	<input type="text" name="dir2"/>
	<input type="submit" value="copy" name="type" />
</form>
<hr><br>
<form method="POST" action="Sss">
	<input type="text" name="file" />
	<input type="submit" value="delete fd" name="type" />
</form>
<hr>
</body>
</html>