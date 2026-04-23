
// ============================================================
//  TABS
// ============================================================
function mostrarTab(tab) {
    const proy     = document.getElementById('contenedorProyecciones');
    const pagos    = document.getElementById('contenedorPagos');
    const tabProy  = document.getElementById('tabProyecciones');
    const tabPagos = document.getElementById('tabPagos');

    if (tab === 'proyecciones') {
        proy.classList.remove('hidden');
        pagos.classList.add('hidden');
        tabProy.classList.add('bg-[var(--verde-militar)]', 'text-white');
        tabProy.classList.remove('bg-gray-300', 'text-black');
        tabPagos.classList.remove('bg-[var(--verde-militar)]', 'text-white');
        tabPagos.classList.add('bg-gray-300', 'text-black');
        cargarProyecciones();
    } else {
        proy.classList.add('hidden');
        pagos.classList.remove('hidden');
        tabPagos.classList.add('bg-[var(--verde-militar)]', 'text-white');
        tabPagos.classList.remove('bg-gray-300', 'text-black');
        tabProy.classList.remove('bg-[var(--verde-militar)]', 'text-white');
        tabProy.classList.add('bg-gray-300', 'text-black');
        cargarPagosEjecutados();
    }
}


// ============================================================
//  CARGAR PROYECCIONES
// ============================================================
function cargarProyecciones() {
    fetchSeguro('/api/proyecciones/aprobados')
        .then(res => res.json())
        .then(data => {
            const tabla = document.getElementById('tablaProyecciones');
            tabla.innerHTML = '';

            data.forEach(p => {
                const fila = document.createElement('tr');
				console.log(p)
                const estadoActual = p.estadoSolicitud ?? "";
                const opSel = val =>
                    estadoActual.toUpperCase() === val ? "selected" : "";

                fila.dataset.idSolicitud = p.solicitudId;

                fila.innerHTML = `
                    <td class="px-4 py-2">${p.numeroDocumento || ''}</td>
                    <td class="px-4 py-2">${p.nombrePersona   || ''}</td>
                    <td class="px-4 py-2">${p.numero_resolucion || ''}</td>
                    <td class="px-4 py-2">
                        ${p.fecha_resolucion
                            ? new Date(p.fecha_resolucion).toLocaleDateString()
                            : ''}
                    </td>
                    <td class="px-4 py-2">
                        ${p.valor_resolucion?.toLocaleString() || 0}
                    </td>

                    <!-- Estado proyección -->
                    <td class="px-4 py-2">
                        ${p.estado}
                    </td>

                    <!-- Estado final solicitud (badge) -->
                    <td class="px-4 py-2 badge-estado-final">
                        ${badgeEstadoFinal(estadoActual)}
                    </td>

                    <!-- Select estado final -->
                    <td class="px-4 py-2">
                        <select
                            class="selectEstadoFinal border border-gray-300 rounded-lg
                                   px-2 py-1 text-sm focus:outline-none
                                   focus:ring-2 focus:ring-[var(--verde-militar)]"
                            data-id="${p.solicitudId}"
                            data-original="${estadoActual}">
                            <option value="">-- Sin cambio --</option>
                            <option value="REDIMIDO"     ${opSel("REDIMIDO")}>
                                ✅ Redimido
                            </option>
                            <option value="EN REDENCION" ${opSel("EN REDENCION")}>
                                🔄 En redención
                            </option>
                            <option value="ANULADO"      ${opSel("ANULADO")}>
                                ❌ Anulado
                            </option>
                        </select>
                    </td>

                    <!-- Registrar pago -->
                    <td class="px-4 py-2 text-center">
                        <button onclick="abrirModal(${p.id})"
                                class="bg-[var(--verde-militar)] text-white
                                       px-3 py-1 rounded text-sm
                                       hover:bg-[#3b4219] transition">
                            Registrar Pago
                        </button>
                    </td>
                `;

                tabla.appendChild(fila);
            });

            activarSelectsEstadoFinal();
        })
        .catch(err => console.error('Error cargando proyecciones:', err));
}


