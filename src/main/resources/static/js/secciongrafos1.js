let chartSolicitudes = null;



async function cargarGrafico() {

    const inicio = document.getElementById("fechaInicio").value;
    const fin = document.getElementById("fechaFin").value;
    const filtro = document.getElementById("tipoFiltro").value;
    const tipoGrafica = document.getElementById("tipoGrafica").value;

    if (!inicio || !fin) {
        alert("Selecciona rango de fechas");
        return;
    }

    const response = await fetchSeguro(
        `/grafico-mensual?filtro=${filtro}&inicio=${inicio}&fin=${fin}`
    );

    const data = await response.json();
	console.log(data)
    renderChart(data, tipoGrafica);
}

function renderChart(data, tipo) {

    if (!data.length) {
        alert("Sin datos");
        return;
    }

    // =============================
    // Preparar labels (meses)
    // =============================

    const labels = [...new Set(data.map(d => d.periodo))];

    // =============================
    // Agrupar por serie
    // =============================

    const grupos = [...new Set(data.map(d => d.grupo))];

    const datasets = grupos.map(grupo => {

        const valores = labels.map(label => {
            const item = data.find(d => d.periodo === label && d.grupo === grupo);
            return item ? item.total : 0;
        });

        return {
            label: grupo,
            data: valores,
            borderWidth: 2,
            fill: false
        };
    });

    // =============================
    // Si es pie → simplificamos
    // =============================

    let configData;

    if (tipo === "pie") {

        const totales = grupos.map(g =>
            data
                .filter(d => d.grupo === g)
                .reduce((acc, cur) => acc + cur.total, 0)
        );

        configData = {
            labels: grupos,
            datasets: [{
                data: totales
            }]
        };

    } else {

        configData = {
            labels: labels,
            datasets: datasets
        };
    }

    // =============================
    // Destruir gráfico previo
    // =============================

    if (chartSolicitudes) {
        chartSolicitudes.destroy();
    }

    const ctx = document.getElementById("chartSolicitudes");

    chartSolicitudes = new Chart(ctx, {
        type: tipo,
        data: configData,
        options: {
            responsive: true,
            plugins: {
                legend: { position: "top" },
                title: {
                    display: true,
                    text: "Solicitudes por mes"
                }
            },
            scales: tipo === "pie" ? {} : {
                y: {
                    beginAtZero: true
                }
            }
        }
    });
}
	

