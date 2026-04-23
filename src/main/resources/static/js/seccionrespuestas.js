
// 👉 Mostrar formulario
document.getElementById("btnMostrarFormNuevaRepuesta").addEventListener("click", async () => {
    document.getElementById("formNuevaRespuesta").classList.remove("hidden");
   

    const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;
    await cargarQuynes(idSolicitud, "quynesRespuesta"); // ✅ reemplaza cargarOpcionesQuyne

    $("#quynesRespuesta").select2({
        placeholder: "Seleccione los Quynes",
        allowClear: true
    });
});

// 👉 Ocultar formulario
function cancelarNuevaRespuesta() {
    document.getElementById("formNuevaRespuesta").classList.add("hidden");
    limpiarFormularioNuevaRespuesta();
}

// 👉 Limpiar campos
function limpiarFormularioNuevaRespuesta() {
    const campos = [
        "new_nombreRespuesta",
        "numeroRadicadoRespuesta",
        "fechaRadicacionRespuesta",
        "destinatario"
    ];
    campos.forEach(id => {
        const el = document.getElementById(id);
        if (el) el.value = "";
    });

    const verificacion = document.getElementById("verificacionRespuesta");
    if (verificacion) verificacion.innerHTML = "";

    // Limpiar select2 de quynes si existe
    const quynes = document.getElementById("quynesRespuesta");
    if (quynes) {
        if ($(quynes).data("select2")) {
            $(quynes).val(null).trigger("change");
        } else {
            Array.from(quynes.options).forEach(o => o.selected = false);
        }
    }
}

// ⭐ Cargar opciones del SELECT según la solicitud
async function cargarOpcionesVerificacion() {
    const select = document.getElementById("verificacionRespuesta");
	const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;

    select.innerHTML = `<option value="">Cargando...</option>`;
	
    try {
        const response = await fetchSeguro(`/verificaciones/${idSolicitud}`);
        if (!response.ok) throw new Error("Error al cargar verificaciones");

        const data = await response.json();

        select.innerHTML = `<option value="" disabled selected>Seleccione una verificación</option>`;

        data.forEach(v => {
            const opt = document.createElement("option");
            opt.value = v.idVerificacion;
            opt.textContent = v.nombreVerificacion;  // Ajusta si tu DTO usa otro campo
            select.appendChild(opt);
        });

    } catch (error) {
       
        select.innerHTML = `<option value="">Error al cargar</option>`;
    }
}




async function cargarQuynes(idSolicitud, selectId) {
    try {
        const res = await fetchSeguro(`/radicados/${idSolicitud}`);
        if (!res.ok) throw new Error("Error en la consulta de radicados");

        const data = await res.json();
		console.log(data)
        const select = document.getElementById(selectId);
        if (!select) {
            console.warn("⚠ No se encontró el select:", selectId);
            return;
        }

        select.innerHTML = "<option value=''>Seleccione...</option>";

        data.forEach(item => {
            const option = document.createElement("option");
            option.value = item.idQuyne;
            option.textContent = item.quyne; // ✅ mayúscula igual que el DTO
            select.appendChild(option);
        });

    } catch (error) {
        console.error("❌ Error cargando quynes:", error);
        const select = document.getElementById(selectId);
        if (select) select.innerHTML = "<option>Error cargando datos</option>";
    }
}