// ============================================================
//  SELECTS ESTADO FINAL
// ============================================================
function activarSelectsEstadoFinal() {
    document.querySelectorAll(".selectEstadoFinal").forEach(select => {
        select.addEventListener("change", async function () {
            const idSolicitud = this.dataset.id;
            const estadoFinal = this.value;
            const original    = this.dataset.original;

            if (!estadoFinal) return;

            const confirmar = confirm(
                `¿Marcar esta solicitud como "${estadoFinal}"?\n` +
                `Esta acción actualizará el estado y los campos correspondientes.`
            );

            if (!confirmar) {
                this.value = original;
                return;
            }

            this.disabled = true;

            try {
                const res = await fetchSeguro(
                    `/solicitudes/${idSolicitud}/estado-final` +
                    `?estadoFinal=${encodeURIComponent(estadoFinal)}`,
                    { method: "PUT" }
                );

                if (res.ok) {
                    // Actualiza dataset para futuras reversiones
                    this.dataset.original = estadoFinal;

                    // Actualiza el badge en la misma fila sin recargar
                    const fila = this.closest("tr");
                    const tdBadge = fila.querySelector(".badge-estado-final");
                    if (tdBadge) tdBadge.innerHTML = badgeEstadoFinal(estadoFinal);

                    mostrarToastProyeccion(
                        `✅ Estado actualizado a "${estadoFinal}".`, "ok"
                    );
                } else {
                    const msg = await res.text().catch(() => "");
                    mostrarToastProyeccion(
                        "❌ Error: " + (msg || res.status), "error"
                    );
                    this.value = original;
                }

            } catch (err) {
                console.error(err);
                mostrarToastProyeccion("❌ Error de conexión.", "error");
                this.value = original;
            } finally {
                this.disabled = false;
            }
        });
    });
}


// ============================================================
//  BADGE ESTADO FINAL
// ============================================================
function badgeEstadoFinal(estado) {
    if (!estado)
        return `<span class="text-gray-400 text-xs italic">Sin estado</span>`;

    const cfg = {
        "REDIMIDO":     { clase: "bg-green-100 text-green-800 border-green-300", icono: "✅" },
        "EN REDENCION": { clase: "bg-blue-100  text-blue-800  border-blue-300",  icono: "🔄" },
        "ANULADO":      { clase: "bg-red-100   text-red-800   border-red-300",   icono: "❌" },
    }[estado.toUpperCase()];

    if (!cfg)
        return `<span class="text-gray-400 text-xs italic">${estado}</span>`;

    return `
        <span class="inline-flex items-center gap-1 px-2 py-0.5 rounded-full
                     text-xs font-semibold border ${cfg.clase}">
            ${cfg.icono} ${estado}
        </span>`;
}


// ============================================================
//  MODAL PAGO
// ============================================================
let proyeccionSeleccionada = null;

function abrirModal(idProyeccion) {
    proyeccionSeleccionada = idProyeccion;
    document.getElementById('modalPago').classList.remove('hidden');
}

function cerrarModal() {
    document.getElementById('modalPago').classList.add('hidden');
}

function guardarPagoModal() {
    const fechaPago   = document.getElementById('modalFechaPago').value;
    const medioPago   = document.getElementById('modalMedioPago').value;
    const vigencia    = document.getElementById('modalVigencia').value;
    const valorPagado = document.getElementById('modalValorPagado').value;

    if (!fechaPago || !medioPago || !vigencia || !valorPagado) {
        alert('Todos los campos son obligatorios');
        return;
    }

    fetchSeguro('/api/pagos/crear', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
            idProyeccion: proyeccionSeleccionada,
            fechaPago,
            medioPago,
            vigencia:    parseInt(vigencia),
            valorPagado: parseFloat(valorPagado)
        })
    })
    .then(res => res.json())
    .then(pago => {
        alert(`Pago guardado con éxito. Intereses: ${pago.intereses}`);
        cargarProyecciones();
        cerrarModal();
    })
    .catch(err => console.error('Error guardando pago:', err));
}


// ============================================================
//  TOAST
// ============================================================
function mostrarToastProyeccion(mensaje, tipo = "ok") {
    const colores = {
        ok:    "border-green-600",
        error: "border-red-500",
        warn:  "border-yellow-500"
    };

    // Remueve toast anterior si existe
    document.getElementById("_toastProy")?.remove();

    const toast = document.createElement("div");
    toast.id = "_toastProy";
    toast.className = `fixed bottom-6 right-6 z-50 flex items-center gap-3
                       bg-white border-l-4 ${colores[tipo] ?? "border-gray-400"}
                       shadow-lg rounded-lg px-5 py-3 text-sm transition-all`;
    toast.innerHTML = `<span>${mensaje}</span>`;
    document.body.appendChild(toast);

    setTimeout(() => toast.remove(), 3500);
}


// ============================================================
//  INIT
// ============================================================
document.addEventListener('DOMContentLoaded', () => {
    cargarProyecciones();
});