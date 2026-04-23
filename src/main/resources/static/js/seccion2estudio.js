let actuacionesLista = [];

// ===============================
//  LLENAR TABLA SECCIÓN 2
// ===============================
function cargarTablaHistoriaLaboral() {
    const tbody = document.getElementById("tablaHistoriaLaboral");

    tbody.innerHTML = `
        <tr>
            <td colspan="7" class="text-center py-4 text-gray-400 animate-pulse">
                Cargando verificaciones...
            </td>
        </tr>
    `;

    fetchSeguro("/solicitudesasignadas")   // 🔧 AJUSTA TU ENDPOINT
        .then(res => res.json())
        .then(data => {
            tbody.innerHTML = "";

            if (!data.length) {
                tbody.innerHTML = `
                    <tr>
                        <td colspan="7" class="text-center text-gray-400 py-4">
                            No existen verificaciones registradas.
                        </td>
                    </tr>
                `;
                return;
            }
			
            data.forEach(item => {
                const row = `
                    <tr>
                        <td>${item.idSolicitud}</td>
                        <td>${item.nombrePersona}</td>
                        <td>${item.tipoBono}</td>
                        <td>${item.concurrencia || "—"}</td>
                        <td>${item.causal || "—"}</td>
                        <td>
                            <span class="badge ${
                                item.estado === "Pendiente" ? "badge-warning" : "badge-success"
                            }">${item.estado}</span>
                        </td>
                        <td class="text-center">
                            <button onclick="abrirModalUnico(${item.idSolicitud})" 
                                class="btn btn-xs bg-[var(--verde-militar)] text-white hover:bg-[#5c6240]">
                                Ver
                            </button>
                            
                           
                        </td>
                    </tr>
                `;

                tbody.insertAdjacentHTML("beforeend", row);
            });
        })
        .catch(err => {
            console.error(err);
            tbody.innerHTML = `
                <tr>
                    <td colspan="7" class="text-center text-red-500 py-4">
                        Error al cargar la información.
                    </td>
                </tr>
            `;
        });
}


// ===============================
//  MODAL UNIFICADO
// ===============================
const modalUnico = document.getElementById("modalUnico");
const cerrarModalUnico = document.getElementById("cerrarModalUnico");

cerrarModalUnico.addEventListener("click", () => {
    modalUnico.classList.add("hidden");
});

function abrirModalUnico(id) {
    modalUnico.classList.add("modal-open");
    modalUnico.classList.remove("hidden");
	modalUnico.dataset.idSolicitud = id;   // ← Guardamos el ID aquí

    cargarInfoSolicitud(id);
    //cargarChecklist(id);
    cargarHistorial(id);
    cargarHistorialChecklist(id); 
    cargarObjeciones(id);
    cargarQuynes(id);
    cargarRespuestas(id);
}

cerrarModalUnico.addEventListener("click", () => {
    modalUnico.classList.remove("modal-open");
    modalUnico.classList.add("hidden");
});



// ===============================
//  CARGAR INFO DE SOLICITUD
// ===============================
function cargarInfoSolicitud(id) {
    const cont = document.getElementById("infoSolicitud");

    cont.innerHTML = `
        <p class="text-gray-400 animate-pulse">Cargando información...</p>
    `;

    fetchSeguro(`/solicitud/${id}`)
        .then(res => res.json())
        .then(data => {
		
            cont.innerHTML = `
                <div class="grid grid-cols-2 gap-4 text-sm">
                    <p><strong>ID:</strong> ${data.idSolicitud}</p>
                    <p><strong>Persona:</strong> ${data.nombrePersona}</p>
                   
                    <p><strong>Estado:</strong> ${data.estado}</p>
                    <p><strong>Concurrencia:</strong> ${data.concurrencia || "—"}</p>
                    <p><strong>Causal:</strong> ${data.causal || "—"}</p>
                    <p><strong>Cedula:</strong> ${data.numeroDocumento || "—"}</p>
                </div>
            `;
        });
}