// 👉 Guardar nueva respuesta
async function guardarNuevaRespuesta() {
    const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;

    const quynesSelect = document.getElementById("quynesRespuesta");
    const quynesSeleccionados = Array.from(quynesSelect.selectedOptions)
                                    .map(opt => Number(opt.value));

    const dto = {
        idSolicitud:    idSolicitud,
        nombre:         document.getElementById("new_nombreRespuesta").value,
        numeroRadicado: document.getElementById("numeroRadicadoRespuesta").value,
        fechaRadicado:  document.getElementById("fechaRadicacionRespuesta").value,
        destinatario:   document.getElementById("destinatario").value,
        quynes:         quynesSeleccionados
    };

    try {
        const r = await fetchSeguro("/nuevarespuesta", {
            method: "POST",
            body: JSON.stringify(dto)
        });

        const msg = await r.text();

        if (r.ok) {
            alert(msg);
            cargarHistorial(idSolicitud);
            cargarRespuestas(idSolicitud);
            cancelarNuevaRespuesta(); // ← solo aquí, cuando fue exitoso
        } else {
            alert("❌ Error: " + msg);
            // NO llamar cancelar aquí — dejar el formulario abierto para corregir
        }

    } catch (err) {
        console.error("Error al guardar respuesta:", err);
        alert("❌ Error de conexión");
        // NO llamar cancelar aquí tampoco
    }
}
function toggleListaRespuestas() {
    const lista = document.getElementById("listaRespuestas");
    const btn = document.getElementById("btnToggleListaRespuestas");

    if (lista.classList.contains("hidden")) {
        lista.classList.remove("hidden");
        btn.textContent = "▲ Ocultar respuestas asociadas";
    } else {
        lista.classList.add("hidden");
        btn.textContent = "▼ Ver respuestas asociadas";
    }
}



// Limpiar respuestas (si lo necesitas)
function limpiarRespuestas() {
    document.getElementById("contenedorRespuestas").innerHTML = "";
}

async function cargarRespuestas(idSolicitud) {
    const contenedor = document.getElementById("contenedorRespuestas");
    contenedor.innerHTML = "<p class='text-gray-500'>Cargando Respuestas...</p>";

    try {
        const response = await fetchSeguro(`/respuestas/${idSolicitud}`);
        const respuestas = await response.json();
       

        if (respuestas.length === 0) {
            contenedor.innerHTML = "<p class='text-gray-500'>No hay respuestas registradas.</p>";
            return;
        }

        contenedor.innerHTML = "";

        respuestas.forEach(rta => {
            const html = `
                <div class="border rounded p-3 bg-gray-50" id="obj_${rta.idRespuesta}">
                    <div class="flex justify-between items-center mb-2">
                        <span class="font-semibold">Respuesta #${rta.numeroRadicado} a ${rta.destinatario}</span>

                        <div class="space-x-2">
                            <button 
                                class="btn btn-sm bg-purple-700 text-white"
                                onclick="mostrarDetalleRespuestaSolicitud(${rta.idRespuesta})">
                                Ver detalle
                            </button>
    
                        </div>
                    </div>
                    <!-- DETALLE RESPUESTA -->
					<div id="detalleRespuestaSolicitud_${rta.idRespuesta}" class="hidden mt-2 p-3 bg-green-50 border rounded">
					    <p><strong>Fecha de respuesta:</strong> ${rta.fechaRadicado || '—'}</p>
					    <p><strong>Radicado respuesta:</strong> ${rta.numeroRadicado || '—'}</p>
					    <p><strong>Asunto:</strong> ${rta.nombre || '—'}</p>
					</div>


               

            `;
            contenedor.insertAdjacentHTML("beforeend", html);
        });

    } catch (error) {
        console.error("Error cargando respuestas:", error);
        contenedor.innerHTML = "<p class='text-red-600'>Error cargando respuestas.</p>";
    }
}
function mostrarDetalleRespuestaSolicitud(id) {
    const div = document.getElementById(`detalleRespuestaSolicitud_${id}`);
    div.classList.toggle("hidden");
}

document.getElementById("guardarEstudio").addEventListener("click", async () => {

    const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;

    const resp  = await fetchSeguro(`/estudio/validar/${idSolicitud}`);
    const texto = await resp.text();

    if (!resp.ok) {
        // Separar errores por " | " y mostrarlos como lista
        const errores = texto.split(" | ");
        const html = errores.length > 1
            ? `<ul style="text-align:left;padding-left:1.2rem">
                   ${errores.map(e => `<li style="margin-bottom:.4rem">${e}</li>`).join("")}
               </ul>`
            : texto;

        Swal.fire({
            title:  "Validación fallida",
            html,
            icon:   "error"
        });
    } else {
        Swal.fire({
            title: "Correcto",
            text:  texto,
            icon:  "success"
        }).then(() => {
            location.reload();
        });
    }
});