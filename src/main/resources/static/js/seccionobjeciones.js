// Mostrar/Ocultar formulario de nueva objeción
document.getElementById("btnMostrarFormNuevaObjecion")
        .addEventListener("click", () => {
    document.getElementById("formNuevaObjecion").classList.toggle("hidden");
});

// Plegar lista de objeciones
function toggleListaObjeciones() {
    const div = document.getElementById("listaObjeciones");
    div.classList.toggle("hidden");

    const btn = document.getElementById("btnToggleListaObjeciones");
    btn.textContent = div.classList.contains("hidden")
        ? "▼ Ver objeciones asociadas"
        : "▲ Ocultar objeciones asociadas";
}

async function guardarNuevaObjecion() {
	const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;

    // 1. Obtener valores del formulario
     const fecha = document.getElementById("nueva_objecion_fecha").value;
    const radicado = document.getElementById("nueva_objecion_radicado").value.trim();
    const actuacion = document.getElementById("actuacion_objecion").value;
    const observacion = document.getElementById("nueva_objecion_observacion").value.trim();

    // ---------- VALIDACIONES ----------
    if (!fecha) {
        alert("Debes ingresar la fecha.");
        return;
    }

    if (!radicado) {
        alert("Debes ingresar el número de radicado.");
        return;
    }

    if (!actuacion || actuacion === "Selecciona una opción") {
        alert("Debes seleccionar una actuación.");
        return;
    }

    // ---------- OBJETO A ENVIAR ----------
    const data = {
		idSolicitud:idSolicitud,
        fechaObjecion: fecha,
        numeroRadicado: radicado,
        observacion: observacion,
        idActuacion: actuacion
    };

    console.log("Enviando nueva objeción:", data);
	
    // ---------- PETICIÓN ----------
    fetchSeguro(`/objecion/guardar`, {
        method: "POST",

        body: JSON.stringify(data)
    })
    .then(r => {
	    if (!r.ok) return r.text().then(t => { throw new Error(t); });
	    return r.text(); // <---- AQUÍ EL CAMBIO
	})
    .then(resp => {
        console.log("Objeción creada:", resp);

        // Recargar la lista de objeciones
        cargarObjeciones(idSolicitud);
		cargarHistorial(idSolicitud);
        // Limpiar formulario
        document.getElementById("nueva_objecion_fecha").value = "";
        document.getElementById("nueva_objecion_radicado").value = "";
        document.getElementById("actuacion_objecion").value = "Selecciona una opción";
        document.getElementById("nueva_objecion_observacion").value = "";

        // Ocultar formulario
        document.getElementById("formNuevaObjecion").classList.add("hidden");

        alert("Objeción guardada correctamente.");
    })
    .catch(err => {
	    alert("Error al guardar objeción: " + err.message);
	});
}


