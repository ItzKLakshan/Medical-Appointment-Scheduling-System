let patientsList = [];
let doctorsList = [];

// Base UI Functions
function showSection(sectionId, element) {
    document.querySelectorAll('.content-section').forEach(sec => sec.classList.remove('active'));
    document.getElementById(sectionId).classList.add('active');
    
    document.querySelectorAll('.nav-links li').forEach(li => li.classList.remove('active'));
    element.classList.add('active');
    
    if(sectionId === 'appointments-section') loadAppointments();
    if(sectionId === 'patients-section') loadPatients();
    if(sectionId === 'doctors-section') loadDoctors();
}

function openModal(id) {
    document.getElementById(id).style.display = 'flex';
    if(id === 'appointmentModal') {
        populateDropdowns();
    }
}

function closeModal(id) {
    document.getElementById(id).style.display = 'none';
}

window.onclick = function(event) {
    if (event.target.classList.contains('modal')) {
        event.target.style.display = "none";
    }
}

// Data Fetching and Updating
async function loadPatients() {
    const res = await fetch('/api/patients');
    const patients = await res.json();
    patientsList = patients;
    const tbody = document.getElementById('patients-tbody');
    tbody.innerHTML = '';
    patients.forEach(p => {
        tbody.innerHTML += `
            <tr>
                <td>${p.id.substring(0,8)}</td>
                <td>${p.name}</td>
                <td>${p.contact}</td>
            </tr>
        `;
    });
}

async function loadDoctors() {
    const res = await fetch('/api/doctors');
    const doctors = await res.json();
    doctorsList = doctors;
    const tbody = document.getElementById('doctors-tbody');
    tbody.innerHTML = '';
    doctors.forEach(d => {
        tbody.innerHTML += `
            <tr>
                <td>${d.id.substring(0,8)}</td>
                <td>${d.name}</td>
                <td>${d.specialization}</td>
            </tr>
        `;
    });
}

async function loadAppointments() {
    const res = await fetch('/api/appointments');
    const appointments = await res.json();
    const tbody = document.getElementById('appointments-tbody');
    tbody.innerHTML = '';
    appointments.forEach(a => {
        tbody.innerHTML += `
            <tr>
                <td>${a.patientName}</td>
                <td>${a.doctorName}</td>
                <td>${a.date}</td>
                <td><span class="status-badge">${a.status}</span></td>
                <td>
                    <button class="btn-danger" onclick="deleteAppointment('${a.id}')"><i class="fa-solid fa-trash"></i> Cancel</button>
                </td>
            </tr>
        `;
    });
}

function populateDropdowns() {
    // Populate Patient Dropdown
    const patSelect = document.getElementById('appt-patient');
    patSelect.innerHTML = '';
    patientsList.forEach(p => {
        patSelect.innerHTML += `<option value="${p.name}">${p.name}</option>`;
    });

    // Populate Doctor Dropdown
    const docSelect = document.getElementById('appt-doctor');
    docSelect.innerHTML = '';
    doctorsList.forEach(d => {
        docSelect.innerHTML += `<option value="${d.name}">${d.name} - ${d.specialization}</option>`;
    });
}

// Data Creation
async function createPatient(e) {
    e.preventDefault();
    const name = document.getElementById('patient-name').value;
    const contact = document.getElementById('patient-contact').value;
    await fetch('/api/patients', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json'},
        body: JSON.stringify({ name, contact })
    });
    closeModal('patientModal');
    e.target.reset();
    loadPatients();
}

async function createDoctor(e) {
    e.preventDefault();
    const name = document.getElementById('doctor-name').value;
    const specialization = document.getElementById('doctor-spec').value;
    await fetch('/api/doctors', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json'},
        body: JSON.stringify({ name, specialization })
    });
    closeModal('doctorModal');
    e.target.reset();
    loadDoctors();
}

async function createAppointment(e) {
    e.preventDefault();
    const patientName = document.getElementById('appt-patient').value;
    const doctorName = document.getElementById('appt-doctor').value;
    const date = document.getElementById('appt-date').value;
    await fetch('/api/appointments', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json'},
        body: JSON.stringify({ patientName, doctorName, date, status: 'Scheduled' })
    });
    closeModal('appointmentModal');
    e.target.reset();
    loadAppointments();
}

async function deleteAppointment(id) {
    if(confirm("Are you sure you want to cancel this appointment?")) {
        await fetch(`/api/appointments/${id}`, { method: 'DELETE' });
        loadAppointments();
    }
}

// Initial Load
document.addEventListener('DOMContentLoaded', () => {
    loadPatients();
    loadDoctors();
    loadAppointments();
});
