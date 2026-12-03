let showDetails = document.getElementById("details");

showDetails.addEventListener("click", () => {
    fetch("/wantUserData", {
        method: "GET"
    })
    .then(response => response.json())
    .then(data => {
        console.log(data);
        let name = document.getElementById("name");
        let phone = document.getElementById("phone")
        let gmail = document.getElementById("gmail");
        let userID = document.getElementById("userID");

        // name.innerHTML = data.name;
        // phone.innerHTML = data.phone;
        // gmail.innerHTML = data.gmail;
        // userID.innerHTML = data.userID;
    })
})