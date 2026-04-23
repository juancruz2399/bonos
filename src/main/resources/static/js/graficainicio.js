/* ===============================
   VARIABLES GLOBALES
================================ */
let chartSolicitudes = null;
let tipoAgrupacion = 'MES';     // MES | SEMANA
let tipoGrafica = 'bar';        // bar | line | pie

/* ===============================
   INIT
================================ */
document.addEventListener('DOMContentLoaded', () => {
    setFechasPorDefecto();
    bindEventos();
    cargarResumen();
});

/* ===============================
   EVENTOS UI
================================ */
function bindEventos() {

    document.getElementById('btnFiltrar')
        .addEventListener('click', cargarResumen);

    document.getElementById('tipoAgrupacion')
        .addEventListener('change', e => {
            tipoAgrupacion = e.target.value;
            cargarResumen();
        });

    document.getElementById('tipoGrafica')
        .addEventListener('change', e => {
            tipoGrafica = e.target.value;
            cargarResumen();
        });
}

/* ===============================
   FECHAS POR DEFECTO (último año)
================================ */
function setFechasPorDefecto() {
    const hoy = new Date();
    const inicio = new Date();
    inicio.setFullYear(hoy.getFullYear() - 1);

    document.getElementById('fechaInicio').value =
        inicio.toISOString().split('T')[0];

    document.getElementById('fechaFin').value =
        hoy.toISOString().split('T')[0];
}

/* ===============================
   CARGAR RESUMEN
================================ */
async function cargarResumen() {

    const inicio = document.getElementById('fechaInicio').value;
    const fin = document.getElementById('fechaFin').value;

    if (!inicio || !fin) {
        alert('Debe seleccionar el rango de fechas');
        return;
    }

    const url = `/nuevas/resumen`
        + `?inicio=${inicio}`
        + `&fin=${fin}`
        + `&tipo=${tipoAgrupacion}`;

    try {
        const response = await fetchSeguro(url);
        const data = await response.json();

        const labels = [];
        const valores = [];

        data.forEach(row => {
            if (tipoAgrupacion === 'MES') {
                labels.push(`${row[0]}-${String(row[1]).padStart(2, '0')}`);
            } else {
                labels.push(`${row[0]}-W${row[1]}`);
            }
            valores.push(row[2]);
        });

        renderGrafica(labels, valores);

    } catch (error) {
        console.error('Error cargando resumen:', error);
    }
}

/* ===============================
   RENDER GRÁFICA
================================ */
function renderGrafica(labels, valores) {

    const ctx = document.getElementById('chartSolicitudes');

    if (chartSolicitudes) {
        chartSolicitudes.destroy();
    }

    chartSolicitudes = new Chart(ctx, {
        type: tipoGrafica,
        data: {
            labels,
            datasets: [{
                label: 'Solicitudes nuevas',
                data: valores,
                backgroundColor: 'rgba(61,79,64,0.7)',
                borderColor: 'rgba(61,79,64,1)',
                borderWidth: 2,
                borderRadius: tipoGrafica === 'bar' ? 6 : 0,
                tension: 0.4
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: { display: tipoGrafica !== 'bar' },
                tooltip: {
				    callbacks: {
				        title: (items) => {
				            const label = items[0].label;
				
				            if (tipoAgrupacion === 'SEMANA') {
				                const [year, wk] = label.split('-W');
				                const rango = obtenerRangoSemanaISO(
				                    parseInt(year),
				                    parseInt(wk)
				                );
				
				                return `Semana ${label} (${formatearFecha(rango.inicio)} – ${formatearFecha(rango.fin)})`;
				            }
				
				            return label;
				        },
				        label: ctx => `Total: ${ctx.raw}`
				    }
				}

            },
            onClick: (evt, elements) => {
                if (elements.length > 0) {
                    const index = elements[0].index;
                    abrirDetalle(labels[index]);
                }
            },
            scales: tipoGrafica === 'pie' ? {} : {
                y: { beginAtZero: true }
            }
        }
    });
}
function obtenerRangoSemanaISO(year, week) {

    const simple = new Date(Date.UTC(year, 0, 1 + (week - 1) * 7));
    const dow = simple.getUTCDay();
    const ISOweekStart = new Date(simple);

    if (dow <= 4)
        ISOweekStart.setUTCDate(simple.getUTCDate() - simple.getUTCDay() + 1);
    else
        ISOweekStart.setUTCDate(simple.getUTCDate() + 8 - simple.getUTCDay());

    const inicio = new Date(ISOweekStart);
    const fin = new Date(ISOweekStart);
    fin.setUTCDate(fin.getUTCDate() + 6);

    return {
        inicio: inicio.toISOString().substring(0, 10),
        fin: fin.toISOString().substring(0, 10)
    };
}

function formatearFecha(fecha) {
    const d = (fecha instanceof Date) ? fecha : new Date(fecha);

    return d.toLocaleDateString('es-CO', {
        day: '2-digit',
        month: 'short'
    });
}



/* ===============================
   CLICK → DETALLE
================================ */
async function abrirDetalle(label) {

    const inicio = document.getElementById('fechaInicio').value;
    const fin = document.getElementById('fechaFin').value;

    let params = '';

    // 📅 AGRUPACIÓN POR MES
    if (tipoAgrupacion === 'MES') {
        const mes = parseInt(label.split('-')[1]);
        params = `inicio=${inicio}&fin=${fin}&mes=${mes}`;
    }

    // 📆 AGRUPACIÓN POR SEMANA (ISO)
    else if (tipoAgrupacion === 'SEMANA') {
        const [year, wk] = label.split('-W');
        const rango = obtenerRangoSemanaISO(
            parseInt(year),
            parseInt(wk)
        );

        params = `inicio=${rango.inicio}&fin=${rango.fin}`;
    }

    // 📌 AGRUPACIÓN POR AÑO (si existiera)
    else {
        params = `inicio=${inicio}&fin=${fin}`;
    }
	
    const url = `/nuevas/detalle?${params}`;

    try {
        const response = await fetchSeguro(url);
        const data = await response.json();
        renderDetalleModal(data);
    } catch (error) {
        console.error('Error cargando detalle:', error);
    }
}


/* ===============================
   MODAL DETALLE
================================ */
function renderDetalleModal(data) {
	console.log(data)
    const tbody = document.getElementById('detalleSolicitudesBody');
    tbody.innerHTML = '';
	
    if (!data || data.length === 0) {
        tbody.innerHTML = `
            <tr>
                <td colspan="4" class="text-center text-muted">
                    No hay solicitudes para este período
                </td>
            </tr>`;
    } else {
        data.forEach(s => {
            tbody.innerHTML += `
                <tr>
                    <td>${s.numeroDocumento??''}</td>
                    <td>${s.nombrePersona ?? ''}</td>
                    <td>${formatFecha(s.fechaRadicacion)}</td>
                    <td>${s.quyne}</td>
                </tr>`;
        });
    }

    new bootstrap.Modal(
        document.getElementById('modalDetalleSolicitudes')
    ).show();
}

/* ===============================
   UTILIDADES
================================ */
function formatFecha(fecha) {
    if (!fecha) return '';
    return new Date(fecha).toLocaleDateString('es-CO');
}