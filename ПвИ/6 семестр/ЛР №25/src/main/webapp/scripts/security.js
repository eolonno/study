body.onkeydown = secretEntered;

function secretEntered(e) {
    if (e.shiftKey && e.altKey) {
        if (signIn)
            visibilityAuthorization("hidden");
        else
            visibilityAuthorization("visible");
    }
}

document.getElementById("password").classList.add("display-no");
document.getElementById("set").classList.add("display-no");
document.getElementById("reset").classList.add("display-no");
document.getElementById("insert").classList.add("display-no");