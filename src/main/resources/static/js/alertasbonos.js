async function cargarAlertasPanel() {

    const response = await fetch("/api/alertas");
    const alertas = await response.json();

    const contenedor =
        document.getElementById("contenedorAlertas");

    contenedor.innerHTML = "";

    if(alertas.length === 0){
        contenedor.innerHTML =
            `<div class="text-gray-500">
                ✅ No hay alertas pendientes
             </div>`;
        return;
    }

    alertas.forEach(a => {

        contenedor.innerHTML += `
        <div onclick="atenderAlerta(${a.idAlerta})"
             class="bg-[var(--beige)]/30 p-3 rounded-lg cursor-pointer hover:bg-[var(--beige)] transition">

            <div class="font-semibold">
                ⚠️ Solicitud #${a.solicitud.id_Solicitud}
            </div>

            <div class="text-sm">
                ${a.mensaje}
            </div>

            <div class="text-xs opacity-70">
                ${formatearFecha(a.fechaGenerada)}
            </div>
        </div>
        `;
    });
}	

async function atenderAlerta(id){

    await fetch(`/api/alertas/atender/${id}`,{
        method:'PUT'
    });

    cargarAlertasPanel();
    cargarContadorAlertas();
}
function formatearFecha(fecha){

    return new Date(fecha)
        .toLocaleString("es-CO");
}
	