async function cargarObjeciones(idSolicitud) {
    const contenedor = document.getElementById("contenedorObjeciones");
    contenedor.innerHTML = "<p class='text-gray-500'>Cargando objeciones...</p>";

    try {
        const response = await fetchSeguro(`/objeciones/${idSolicitud}`);
        const objeciones = await response.json();
       

        if (objeciones.length === 0) {
            contenedor.innerHTML = "<p class='text-gray-500'>No hay objeciones registradas.</p>";
            return;
        }

        contenedor.innerHTML = "";

        objeciones.forEach(obj => {
            const html = `
                <div class="border rounded p-3 bg-gray-50" id="obj_${obj.idObjecion}">
                    <div class="flex justify-between items-center mb-2">
                        <span class="font-semibold">Objeción #${obj.numeroRadicado}</span>

                        <div class="space-x-2">
                            <button 
                                class="btn btn-sm bg-purple-700 text-white"
                                onclick="mostrarDetalleObjecion(${obj.idObjecion})">
                                Ver detalle
                            </button>

                            ${obj.terminado 
		                        ? `
		                            <button 
		                                class="btn btn-sm bg-green-700 text-white"
		                                onclick="mostrarDetalleRespuesta(${obj.idObjecion})">
		                                Ver respuesta
		                            </button>
		                          `
		                        : `
		                            <button 
		                                class="btn btn-sm bg-orange-600 text-white"
		                                onclick="toggleResolverObjecion(${obj.idObjecion})">
		                                Resolver Objeción
		                            </button>
		                          `
		                    }
                        </div>
                    </div>
                    <!-- DETALLE RESPUESTA -->
					<div id="detalleResp_${obj.idObjecion}" class="hidden mt-2 p-3 bg-green-50 border rounded">
					    <p><strong>Fecha de respuesta:</strong> ${obj.fechaRespuesta || '—'}</p>
					    <p><strong>Radicado respuesta:</strong> ${obj.numeroRadicadoRespuesta || '—'}</p>
					    <p><strong>Solución:</strong> ${obj.descripcionSolucion || '—'}</p>
					</div>


                    <!-- DETALLE OBJECIÓN -->
                    <div id="detalle_${obj.idObjecion}" class="hidden mt-2 p-3 bg-white border rounded">
                        <p><strong>Fecha:</strong> ${obj.fechaObjecion || '—'}</p>
                        <p><strong>Radicado:</strong> ${obj.numeroRadicado || '—'}</p>
                        <p><strong>Descripción:</strong> ${obj.nombreActuacion || '—'}</p>
                    </div>

                    <!-- FORMULARIO RESOLVER OBJECIÓN -->
                    <div id="resolver_${obj.idObjecion}" class="hidden mt-3 p-3 border rounded bg-gray-100 space-y-3">
                        <h3 class="font-semibold text-lg">Resolver objeción</h3>

                        <label class="block">
                            <span class="font-semibold">Fecha de respuesta:</span>
                            <input type="date" id="fecha_resp_${obj.idObjecion}" class="w-full border p-2 rounded">
                        </label>

                        <label class="block">
                            <span class="font-semibold">Número de radicado de respuesta:</span>
                            <input type="text" id="radicado_resp_${obj.idObjecion}" class="w-full border p-2 rounded">
                        </label>

                        <label class="block">
                            <span class="font-semibold">Descripción / Solución:</span>
                            <textarea id="descripcion_resp_${obj.idObjecion}" class="w-full border p-2 rounded" rows="3"></textarea>
                        </label>

                        <button 
                            class="btn bg-green-600 text-white"
                            onclick="guardarResolucionObjecion(${obj.idObjecion})">
                            Guardar solución
                        </button>
                    </div>
                </div>
            `;
            contenedor.insertAdjacentHTML("beforeend", html);
        });

    } catch (error) {
        console.error("Error cargando objeciones:", error);
        contenedor.innerHTML = "<p class='text-red-600'>Error cargando objeciones.</p>";
    }
}

// -------- MOSTRAR / OCULTAR SECCIONES ----------

function mostrarDetalleObjecion(id) {
    const div = document.getElementById(`detalle_${id}`);
    if (div) div.classList.toggle("hidden");
}

function toggleResolverObjecion(id) {
    const div = document.getElementById(`resolver_${id}`);
    if (div) div.classList.toggle("hidden");
}
function mostrarDetalleRespuesta(id) {
    const div = document.getElementById(`detalleResp_${id}`);
    div.classList.toggle("hidden");
}

// -------- GUARDAR SOLUCIÓN ----------

async function guardarResolucionObjecion(id) {
    const payload = {
        fechaRespuesta: document.getElementById(`fecha_resp_${id}`).value,
        numeroRadicadoRespuesta: document.getElementById(`radicado_resp_${id}`).value,
        descripcionSolucion: document.getElementById(`descripcion_resp_${id}`).value,
        idObjecion: id
    };

    const response = await fetchSeguro(`/objecion/resolver`, {
        method: "POST",
        body: JSON.stringify(payload)
    });

    if (response.ok) {
        alert("✔ Objeción resuelta correctamente");
        cargarObjeciones(VERIFICACION_ID); // Recargar lista
        cargarHistorial(idSolicitud);
    } else {
        alert("⚠ Error al guardar la solución");
    }
}

