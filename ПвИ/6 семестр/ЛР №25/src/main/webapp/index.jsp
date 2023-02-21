<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Main</title>
    <style>
        .display-no {
            display: none;
        }
    </style>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
    <script src="scripts/index.js" type="text/javascript"></script>
    <script src="scripts/references.js" type="text/javascript"></script>
    <script src="scripts/comments.js" type="text/javascript"></script>
</head>
<body onload="getReferences()" id="body">
    <h1 style="font-size: 55px">--UWSR--</h1>
    <form>
        <input type="password" id="password" name="password"/>
        <input type="button" id="set" value="Set" onclick="authorization()">
        <input type="button" id="reset" value="Reset" onclick="logOff()" class="display-no">
    </form>
    <div id="buttons">
        <input type="button" id="insert" value="insert" class="display-no" onclick="visibilityInsertForm()">
        <input type="button" id="filter" value="filter" onclick="visibilityFilterForm()">
    </div>
    <div id="filter-form"></div>
    <div id="insert-form"></div>
    <div id="reference-models"></div>
    <script src="scripts/security.js"></script>
</body>
</html>
