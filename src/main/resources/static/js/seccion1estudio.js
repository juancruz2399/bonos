document.addEventListener("DOMContentLoaded", async () => {
    const API_SOLICITUDES = '/solicitudesasignadas';
    const API_VERIFICACIONES = '/verificaciones/';
    const API_GUARDAR= '/guardarverificaciones';

    const tabla = document.getElementById("tablaSolicitudes");
    const modal = document.getElementById("modalChecklist");
    const cerrarModal = document.getElementById("cerrarModal");
    const seccionCausal = document.getElementById("seccionCausal");
    const causalSelect = document.getElementById("causal");
    const contenedorChecklist = document.getElementById("contenedorChecklist");
    const observacionInput = document.getElementById("observacion");
    const concurrenciaSelect = document.getElementById("concurrencia");

    const modalSolicitar = document.getElementById("modalSolicitar");
    const cerrarModalSolicitar = document.getElementById("cerrarModalSolicitar");
    const contenedorSolicitarChecklist = document.getElementById("contenedorSolicitarChecklist");
    const observacionSolicitud = document.getElementById("observacionSolicitud");

    let solicitudSeleccionada = null;

    fetchSeguro('/csrf');

    // 🔹 Cargar solicitudes
    async function cargarSolicitudes() {
        const response = await fetchSeguro(API_SOLICITUDES);
        const solicitudes = await response.json();

        tabla.innerHTML = "";
        solicitudes.forEach(s => {
		  const fila = document.createElement("tr");
		
		  // Botón solo visible si AFP es SOLICITUD_DIRECTA
		  const esSolicitudDirecta =
		    s.nombreAfp?.toUpperCase() === "SOLICITUD DIRECTA" ||
		    s.tipoBono?.toUpperCase()  === "SOLICITUD DIRECTA";
		
		  const btnRespuestaDirecta = esSolicitudDirecta
		    ? `<button class="bg-blue-700 text-white px-3 py-1 rounded-lg
		                      hover:bg-blue-800 text-xs whitespace-nowrap"
		               data-action="respuesta-directa" data-id="${s.idSolicitud}">
		         📄 Respuesta directa
		       </button>`
		    : "";
		
		  fila.innerHTML = `
		    <td class="p-3 border">${s.idSolicitud}</td>
		    <td class="p-3 border">${s.nombrePersona}</td>
		    <td class="p-3 border">${s.tipoBono}</td>
		    <td class="p-3 border">${s.concurrencia || '-'}</td>
		    <td class="p-3 border">${s.causal || '-'}</td>
		    <td class="p-3 border">${s.estado || '-'}</td>
		    <td class="p-3 border text-center space-x-1">
		      <button class="bg-[var(--verde-militar)] text-white px-3 py-1 rounded-lg
		                     hover:bg-[#5c6240] text-xs"
		              data-action="verificar" data-id="${s.idSolicitud}">
		        Verificar
		      </button>
		      <button class="bg-[var(--verde-militar)] text-white px-3 py-1 rounded-lg
		                     hover:bg-[#5c6240] text-xs"
		              data-action="solicitar" data-id="${s.idSolicitud}">
		        Solicitar
		      </button>
		      <button class="bg-red-700 text-white px-3 py-1 rounded-lg
		                     hover:bg-red-800 text-xs"
		              data-action="devolver" data-id="${s.idSolicitud}">
		        Devolver a reparto
		      </button>
		      ${btnRespuestaDirecta}
		    </td>
		  `;
		  tabla.appendChild(fila);
		});
		
		// Delegación de eventos — agrega el caso nuevo
		document.querySelectorAll("button[data-id]").forEach(btn => {
		  btn.addEventListener("click", e => {
		    const id     = e.target.getAttribute("data-id");
		    const action = e.target.getAttribute("data-action");
		
		    solicitudSeleccionada = solicitudes.find(s => s.idSolicitud == id);
		
		    if (action === "verificar")          abrirModal(solicitudSeleccionada);
		    if (action === "solicitar")          abrirModalSolicitud();
		    if (action === "devolver")           abrirModalDevolver(id);
		    if (action === "respuesta-directa")  abrirModalRespuestaDirecta(solicitudSeleccionada);
		  });
		});
    }
function abrirModalDevolver(idSolicitud) {
    Swal.fire({
        title: "Devolver a reparto",
        html: `
            <p class="text-sm text-gray-600 mb-3">
                Indica el motivo por el cual devuelves esta solicitud a reparto.
            </p>
            <textarea id="motivoDevolucion"
                      class="w-full border rounded p-2 text-sm"
                      rows="3"
                      placeholder="Motivo de devolución (ej: prestación incorrecta)..."></textarea>`,
        icon: "warning",
        showCancelButton: true,
        confirmButtonText: "Confirmar devolución",
        cancelButtonText: "Cancelar",
        confirmButtonColor: "#b91c1c",
        preConfirm: () => {
            const motivo = document.getElementById("motivoDevolucion").value.trim();
            if (!motivo) {
                Swal.showValidationMessage("Debes ingresar un motivo");
                return false;
            }
            return motivo;
        }
    }).then(async result => {
        if (!result.isConfirmed) return;

        const resp = await fetchSeguro(`/solicitud/devolver-reparto/${idSolicitud}`, {
            method: "POST",
            body: JSON.stringify({ motivo: result.value })
        });

        const msg = await resp.text();

        if (resp.ok) {
            Swal.fire("Listo", msg, "success").then(() => cargarSolicitudes());
        } else {
            Swal.fire("Error", msg, "error");
        }
    });
}
    // 🔹 Ajustar opciones del select de causal según tipo
    function ajustarOpcionesCausal(tipoBono) {
        causalSelect.innerHTML = "<option value=''>Seleccione una opción</option>";

        if (tipoBono === "A") {
            ["Vejez", "Devolución de saldos", "Invalidez", "No redimido", "Muerte"]
                .forEach(op => causalSelect.innerHTML += `<option value="${op}">${op}</option>`);

        } else if (tipoBono === "B" || tipoBono === "C") {
            ["Vejez", "Invalidez", "Sobrevivencia"]
                .forEach(op => causalSelect.innerHTML += `<option value="${op}">${op}</option>`);
        }
    }

    // 🔹 Generar checklist dinámico
    function generarChecklist(tipo, causal, verificacionesExistentes = []) {
        console.log(">>> generarChecklist tipo:", tipo, "causal:", causal);
        let items = [];

        if (tipo === "A") {
            const mapa = {
                "Vejez": ["Liquidación", "Cédula"],
                "Devolución de saldos": ["Liquidación", "Cédula", "Extracto"],
                "Invalidez": ["Liquidación", "Cédula", "Invalidez"],
                "Muerte": ["Liquidación", "Cédula", "Defunción", "Cédula Beneficiario"],
                "No redimido": ["Liquidación", "Cédula"]
            };
            items = mapa[causal] || [];

        } else if (tipo === "B" || tipo === "C") {
            const mapaBC = {
                "Vejez":         ["Cuenta de cobro", "Resolución de pensión", "Copia de cédula de ciudadanía"],
                "Invalidez":     ["Cuenta de cobro", "Resolución de pensión", "Copia de cédula de ciudadanía"],
                "Sobrevivencia": ["Cuenta de cobro", "Resolución de pensión", "Copia de cédula de ciudadanía"]
            };
            items = mapaBC[causal] || [];
        }

        contenedorChecklist.innerHTML = items.map(item => {
            const encontrada = verificacionesExistentes.find(v => v.nombreVerificacion === item);
            const checked = encontrada && encontrada.cumple ? "checked" : "";
            return `
              <label class="flex items-center space-x-2 bg-[var(--gris-suave)] p-3 rounded-lg hover:bg-[#eaeaea] transition">
                <input type="checkbox" class="h-5 w-5 text-[var(--verde-militar)] rounded focus:ring-[var(--verde-militar)]"
                  value="${item}" ${checked}>
                <span>${item}</span>
              </label>
            `;
        }).join("");
    }

    // 🔹 Cargar verificaciones existentes
    async function cargarVerificaciones(idSolicitud) {
        const resp = await fetchSeguro(`${API_VERIFICACIONES}${idSolicitud}`);
        if (!resp.ok) return [];
        return await resp.json();
    }

    // 🔹 Abrir modal
    async function abrirModal(solicitud) {
        // 1. Limpiar todo
        observacionInput.value = "";
        concurrenciaSelect.value = "";
        contenedorChecklist.innerHTML = "";

        // 2. Cargar opciones correctas según tipo
        ajustarOpcionesCausal(solicitud.tipoBono);

        // 3. Setear valores guardados
        if (solicitud.concurrencia) concurrenciaSelect.value = solicitud.concurrencia;
        if (solicitud.causal)       causalSelect.value       = solicitud.causal;

        // 4. Cargar verificaciones existentes
        const verificacionesExistentes = await cargarVerificaciones(solicitud.idSolicitud);

        if (verificacionesExistentes.length > 0 && verificacionesExistentes[0].observacion) {
            observacionInput.value = verificacionesExistentes[0].observacion;
        }

        // 5. Mostrar causal y generar checklist si ya hay causal guardada
        seccionCausal.classList.remove("hidden");

        if (solicitud.causal) {
            generarChecklist(solicitud.tipoBono, solicitud.causal, verificacionesExistentes);
        }

        modal.classList.remove("hidden");
    }

    // 🔹 Cambio manual de causal — ✅ usa tipoBono de la solicitud seleccionada
    causalSelect.addEventListener("change", async e => {
        const verificacionesExistentes = await cargarVerificaciones(solicitudSeleccionada.idSolicitud);
        generarChecklist(solicitudSeleccionada.tipoBono, e.target.value, verificacionesExistentes); // ✅ corregido
    });

    // 🔹 Cerrar modal
    cerrarModal.addEventListener("click", () => modal.classList.add("hidden"));

    function abrirModalSolicitud() {
        observacionSolicitud.value = "";
        const items = ["Liquidacion", "Cetil", "Actualización y capitalizacion", "Registro de resolución", "Registro objeciones", "Anulación"];
        contenedorSolicitarChecklist.innerHTML = items.map(item => `
            <label class="flex items-center space-x-2 bg-[var(--gris-suave)] p-3 rounded-lg hover:bg-[#eaeaea] transition">
                <input type="checkbox" class="h-5 w-5" value="${item}">
                <span>${item}</span>
            </label>
        `).join("");
        modalSolicitar.classList.remove("hidden");
    }

    cerrarModalSolicitar.addEventListener("click", () => modalSolicitar.classList.add("hidden"));

    // 🔹 Guardar verificación
    document.getElementById("guardarChecklist").addEventListener("click", async () => {
        const verificaciones = [...contenedorChecklist.querySelectorAll("input[type=checkbox]")].map(chk => ({
            nombreVerificacion: chk.value,
            cumple: chk.checked,
            visto: false,
            idSolicitud: solicitudSeleccionada.idSolicitud
        }));

        const payload = {
            idSolicitud: solicitudSeleccionada.idSolicitud,
            tipoBono: solicitudSeleccionada.tipoBono,
            causal: causalSelect.value || "",
            concurrencia: concurrenciaSelect.value || "",
            observacion: observacionInput.value || "",
            verificaciones
        };

        const resp = await fetchSeguro(API_GUARDAR, {
		    method: 'POST',
		    body: JSON.stringify(payload)
		});
		
		if (resp.ok) {
		    alert('✅ Verificación guardada correctamente');
		    modal.classList.add("hidden");
		    await cargarSolicitudes();
		} else {
		    const errorText = await resp.text(); // ✅ ver el mensaje exacto del backend
		    console.error("Error backend:", errorText);
		    alert('❌ Error: ' + errorText);
		}
    });

    document.getElementById("guardarSolicitud").addEventListener("click", async () => {
        const documentosSeleccionados = [...contenedorSolicitarChecklist.querySelectorAll("input[type=checkbox]")]
            .filter(chk => chk.checked)
            .map(chk => chk.value);

        if (documentosSeleccionados.length === 0) {
            alert("Debe seleccionar al menos un documento.");
            return;
        }

        const payload = documentosSeleccionados.map(doc => ({
            nombre: doc,
            tipo_solicitud: "REQUERIMIENTO_DOCUMENTAL",
            entregado: false,
            fecha_requerimiento: new Date().toISOString(),
            idSolicitud: solicitudSeleccionada.idSolicitud,
            idPersona: solicitudSeleccionada.idPersona,
            observacion: observacionSolicitud.value
        }));

        const resp = await fetchSeguro("/requerimientos", {
            method: "POST",
            body: JSON.stringify(payload)
        });

        if (resp.ok) {
            alert("📁 Solicitud documental creada con éxito");
            modalSolicitar.classList.add("hidden");
            await cargarSolicitudes();
        } else {
            alert("❌ Error al guardar el requerimiento documental");
        }
    });

    await cargarSolicitudes();
});

