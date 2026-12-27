function validateForm() {

    let password = document.getElementById("password").value;

    let confirmPassword =
        document.getElementById("confirmPassword").value;

    let error = document.getElementById("error");

    error.textContent = "";

    if (password !== confirmPassword) {

        error.textContent = "Passwords do not match!";

        return false;
    }

    return true;
}