// ===============================
//  CHECKLIST (SECCIÓN 1 DEL MODAL)
// ===============================
function cargarChecklist(id) {
    const cont = document.getElementById("contenedorChecklist");

    cont.innerHTML = `
        <p class="text-gray-400 animate-pulse">Cargando checklist...</p>
    `;

    fetchSeguro(`/verificaciones/${id}`)
        .then(res => res.json())
        .then(items => {
            
			console.log("prueba")
            items.forEach(item => {
                cont.insertAdjacentHTML(
                    "beforeend",
                    `
                    <div class="p-4 border rounded-xl shadow-sm bg-gray-50">
                        <label class="font-semibold">${item.nombre_verificacion}</label>
                        <select class="select select-bordered w-full mt-2" data-id="${item.id_Verificacion}">
                            <option value="">Seleccione...</option>
                             <option value="Si" ${item.cumple === true ? "selected" : ""}>Sí</option>
                            <option value="No" ${item.cumple === false ? "selected" : ""}>No</option>
                        </select>
                    </div>
                    `
                );
            });
        });
}
	

	
	document.getElementById("btnMostrarFormNuevaVerificacion")
    .addEventListener("click", () => {
        document.getElementById("formNuevaVerificacion").classList.remove("hidden");
    });
function cargarHistorialChecklist(id) {
    const cont = document.getElementById("listaHistorialChecklist");
	const block = document.getElementById("historialChecklist");
    cont.innerHTML = `
        <p class="text-gray-400 animate-pulse">Cargando historial...</p>
    `;

    fetchSeguro(`/verificaciones/${id}`)
        .then(res => res.json())
        .then(lista => {

      
            cont.innerHTML = "";

            // si no llega un array
            if (!Array.isArray(lista)) {
                cont.innerHTML = `<p class="text-red-500">Error: La respuesta del servidor no es una lista.</p>`;
                return;
            }

            if (!lista.length) {
                cont.innerHTML = `<p class="text-gray-500">No existen verificaciones registradas.</p>`;
                return;
            }
			block.classList.remove("hidden");
            lista.forEach(item => {
                const itemId = `verif_${item.idVerificacion}`;
                const isChecklist = item.checklist === true;
                const isConfirmado = item.confirmacion === true;
			
                let bloque = `
				    <div class="border p-2 rounded-lg bg-gray-50 shadow-sm space-y-1 text-sm relative">
				
				        <!-- BOTÓN EDITAR ARRIBA DERECHA -->
				        <button class="absolute top-2 right-2 p-1 rounded hover:bg-gray-200"
				            onclick="toggleEditarVerificacion('${itemId}', ${item.idVerificacion})"
				            title="Editar verificación">
				
				            <!-- ÍCONO EDITAR (Lápiz) -->
				            <svg xmlns="http://www.w3.org/2000/svg" class="h-4 w-4 text-blue-600" fill="none"
				                viewBox="0 0 24 24" stroke="currentColor" stroke-width="2">
				                <path stroke-linecap="round" stroke-linejoin="round"
				                    d="M11 5h2m2.586 2.586a2 2 0 010 2.828l-7.086 7.086a2 2 0 01-1.414.586H5v-2.086a2 2 0 01.586-1.414l7.086-7.086a2 2 0 012.828 0z" />
				            </svg>
				
				        </button>

						<button class="absolute top-2 right-10 p-1 rounded hover:bg-gray-200"
						    onclick="eliminarVerificacion(${item.idVerificacion}, ${id})"
						    title="Eliminar verificación">
						    <svg xmlns="http://www.w3.org/2000/svg" class="h-4 w-4 text-red-600" fill="none"
						        viewBox="0 0 24 24" stroke="currentColor" stroke-width="2">
						        <path stroke-linecap="round" stroke-linejoin="round"
						            d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
						    </svg>
						</button>
				        <p class="font-semibold mt-6">${item.nombreVerificacion}</p>
				
				        <p class="text-sm text-gray-700">
				            <strong>Fecha verificación:</strong> 
				            ${item.fecha_ultima_actualizacion || "—"}
				        </p>
				`;


				bloque += `
				    <div id="${itemId}_editar_form" class="hidden mt-3 space-y-3 p-3 border rounded bg-white">
				
				        <h3 class="font-semibold text-lg mb-2">Editar verificación</h3>
				
				        <div>
				            <label class="font-semibold">Nombre:</label>
				            <input class="input input-bordered w-full" id="${itemId}_editar_nombre"/>
				        </div>
				
				        <div>
				            <label class="font-semibold">¿Cumple?</label>
				            <select class="input input-bordered w-full" id="${itemId}_editar_cumple">
				                <option value="true">Sí</option>
				                <option value="false">No</option>
				            </select>
				        </div>
				
				        ${!isChecklist ? `
				        <div>
				            <label class="font-semibold">Número de radicado:</label>
				            <input class="input input-bordered w-full" id="${itemId}_editar_numeroRadicado_verificacion"/>
				        </div>
				
				        <div>
				            <label class="font-semibold">Fecha radicación:</label>
				            <input type="date" class="input input-bordered w-full"
				                id="${itemId}_editar_fecha_radicacion_verificacion"/>
				        </div>
				        ` : `
				        <!-- Campos ocultos para que guardarEdicionVerificacion no falle al leerlos -->
				        <input type="hidden" id="${itemId}_editar_numeroRadicado_verificacion" value="">
				        <input type="hidden" id="${itemId}_editar_fecha_radicacion_verificacion" value="">
				        `}
				
				        <button class="btn bg-green-700 text-white mt-3"
				            onclick="guardarEdicionVerificacion('${itemId}', ${item.idVerificacion})">
				            Guardar cambios
				        </button>
				
				    </div>
				`;




                // === CASO 1: CHECKLIST ===
                if (isChecklist) {
                    bloque += `
                        <p><strong>Confirmación:</strong> ${item.cumple ? "Sí" : "No"}</p>
                        <p><strong>Observación:</strong> ${item.observacion || "—"}</p>
                    `;
                }

                // === CASO 2: NO CHECKLIST Y NO CONFIRMADO ===
                else if (!isChecklist && !isConfirmado) {
				    bloque += `
				        <!-- ── Botones principales ─────────────────────────────────── -->
				        <div class="flex gap-2 flex-wrap">
				            <button class="btn btn-sm bg-green-600 text-white"
				                onclick="toggleModoCetil('${itemId}', 'cetil')">
				                Realizar verificación CETIL
				            </button>
				            <button class="btn btn-sm bg-red-700 text-white"
				                onclick="toggleModoCetil('${itemId}', 'negacion')">
				                Negación CETIL
				            </button>
				        </div>
				
				        <!-- ── Formulario unificado ───────────────────────────────── -->
				        <div id="${itemId}_form" class="hidden mt-3 border rounded-lg overflow-hidden">
				
				            <!-- Selector de modo -->
				            <div class="flex border-b">
				                <button id="${itemId}_tabCetil"
				                    onclick="cambiarModoCetil('${itemId}', 'cetil')"
				                    class="flex-1 py-2 text-sm font-semibold text-center
				                           bg-green-700 text-white transition">
				                    📋 Verificación CETIL
				                </button>
				                <button id="${itemId}_tabNegacion"
				                    onclick="cambiarModoCetil('${itemId}', 'negacion')"
				                    class="flex-1 py-2 text-sm font-semibold text-center
				                           bg-gray-100 text-gray-600 hover:bg-gray-200 transition">
				                    ❌ Negación CETIL
				                </button>
				            </div>
				
				            <!-- ── Panel CETIL normal ─────────────────────────────── -->
				            <div id="${itemId}_panelCetil" class="p-4 space-y-3 bg-white">
				
				                <div>
				                    <label class="font-semibold text-sm">Número CETIL:</label>
				                    <input class="input input-bordered w-full"
				                           id="${itemId}_numero" placeholder="Ej: CETIL-2024-001"/>
				                </div>
				
				                <div>
				                    <label class="font-semibold text-sm">Fecha CETIL:</label>
				                    <input type="date" class="input input-bordered w-full"
				                           id="${itemId}_fecha"/>
				                </div>
				
				                <div>
				                    <label class="font-semibold text-sm">Número de radicado:</label>
				                    <select class="input input-bordered w-full"
				                            id="${itemId}_quyne">
				                        <option value="">Cargando...</option>
				                    </select>
				                </div>
				
				                <div>
				                    <label class="font-semibold text-sm">Fecha radicado:</label>
				                    <input type="date" class="input input-bordered w-full"
				                           id="${itemId}_fecharadicado"/>
				                </div>
				
				                <div>
				                    <label class="font-semibold text-sm">Observación:</label>
				                    <textarea class="textarea textarea-bordered w-full"
				                              id="${itemId}_observacion"
				                              placeholder="Observaciones de la verificación..."></textarea>
				                </div>
				
				                <div class="space-y-2">
				                    <p class="font-semibold text-sm">Rangos de fechas</p>
				                    <div id="${itemId}_rangos"></div>
				                    <button class="btn btn-xs bg-blue-600 text-white"
				                        onclick="agregarRango('${itemId}')">
				                        + Agregar rango
				                    </button>
				                </div>
				
				                <button class="btn bg-green-700 text-white mt-2 w-full"
				                    onclick="guardarCetil('${itemId}', ${item.idVerificacion})">
				                    Guardar verificación CETIL
				                </button>
				            </div>
				
				            <!-- ── Panel Negación ─────────────────────────────────── -->
				            <div id="${itemId}_panelNegacion"
				                 class="hidden p-4 space-y-3 bg-white">
				
				                <!-- Aviso -->
				                <div class="flex items-start gap-2 bg-red-50 border border-red-200
				                            rounded-lg px-4 py-3 text-xs text-red-800">
				                    <svg xmlns="http://www.w3.org/2000/svg"
				                         class="h-4 w-4 shrink-0 mt-0.5 text-red-500"
				                         fill="none" viewBox="0 0 24 24" stroke="currentColor">
				                        <path stroke-linecap="round" stroke-linejoin="round"
				                              stroke-width="2"
				                              d="M12 9v2m0 4h.01M10.29 3.86L1.82 18a2 2 0 001.71
				                                 3h16.94a2 2 0 001.71-3L13.71 3.86a2 2 0 00-3.42 0z"/>
				                    </svg>
				                    Registra que no se pudo obtener historia laboral y
				                    <strong class="mx-1">no existe CETIL</strong>
				                    para esta verificación.
				                </div>
				
				                <div>
				                    <label class="font-semibold text-sm">
				                        Motivo / Observación
				                        <span class="text-red-500">*</span>
				                    </label>
				                    <textarea class="textarea textarea-bordered w-full mt-1"
				                              id="${itemId}_motivoNegacion"
				                              rows="4"
				                              placeholder="Describe por qué no se obtuvo historia laboral o el CETIL fue negado...">
				                    </textarea>
				                </div>
				
				                <button class="btn bg-red-700 text-white mt-2 w-full"
				                    onclick="guardarNegacionCetil('${itemId}',
				                                                  ${item.idVerificacion},
				                                                  ${item.idSolicitud})">
				                    Registrar negación CETIL
				                </button>
				            </div>
				
				        </div>
				    `;
				
				    // Carga quynes en el select después de insertar el HTML
				    setTimeout(() => cargarQuynesEnSelect(item.idSolicitud, `${itemId}_quyne`), 0);
				}

                // === CASO 3: NO CHECKLIST Y CONFIRMADO ===
                else if (!isChecklist && isConfirmado) {
					
					bloque += `
				        <button class="btn btn-sm bg-blue-600 text-white" 
				            onclick="mostrarDetalleCetil('${itemId}', ${item.idVerificacion})">
				            Ver detalles CETIL
				        </button>
						
				        <div id="${itemId}_resumen" class="hidden mt-3 p-3 border rounded bg-white space-y-2">
				            <p class="text-gray-500">Cargando información CETIL...</p>
				        
				        	
				        </div>
				        
				        
				    `;
                }
                
				
                bloque += `</div>`;
                cont.insertAdjacentHTML("beforeend", bloque);
                cargarQuynes(item.idSolicitud, `${itemId}_quyne`);

            });
        });
}