/* ---------- CONTROL DE SECCIONES ---------- */
const seccion1 = document.getElementById("seccion1");
const seccion2 = document.getElementById("seccion2");
const btnIrASeccion2 = document.getElementById("btnIrASeccion2");
const btnseccion2superior = document.getElementById("nav-sec2-tab");
const btnVolver = document.getElementById("btnVolverSeccion1");

btnIrASeccion2.addEventListener("click", () => {
  seccion1.classList.add("hidden");
  seccion2.classList.remove("hidden");
  btnVolver.classList.remove("hidden");
  cargarTablaHistoriaLaboral();
});


btnVolver.addEventListener("click", () => {
  seccion2.classList.add("hidden");
  seccion1.classList.remove("hidden");
  btnVolver.classList.add("hidden");
});

/* ---------- TABS ---------- */
const tab1Btn = document.getElementById("nav-sec1-tab");
const tab2Btn = document.getElementById("nav-sec2-tab");

function activarTab(tab) {
  if (tab === "sec1") {
    seccion1.classList.remove("hidden");
    seccion2.classList.add("hidden");

    tab1Btn.classList.add("tab-active");
    tab2Btn.classList.remove("tab-active");
  } else {
    seccion1.classList.add("hidden");
    seccion2.classList.remove("hidden");
	cargarTablaHistoriaLaboral();
    tab2Btn.classList.add("tab-active");
    tab1Btn.classList.remove("tab-active");
  }
}

