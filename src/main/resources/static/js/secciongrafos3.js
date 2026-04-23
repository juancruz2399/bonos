// =============================
// Variables globales charts
// =============================
let ecoImpactoChart = null;
let ecoBacklogChart = null;


// =============================
// Formato COP
// =============================
function ecoMoney(v){
    return new Intl.NumberFormat('es-CO',{
        style:'currency',
        currency:'COP',
        minimumFractionDigits:0
    }).format(v || 0);
}


// =============================
// Obtener filtros
// =============================
function ecoParams(){

    return {
        inicio : document.getElementById("ecoFechaInicio").value,
        fin    : document.getElementById("ecoFechaFin").value,
        filtro : document.getElementById("ecoFiltroTipo").value,
        tipo   : document.getElementById("ecoGraficaTipo").value
    };
}



// =============================
// Cargar RESUMEN
// =============================
async function ecoLoadResumen(){

    const p = ecoParams();

    const url = `/economico/resumen?filtro=${p.filtro}&inicio=${p.inicio}&fin=${p.fin}`;

    const res = await fetch(url);
    const data = await res.json();

    document.getElementById("ecoTotalActualizacion").innerText = ecoMoney(data.totalActualizacion);
    document.getElementById("ecoTotalCapitalizacion").innerText = ecoMoney(data.totalCapitalizacion);
    document.getElementById("ecoPromedio").innerText = ecoMoney(data.promedio);
    document.getElementById("ecoConValor").innerText = data.conValor ?? 0;
}



// =============================
// Cargar DATOS GRÁFICOS
// =============================
async function ecoLoadCharts(){

    const p = ecoParams();

    const url = `/economico/grafico?filtro=${p.filtro}&inicio=${p.inicio}&fin=${p.fin}`;

    const res = await fetch(url);
    const data = await res.json();

    const labels = data.map(x=>x.label);
    const impacto = data.map(x=>x.valorImpacto);
    const backlog = data.map(x=>x.valorBacklog);

    ecoRenderChart(
        "ecoImpactoChart",
        labels,
        impacto,
        p.tipo,
        "Impacto Económico",
        chart => ecoImpactoChart = chart,
        () => ecoImpactoChart
    );

    ecoRenderChart(
        "ecoBacklogChart",
        labels,
        backlog,
        p.tipo,
        "Backlog Económico",
        chart => ecoBacklogChart = chart,
        () => ecoBacklogChart
    );
}



// =============================
// Render / Update Chart
// =============================
function ecoRenderChart(canvasId, labels, values, tipo, label, setChart, getChart){

    const ctx = document.getElementById(canvasId);

    let chart = getChart();

    if(chart){

        chart.config.type = tipo;
        chart.data.labels = labels;
        chart.data.datasets[0].data = values;
        chart.update();

        return;
    }

    chart = new Chart(ctx,{
        type: tipo,
        data:{
            labels: labels,
            datasets:[{
                label: label,
                data: values
            }]
        },
        options:{
            responsive:true,
            maintainAspectRatio:false
        }
    });

    setChart(chart);
}



// =============================
// Carga general
// =============================
async function ecoReload(){
    await ecoLoadResumen();
    await ecoLoadCharts();
}



// =============================
// EVENTO BOTÓN
// =============================
document.getElementById("btnEcoFiltrar")
        .addEventListener("click", ecoReload);


// =============================
// AUTOLOAD
// =============================
window.addEventListener("load", ()=>{

    const hoy = new Date();
    const inicio = new Date();
    inicio.setMonth(hoy.getMonth()-1);

    document.getElementById("ecoFechaFin").value = hoy.toISOString().slice(0,10);
    document.getElementById("ecoFechaInicio").value = inicio.toISOString().slice(0,10);

    ecoReload();
});