function toggleFormularioCetil(id) {
    document.getElementById(`${id}_form`).classList.toggle("hidden");
}

function toggleResumenCetil(id) {
    document.getElementById(`${id}_resumen`).classList.toggle("hidden");
}
function agregarRango(id) {
    const cont = document.getElementById(`${id}_rangos`);

    const index = cont.children.length;

    cont.insertAdjacentHTML("beforeend", `
        <div class="flex items-center gap-2">
            <input type="date" class="input input-bordered" id="${id}_inicio_${index}" />
            <input type="date" class="input input-bordered" id="${id}_fin_${index}" />
            <button class="btn btn-xs btn-error" onclick="this.parentNode.remove()">X</button>
        </div>
    `);
}
function guardarCetil(id, idVerificacion) {
    const numero = document.getElementById(`${id}_numero`).value;
    const fecha = document.getElementById(`${id}_fecha`).value;
    const observacion = document.getElementById(`${id}_observacion`).value;
	const fechaRadicado = document.getElementById(`${id}_fecharadicado`).value;
    const idQuyne = document.getElementById(`${id}_quyne`)?.value;
	console.log("ID enviado a backend:", idQuyne, typeof idQuyne);

	if (!idQuyne) {
	    alert("Debe seleccionar un número de radicado.");
	    return;
	}

    const rangosCont = document.getElementById(`${id}_rangos`);
    const rangos = [];

    [...rangosCont.children].forEach((row, i) => {
        const inicio = document.getElementById(`${id}_inicio_${i}`).value;
        const fin = document.getElementById(`${id}_fin_${i}`).value;

        if (inicio && fin) {
            rangos.push({ fecha_inicio: inicio, fecha_final: fin });
        }
    });

    fetchSeguro("/cetil/guardar-cetil", {
        method: "POST",
        body: JSON.stringify({
            idVerificacion,
            numeroCetil: numero,
            fechaCetil: fecha,
           
            fechaRadicado:fechaRadicado,
            observacion,
            rangos
        })
    })
    .then(res => {
        if (!res.ok) throw new Error();
        alert("Verificación CETIL guardada correctamente");

        // Recargar historial
        const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;
        cargarHistorialChecklist(idSolicitud);
        cargarHistorial(idSolicitud);
    })
    .catch(() => alert("Error al guardar CETIL"));
}

