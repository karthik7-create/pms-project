document.addEventListener("DOMContentLoaded", () => {

    /* ================= DASHBOARD ================= */

    if (document.getElementById("totalPatients")) {
        animateCounters();
    }

    if (document.getElementById("patientChart")) {
        renderDiseaseChart();
    }

    /* ================= ADD PATIENT ================= */

    const patientForm = document.getElementById("patientForm");

    if (patientForm) {
        patientForm.addEventListener("submit", handlePatientSubmit);
    }
});

/* ---------- Animated Counters ---------- */
function animateCounters() {
    fetch("http://localhost:8081/patients")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to fetch patients");
            }
            return response.json();
        })
        .then(patients => {
            const total = patients.length;

            const maleCount = patients.filter(
                p => p.gender.toLowerCase() === "male"
            ).length;

            const femaleCount = patients.filter(
                p => p.gender.toLowerCase() === "female"
            ).length;

            animateValue("totalPatients", 0, total, 1000);
            animateValue("malePatients", 0, maleCount, 1000);
            animateValue("femalePatients", 0, femaleCount, 1000);
        })
        .catch(error => {
            console.error("Dashboard data error:", error);
        });
}


function animateValue(id, start, end, duration) {
    const element = document.getElementById(id);
    if (!element) return;

    let range = end - start;
    let current = start;
    let increment = end > start ? 1 : -1;
    let stepTime = Math.max(Math.floor(duration / range), 1);

    const timer = setInterval(() => {
        current += increment;
        element.textContent = current;

        if (current === end) {
            clearInterval(timer);
        }
    }, stepTime);
}

/* ---------- Chart.js ---------- */
function renderDiseaseChart() {
    const canvas = document.getElementById("patientChart");
    if (!canvas) return;

    const ctx = canvas.getContext("2d");

    new Chart(ctx, {
        type: "doughnut",
        data: {
            labels: [
                "Diabetes",
                "Heart Disease",
                "Asthma",
                "Hypertension",
                "Others"
            ],
            datasets: [{
                data: [34, 22, 18, 16, 10],
                backgroundColor: [
                    "#3b82f6",
                    "#ef4444",
                    "#22c55e",
                    "#f59e0b",
                    "#8b5cf6"
                ],
                borderWidth: 0
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            cutout: "70%",
            animation: {
                animateRotate: true,
                duration: 1500
            },
            plugins: {
                legend: {
                    position: "bottom",
                    labels: {
                        padding: 20
                    }
                }
            }
        }
    });
}

/* ---------- ADD PATIENT → BACKEND ---------- */
function handlePatientSubmit(event) {
    event.preventDefault();

    const patientData = {
        name: document.getElementById("name").value.trim(),
        age: parseInt(document.getElementById("age").value),
        gender: document.getElementById("gender").value,
        disease: document.getElementById("disease").value.trim(),
        phone: document.getElementById("phone").value.trim()
    };

    fetch("http://localhost:8081/patients", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(patientData)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to register patient");
        }
        return response.json();
    })
    .then(() => {
        window.location.href = "success.html";
    })
    .catch(error => {
        alert("Registration failed. Please try again.");
        console.error(error);
    });
}
