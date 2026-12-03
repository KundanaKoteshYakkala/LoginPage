let showDetails = document.getElementById("details");

showDetails.addEventListener("click", () => {
    let pr = fetch("/wantUserData", {
        method: "GET"
    });
})