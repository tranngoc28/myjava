document.addEventListener("DOMContentLoaded", function() {

    const popup = document.getElementById("popupMessage");

    if (popup && popup.innerText.trim() !== "") {

        popup.style.display = "block";
        popup.style.opacity = "1";

        // 3秒後 fade out
        setTimeout(() => {

            popup.style.opacity = "0";

            setTimeout(() => {
                popup.style.display = "none";
            }, 500);

        }, 3000);
    }
});