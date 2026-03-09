let doctors = {
    "General Medicine": ["Dr. Sharma", "Dr. Rao"],
    "Cardiology": ["Dr. Reddy", "Dr. Mehta"],
    "Neurology": ["Dr. Kumar", "Dr. Singh"],
    "Orthopedics": ["Dr. Patel", "Dr. Verma"],
    "Pediatrics": ["Dr. Priya", "Dr. Nair"],
    "Dermatology": ["Dr. Kiran", "Dr. Shah"],
    "Gynecology": ["Dr. Anjali", "Dr. Devi"],
    "Emergency Care": ["Dr. Arjun", "Dr. Thomas"]
};

function loadDoctors() {
    let dept = document.getElementById("department").value;
    let doctorSelect = document.getElementById("doctor");
    doctorSelect.innerHTML = '<option value="">Select Doctor</option>';

    if (doctors[dept]) {
        doctors[dept].forEach(function(doc) {
            let option = document.createElement("option");
            option.text = doc;
            doctorSelect.add(option);
        });
    }
}

function loadAppointments() {
    let appointments = JSON.parse(localStorage.getItem("appointments")) || [];
    let tableBody = document.querySelector("#appointmentTable tbody");
    tableBody.innerHTML = "";

    appointments.forEach(function(app, index) {
        let row = `
        <tr>
            <td>${app.id}</td>
            <td>${app.patientName}</td>
            <td>${app.guardianName}</td>
            <td>${app.age}</td>
            <td>${app.gender}</td>
            <td>${app.department}</td>
            <td>${app.doctor}</td>
            <td>${app.date}</td>
            <td>${app.time}</td>
            <td>${app.payment}</td>
            <td><button class="delete-btn" onclick="deleteAppointment(${index})">Delete</button></td>
        </tr>
        `;
        tableBody.innerHTML += row;
    });
}

function deleteAppointment(index) {
    let appointments = JSON.parse(localStorage.getItem("appointments")) || [];
    appointments.splice(index, 1);
    localStorage.setItem("appointments", JSON.stringify(appointments));
    loadAppointments();
}

document.getElementById("appointmentForm").addEventListener("submit", function(e) {
    e.preventDefault();

    let appointments = JSON.parse(localStorage.getItem("appointments")) || [];

    let newAppointment = {
        id: "APT" + Math.floor(Math.random() * 10000),
        patientName: document.getElementById("patientName").value,
        guardianName: document.getElementById("guardianName").value,
        age: document.getElementById("age").value,
        gender: document.getElementById("gender").value,
        department: document.getElementById("department").value,
        doctor: document.getElementById("doctor").value,
        date: document.getElementById("date").value,
        time: document.getElementById("time").value,
        payment: document.getElementById("payment").value
    };

    appointments.push(newAppointment);
    localStorage.setItem("appointments", JSON.stringify(appointments));

    document.getElementById("successMessage").innerText =
        "Appointment Successfully Booked! ID: " + newAppointment.id;

    this.reset();
    loadAppointments();
});

loadAppointments();