tab1Btn.addEventListener("click", () => activarTab("sec1"));
tab2Btn.addEventListener("click", () => activarTab("sec2"));

/* ---------- MODAL CHECKLIST ---------- */
const modalChecklist = document.getElementById("modalChecklist");
const cerrarModal = document.getElementById("cerrarModal");

window.abrirModalChecklist = () => {
  modalChecklist.classList.remove("hidden");
};

cerrarModal.addEventListener("click", () => {
  modalChecklist.classList.add("hidden");
});


// ── Abrir modal respuesta directa ─────────────────────────────────────────
async function abrirModalRespuestaDirecta(sol) {
  const modal = document.getElementById("modalRespuestaDirecta");

  // Guarda el id en el modal para usarlo al guardar
  modal.dataset.idSolicitud = sol.idSolicitud;

  // Subtítulo con datos de la solicitud
  document.getElementById("modalRespuestaSubtitulo").textContent =
    `Solicitud: ${sol.quyne ?? sol.idSolicitud} · ${sol.nombrePersona ?? ""}`;

  // Limpia campos
  limpiarModalRespuestaDirecta();

  // Carga quynes de la solicitud
  await cargarQuynesRespuestaDirecta(sol.idSolicitud);

  // Inicializa Select2 si está disponible
  if (window.jQuery && $.fn.select2) {
    $("#rd_quynes").select2({
      placeholder: "Seleccione los quynes...",
      allowClear: true,
      width: "100%"
    });
  }

  modal.classList.remove("hidden");
  modal.classList.add("flex");
}