function cancelarNuevaVerificacion() {
    document.getElementById("formNuevaVerificacion").classList.add("hidden");
    limpiarFormNuevaVerificacion();
}

function limpiarFormNuevaVerificacion() {
    document.getElementById("new_nombreVerificacion").value = "";
    document.getElementById("numeroRadicadoVerificacion").value = "";

    document.getElementById("fechaRadicacionVerificacion").value = "";
}
function toggleEditarVerificacion(itemId, idVerificacion) {
    const form = document.getElementById(`${itemId}_editar_form`);
    form.classList.toggle("hidden");

    if (!form.dataset.loaded) {
        cargarDatosVerificacion(itemId, idVerificacion);
        form.dataset.loaded = true;
    }
}
async function eliminarVerificacion(idVerificacion, idSolicitud) {
    if (!confirm("¿Estás seguro de eliminar esta verificación?")) return;

    try {
        const resp = await fetchSeguro(`/eliminar-verificacion/${idVerificacion}`, {
		    method: "POST"
		});

        if (resp.ok) {
            alert("✅ Verificación eliminada correctamente");
            cargarHistorialChecklist(idSolicitud);
        } else {
            const errorText = await resp.text();
            alert("❌ Error al eliminar: " + errorText);
            console.log(errorText);
        }
    } catch (err) {
        console.error("Error:", err);
        alert("❌ Error de conexión");
    }
}
async function cargarDatosVerificacion(itemId, idVerificacion) {
    try {
        const resp = await fetchSeguro(`/buscar/verificacion/${idVerificacion}`);
        if (!resp.ok) {
            console.error("Error al obtener datos");
            return;
        }

        const data = await resp.json();
		console.log(data)
        // === LLENAR CAMPOS ===
        document.getElementById(`${itemId}_editar_cumple`).value =
            data.cumple ? "true" : "false";

		document.getElementById(`${itemId}_editar_nombre`).value =
            data.nombreVerificacion || "";

       
        document.getElementById(`${itemId}_editar_numeroRadicado_verificacion`).value =
            data.numeroRadicado || "";

        
        document.getElementById(`${itemId}_editar_fecha_radicacion_verificacion`).value =
            data.fecha_radicacion || "";

    } catch (error) {
        console.error("Error cargando verificación:", error);
    }
}
async function guardarEdicionVerificacion(itemId, idVerificacion) {
    const payload = {
        idVerificacion: idVerificacion,
        cumple: document.getElementById(`${itemId}_editar_cumple`).value === "true",
		nombreVerificacion: document.getElementById(`${itemId}_editar_nombre`).value ,
		
        numeroRadicado: document.getElementById(`${itemId}_editar_numeroRadicado_verificacion`).value,
        fecha_radicacion: document.getElementById(`${itemId}_editar_fecha_radicacion_verificacion`).value || null
    };
    const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;

	console.log(payload)
    try {
        const resp = await fetchSeguro(`/verificaciones/editar`, {
            method: "PUT",
         
            body: JSON.stringify(payload)
        });

        if (resp.ok) {
            alert("Verificación actualizada correctamente");
            cargarHistorialChecklist(idSolicitud);
            cargarHistorial(idSolicitud);
        } else {
            const errorText = await resp.text();
            alert("Error al actualizar la verificación:\n" + errorText);
        }
    } catch (error) {
        console.error("Error al guardar verificación:", error);
        alert("Hubo un error al guardar la verificación.");
    }
}


