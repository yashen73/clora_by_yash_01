document.addEventListener("DOMContentLoaded", function() {
    const token = localStorage.getItem("jwt");
    const indicator = document.getElementById("login-indicator");

    if(token) {
        indicator.style.display = "block";
    }else {
        indicator.style.display = "none";
    }
});


function Search(){
    const query = document.querySelector(".search-box input").value;
    alert("Searching for: "+query);
}

function directToDashboard() {
    window.location.href="/";
}

function showSearchBox() {
    event.stopPropagation();
    let searchbox = document.getElementById("search-box")
    if(searchbox.style.display === "none") {
        searchbox.style.display ="block";
        searchbox.classList.toggle("active");
        document.getElementById("quote-flipper").style.display = "none";
    } else {
        searchbox.style.display ="none";
        searchbox.classList.toggle("active");
        document.getElementById("quote-flipper").style.display = "block";
    }
}