// ── Cerrar modal ──────────────────────────────────────────────────────────
function cerrarModalRespuestaDirecta() {
  const modal = document.getElementById("modalRespuestaDirecta");
  modal.classList.add("hidden");
  modal.classList.remove("flex");
  limpiarModalRespuestaDirecta();
}

// ── Limpiar campos ────────────────────────────────────────────────────────
function limpiarModalRespuestaDirecta() {
  ["rd_nombreRespuesta", "rd_numeroRadicado",
   "rd_fechaRadicado",   "rd_destinatario"].forEach(id => {
    const el = document.getElementById(id);
    if (el) el.value = "";
  });

  const sel = document.getElementById("rd_quynes");
  if (sel) {
    if (window.jQuery && $(sel).data("select2")) {
      $(sel).val(null).trigger("change");
    } else {
      Array.from(sel.options).forEach(o => o.selected = false);
    }
  }
}

// ── Cargar quynes ─────────────────────────────────────────────────────────
async function cargarQuynesRespuestaDirecta(idSolicitud) {
  const select = document.getElementById("rd_quynes");
  select.innerHTML = `<option value="">Cargando...</option>`;

  try {
    const res  = await fetchSeguro(`/radicados/${idSolicitud}`);
    const data = await res.json();

    select.innerHTML = "";
    data.forEach(item => {
      const opt   = document.createElement("option");
      opt.value   = item.idQuyne;
      opt.textContent = item.quyne;
      select.appendChild(opt);
    });
  } catch (err) {
    console.error("Error cargando quynes:", err);
    select.innerHTML = `<option value="">Error al cargar</option>`;
  }
}

