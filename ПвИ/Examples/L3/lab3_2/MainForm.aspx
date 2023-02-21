<!DOCTYPE html>

<html>
<head>
    <title></title>
    
    
    <script>
        function makePost() {
            var xhr = new XMLHttpRequest();
            xhr.open("POST", `http://localhost/lab3/api/Web/?par1=${document.getElementById('input1').value}&par2=${document.getElementById('input2').value}`, true);

            xhr.onload = function () { // Call a function when the state changes.
                if (xhr.status == 200) {
                    document.getElementById('id_label').innerHTML  = "Sum = " + JSON.parse(xhr.response)[4];
                } else {
                    document.getElementById('id_label').innerHTML = "Sum = ERROR " + this.status;
                    console.log("error " + this.status);
                }
            }

            xhr.send();
        }
    </script>

</head>
<body style="background-color:lightslategray; color:white;">
    <form id="form1" >
        par1:<br>
        <input id="input1" type="text" name="par2"><br>
        par2:<br>
        <input id="input2" type="text" name="par2"><br>
        <input type="button" value="Calculate" onclick="makePost()"><br>
        <label id="id_label">Sum =</label>
    </form>
</body>
</html>
