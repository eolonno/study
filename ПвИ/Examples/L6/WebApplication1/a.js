window.addEventListener('load',
    function () {
    const result = document.getElementById('Label1');
    const check = document.getElementById('TextBox7');
    check.onchange = function () {
        if (isSimple(check.value)) {
            return;
        } else {
            console.log('Not prime number');
        }
    }

    function isSimple(str) {
        const n = Number(str);
        if (isNaN(n)) {
            return false;
        }
        if (n === 1) {
            return false;
        }

        for (let i = 2; i < Math.sqrt(n); i++) {
            if (n % i === 0) {
                return false;
            }
        }
        return true;
    }
});