// ── Guardar respuesta directa ─────────────────────────────────────────────
async function guardarRespuestaDirecta() {
  const modal       = document.getElementById("modalRespuestaDirecta");
  const idSolicitud = modal.dataset.idSolicitud;
  const btn         = document.getElementById("btnGuardarRespuestaDirecta");

  const nombre      = document.getElementById("rd_nombreRespuesta").value.trim();
  const destinatario= document.getElementById("rd_destinatario").value.trim();
  const numeroRad   = document.getElementById("rd_numeroRadicado").value.trim();
  const fechaRad    = document.getElementById("rd_fechaRadicado").value;

  // Validación frontend
  if (!nombre) {
    alert("El nombre de la respuesta es obligatorio."); return;
  }
  if (!destinatario) {
    alert("El destinatario es obligatorio."); return;
  }

  const quynesSelect      = document.getElementById("rd_quynes");
  const quynesSeleccionados = Array.from(quynesSelect.selectedOptions)
                                   .map(o => Number(o.value))
                                   .filter(v => !isNaN(v) && v > 0);

  const dto = {
    idSolicitud:    idSolicitud,
    nombre:         nombre,
    numeroRadicado: numeroRad,
    fechaRadicado:  fechaRad || null,
    destinatario:   destinatario,
    quynes:         quynesSeleccionados
  };

  btn.disabled    = true;
  btn.textContent = "⏳ Guardando...";

  try {
    const res = await fetchSeguro("/nuevarespuestadirecta", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(dto)
    });

    const msg = await res.text();

    if (res.ok) {
      cerrarModalRespuestaDirecta();
      alert("✅ " + msg);

      // Refresca la tabla de solicitudes
      await cargarSolicitudes();

   
    } else {
      alert("❌ Error: " + msg);
    }

  } catch (err) {
    console.error(err);
    alert("❌ Error de conexión al guardar la respuesta.");
  } finally {
    btn.disabled    = false;
    btn.textContent = "Guardar y finalizar";
  }
}

// ── Cierra modal con Escape ───────────────────────────────────────────────
document.addEventListener("keydown", e => {
  if (e.key === "Escape") cerrarModalRespuestaDirecta();
});