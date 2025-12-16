const BASE_URL = "http://localhost:8080/api/parking";

function parkVehicle() {
    fetch(BASE_URL + "/park", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            ownerName: ownerName.value,
            mobile: mobile.value,
            vehicleNo: vehicleNo.value,
            vehicleType: vehicleType.value
        })
    })
    .then(res => res.json())
    .then(data => {
        result.textContent = JSON.stringify(data, null, 2);
    });
}

function exitVehicle() {
    fetch(BASE_URL + "/exit/" + ticketId.value, {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        result.textContent = JSON.stringify(data, null, 2);
    });
}

function loadActive() {
    fetch(BASE_URL + "/active")
        .then(res => res.json())
        .then(data => {
            output.textContent = JSON.stringify(data, null, 2);
        });
}

function loadEarnings() {
    fetch(BASE_URL + "/earnings")
        .then(res => res.json())
        .then(data => {
            output.textContent = JSON.stringify(data, null, 2);
        });
}