function guardarNuevaVerificacion() {
    const nombreVerificacion = document.getElementById("new_nombreVerificacion").value.trim();
    const numeroRadicadoVerificacion = document.getElementById("numeroRadicadoVerificacion").value;
    const fechaRadicacionVerificacion = document.getElementById("fechaRadicacionVerificacion").value;
    const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;

    if (!nombreVerificacion || numeroRadicadoVerificacion === "") {
        alert("Debe llenar los campos obligatorios.");
        return;
    }

    fetchSeguro("/verificaciones/nueva", {
        method: "POST",
        body: JSON.stringify({
            idSolicitud,
            nombreVerificacion,
            numeroRadicado: numeroRadicadoVerificacion,
            fecha_radicacion: fechaRadicacionVerificacion
        })
    })
    .then(res => {
        if (!res.ok) throw new Error("Error al guardar");
        return res;
    })
    .then(() => {
        alert("Verificación creada correctamente");

        cancelarNuevaVerificacion(); // Oculta formulario y limpia
        //cargarChecklist(idSolicitud); // Recarga checklist
        cargarHistorialChecklist(idSolicitud);
        cargarHistorial(idSolicitud);
    })
    .catch(err => {
        
        alert("Error al crear la verificación");
    });
}
function mostrarDetalleCetil(itemId, idVerificacion) {
    const cont = document.getElementById(`${itemId}_resumen`);

    // Toggle visual
    cont.classList.toggle("hidden");

    // Si ya está cargado y solo estamos mostrando/ocultando → salir
    if (cont.dataset.loaded === "true") return;

    cont.innerHTML = `<p class="text-gray-500 animate-pulse">Cargando información CETIL...</p>`;

    fetchSeguro(`/cetil/buscar-cetil/${idVerificacion}`, {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(res => {
        if (!res.ok) throw new Error("Error al consultar CETIL");
        return res.json();
    })
    .then(data => {

		// guardar idCetil para edición
        const idCetil = data.idCetil || null;
        
        const rangosHTML = (data.rangos?.length > 0)
            ? data.rangos
                .map(r => `<li>${r.fecha_inicio} → ${r.fecha_final}</li>`)
                .join("")
            : `<p class="text-gray-600">No hay rangos registrados.</p>`;

        cont.innerHTML = `
            <p><strong>Número CETIL:</strong> ${data.numeroCetil || "—"}</p>
            <p><strong>Fecha CETIL:</strong> ${data.fechaCetil || "—"}</p>
            <p><strong>Observación:</strong> ${data.observacion || "—"}</p>

            <p class="font-semibold mt-3">Rangos CETIL:</p>
            <ul class="list-disc ml-5">
                ${rangosHTML}
            </ul>

            <!-- BOTÓN EDITAR CETIL -->
            <button class="btn btn-sm bg-yellow-600 text-white mt-3"
                onclick="editarCetil('${itemId}', ${idVerificacion}, ${idCetil})">
                Editar cetil
            </button>

            <!-- CONTENEDOR VACÍO: aquí cargará el formulario de edición -->
            <div id="${itemId}_editContainer" class="hidden mt-4 p-3 border rounded bg-white"></div>
        `;
		cont.dataset.idCetil = idCetil;
        cont.dataset.loaded = "true"; // evitar recargas innecesarias
    })
    .catch(() => {
        cont.innerHTML = `<p class="text-red-500">Error al cargar detalle CETIL.</p>`;
    });
}
function editarCetil(itemId, idVerificacion, idCetil) {
    const cont = document.getElementById(`${itemId}_editContainer`);
    cont.classList.remove("hidden");
    cont.innerHTML = `<p class="text-gray-500 animate-pulse">Cargando formulario...</p>`;

    fetchSeguro(`/cetil/buscar-cetil/${idVerificacion}`)
        .then(r => r.json())
        .then(data => {

            cont.innerHTML = `
                <p class="font-semibold mb-2 text-gray-800">Editar verificación CETIL</p>
				<input type="hidden" id="${itemId}_idCetil" value="${idCetil || ''}">

                <div>
                    <label class="font-semibold">Número CETIL:</label>
                    <input class="input input-bordered w-full"
                        id="${itemId}_edit_numero" value="${data.numeroCetil || ""}">
                </div>

                <div>
                    <label class="font-semibold">Fecha CETIL:</label>
                    <input type="date" class="input input-bordered w-full"
                        id="${itemId}_edit_fecha" value="${data.fechaCetil || ""}">
                </div>

                <div>
                    <label class="font-semibold">Número de radicado:</label>
                    <select class="input input-bordered w-full" id="${itemId}_edit_quyne">
                        <option>Cargando...</option>
                    </select>
                </div>

                <div>
                    <label class="font-semibold">Fecha radicado:</label>
                    <input type="date" class="input input-bordered w-full"
                        id="${itemId}_edit_fecharadicado" value="${data.fechaRadicado || ""}">
                </div>

                <div>
                    <label class="font-semibold">Observación:</label>
                    <textarea class="textarea textarea-bordered w-full"
                        id="${itemId}_edit_observacion">${data.observacion || ""}</textarea>
                </div>

                <div class="space-y-2 mt-3">
                    <p class="font-semibold">Rangos de fechas</p>
                    <div id="${itemId}_edit_rangos"></div>

                    <button class="btn btn-xs bg-blue-600 text-white"
                        onclick="agregarRango('${itemId}_edit')">
                        + Agregar rango
                    </button>
                </div>

                <button class="btn bg-green-700 text-white mt-3"
                    onclick="guardarEdicionCetil('${itemId}', ${idVerificacion})">
                    Guardar cambios
                </button>
            `;

            // === Cargar QUYNE ===
            cargarQuynes(data.idSolicitud, `${itemId}_edit_quyne`)
                .then(() => {
                    document.getElementById(`${itemId}_edit_quyne`).value = data.idQuyne || "";
                });

            // === Cargar rangos existentes ===
            const contRangos = document.getElementById(`${itemId}_edit_rangos`);
            contRangos.innerHTML = "";

            if (data.rangos && data.rangos.length) {
                data.rangos.forEach((rango, i) => {
                    contRangos.insertAdjacentHTML("beforeend", `
                        <div class="flex items-center gap-2">
							<input type = "hidden" id = "${itemId}_rangocetil_${i}" value = "${rango.idRangocetil}">
                            <input type="date" class="input input-bordered"
                                id="${itemId}_edit_inicio_${i}" value="${rango.fecha_inicio}">
                            <input type="date" class="input input-bordered"
                                id="${itemId}_edit_fin_${i}" value="${rango.fecha_final}">
                            <button class="btn btn-xs btn-error"
                                onclick="this.parentNode.remove()">X</button>
                        </div>
                    `);
                });
            }
        });
}

function guardarEdicionCetil(itemId, idVerificacion) {
	const idSolicitud = document.getElementById("modalUnico").dataset.idSolicitud;

    const payload = {
        idCetil: document.getElementById(`${itemId}_idCetil`).value || null,
        numeroCetil: document.getElementById(`${itemId}_edit_numero`).value,
        fechaCetil: document.getElementById(`${itemId}_edit_fecha`).value,
        idQuyne: document.getElementById(`${itemId}_edit_quyne`).value,
        fechaRadicado: document.getElementById(`${itemId}_edit_fecharadicado`).value,
        observacion: document.getElementById(`${itemId}_edit_observacion`).value,
        rangos: []
    };

    // === Obtener rangos ===
    const cont = document.getElementById(`${itemId}_edit_rangos`);
    const inputs = cont.querySelectorAll("div");

    inputs.forEach(row => {
        const inicio = row.querySelector("input[id*='inicio']").value;
        const fin = row.querySelector("input[id*='fin']").value;
		const idRangocetil = row.querySelector("input[id*='rangocetil']").value;
		
										
        if (inicio && fin) {
            payload.rangos.push({
                fecha_inicio: inicio,
                fecha_final: fin,
                idRangocetil:idRangocetil,
            });
        }
    });

    fetchSeguro(`/cetil/editar-cetil`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    })
    .then(r => {
        if (!r.ok) throw new Error();
        return r.text();
    })
    .then(() => {
        alert("Actualizado", "La verificación CETIL fue modificada exitosamente.", "success");
        cargarHistorialChecklist(idSolicitud);
        cargarHistorial(idSolicitud);
    })
    .catch(() => {
        alert("Error", "No se pudo actualizar la verificación.", "error");
    });
}

let actuacionesOptionsHTML = "";

function cargarActuaciones() {
    fetchSeguro("/actuaciones/listar")
        .then(res => res.json())
        .then(lista => {
            actuacionesOptionsHTML = `
                <option value="">Seleccione una actuación</option>
                ${lista.map(a => `
                    <option value="${a.idActuacion}">${a.nombre}</option>
                `).join("")}
            `;
        })
        .catch(err => {
            console.error("Error al cargar actuaciones:", err);
            actuacionesOptionsHTML = `<option value="">Error cargando actuaciones</option>`;
        });
}

cargarActuaciones(); // 🔥 IMPORTANTE: llamar al iniciar página

// ── Abre el formulario y activa el modo indicado ──────────────────────────
function toggleModoCetil(itemId, modo) {
  const form = document.getElementById(`${itemId}_form`);
  const yaAbierto = !form.classList.contains("hidden");
  const modoActual = form.dataset.modo;

  // Si está abierto en el mismo modo, cierra
  if (yaAbierto && modoActual === modo) {
    form.classList.add("hidden");
    return;
  }

  form.classList.remove("hidden");
  cambiarModoCetil(itemId, modo);
}

// ── Cambia entre panel CETIL y panel Negación ─────────────────────────────
function cambiarModoCetil(itemId, modo) {
  const form          = document.getElementById(`${itemId}_form`);
  const panelCetil    = document.getElementById(`${itemId}_panelCetil`);
  const panelNegacion = document.getElementById(`${itemId}_panelNegacion`);
  const tabCetil      = document.getElementById(`${itemId}_tabCetil`);
  const tabNegacion   = document.getElementById(`${itemId}_tabNegacion`);

  form.dataset.modo = modo;

  if (modo === "cetil") {
    panelCetil.classList.remove("hidden");
    panelNegacion.classList.add("hidden");
    tabCetil.classList.replace("bg-gray-100", "bg-green-700");
    tabCetil.classList.replace("text-gray-600", "text-white");
    tabNegacion.classList.replace("bg-green-700", "bg-gray-100");
    tabNegacion.classList.replace("text-white", "text-gray-600");
  } else {
    panelNegacion.classList.remove("hidden");
    panelCetil.classList.add("hidden");
    tabNegacion.classList.replace("bg-gray-100", "bg-red-700");
    tabNegacion.classList.replace("text-gray-600", "text-white");
    tabCetil.classList.replace("bg-green-700", "bg-gray-100");
    tabCetil.classList.replace("text-white", "text-gray-600");
  }
}

// ── Guardar negación CETIL ────────────────────────────────────────────────
async function guardarNegacionCetil(itemId, idVerificacion, idSolicitud) {
  const motivo = document.getElementById(`${itemId}_motivoNegacion`)?.value?.trim();

  if (!motivo) {
    alert("El motivo de la negación es obligatorio.");
    return;
  }

  const btn = document.querySelector(
    `#${itemId}_panelNegacion button.bg-red-700`
  );
  if (btn) { btn.disabled = true; btn.textContent = "⏳ Guardando..."; }

  try {
    const res = await fetchSeguro("/cetil/negarcetil", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        idVerificacion,
        idSolicitud,
        observacion: motivo
      })
    });

    const msg = await res.text();

    if (res.ok) {
      // Oculta el formulario completo
      document.getElementById(`${itemId}_form`).classList.add("hidden");
      alert("✅ " + msg);

      // Refresca el historial/verificaciones si las funciones existen
      if (typeof cargarHistorial === "function") {
        const idSol = document.getElementById("modalUnico")?.dataset?.idSolicitud;
        if (idSol) cargarHistorial(idSol);
      }
    } else {
      alert("❌ Error: " + msg);
      if (btn) { btn.disabled = false; btn.textContent = "Registrar negación CETIL"; }
    }

  } catch (err) {
    console.error(err);
    alert("❌ Error de conexión.");
    if (btn) { btn.disabled = false; btn.textContent = "Registrar negación CETIL"; }
  }
}

// ── Carga quynes en un select por id ─────────────────────────────────────
async function cargarQuynesEnSelect(idSolicitud, selectId) {
  const select = document.getElementById(selectId);
  if (!select) return;

  try {
    const res  = await fetchSeguro(`/radicados/${idSolicitud}`);
    const data = await res.json();
    select.innerHTML = `<option value="">Seleccione...</option>`;
    data.forEach(item => {
      const opt = document.createElement("option");
      opt.value = item.idQuyne;
      opt.textContent = item.quyne;
      select.appendChild(opt);
    });
  } catch {
    select.innerHTML = `<option value="">Error al cargar</option>`;
  }
}
