let chart2 = null;

// =============================
// BOTON FILTRAR
// =============================
document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("btnFiltrar")
        .addEventListener("click", cargarGrafico);

    document.getElementById("btnDashboardFiltrar")
        .addEventListener("click", cargarDashboard);
});

// =============================
// CARGAR TODO
// =============================
async function cargarDashboard(){

const inicio = document.getElementById("filtroFechaInicio").value;
const fin = document.getElementById("filtroFechaFin").value;
const filtro = document.getElementById("filtroTipo").value;
const tipoGrafica = document.getElementById("graficaTipo").value;


    await cargarResumen(inicio, fin, filtro);
    await cargarGrafica2(inicio, fin, filtro, tipoGrafica);
}


// =============================
// CARDS + TABLA
// =============================
async function cargarResumen(inicio, fin, filtro){

    const resp = await fetchSeguro(
        `/dashboard/resumen?filtro=${filtro}&inicio=${inicio}&fin=${fin}`
    );

    const data = await resp.json();
	console.log(data)
    let totalRad = 0;
    let totalAsig = 0;
    let totalTra = 0;
    let totalRes = 0;
    let totalAnu = 0;

    const tbody = document.getElementById("tablaDashboard");
    tbody.innerHTML = "";

    data.forEach(r => {

        totalRad += r.radicadas;
        totalAsig += r.asignadas;
        totalTra += r.tramite;
        totalRes += r.resueltas;
        totalAnu += r.anuladas;

        // ===== tabla =====
        tbody.innerHTML += `
            <tr>
                <td>${r.etiqueta}</td>
                <td>${r.radicadas}</td>
                <td>${r.tramite}</td>
                <td>${r.resueltas}</td>
                <td>${r.anuladas}</td>
            </tr>
        `;
    });

    // ===== cards =====
    document.getElementById("cardRadicadas").textContent = totalRad;
document.getElementById("cardAsignadas").textContent = totalAsig;
document.getElementById("cardTramite").textContent = totalTra;
document.getElementById("cardResueltas").textContent = totalRes;
document.getElementById("cardAnuladas").textContent = totalAnu;

}


// =============================
// GRAFICA
// =============================
async function cargarGrafica2(inicio, fin, filtro, tipo){

    const resp = await fetchSeguro(
        `/dashboard/grafico?filtro=${filtro}&inicio=${inicio}&fin=${fin}`
    );

    const data = await resp.json();
	console.log("GRAFICO:",data)
    const labels = [];
    const valores = [];

    data.forEach(r => {

        const anio = r[0];
        const mes = r[1];
        const etiqueta = r[2];
        const total = r[3];

        labels.push(`${mes}/${anio} - ${etiqueta}`);
        valores.push(total);
    });

    if(chart2){
        chart2.destroy();
    }

    const ctx2 = document.getElementById("dashboardChart");


    chart2 = new Chart(ctx2, {
        type: tipo,
        data: {
            labels: labels,
            datasets: [{
                label: "Solicitudes",
                data: valores,
                borderWidth: 2
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio:false,
            animation:true,
            plugins:{
                legend:{ display:true }
            }
        }
    });
}

