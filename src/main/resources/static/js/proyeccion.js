// ============================================================
//  SISTEMA DE ROLES — cargado desde backend
// ============================================================

/**
 * Tabla de permisos por rol:
 *
 * RESPONSABLES          → editar tabla + editar aprobados + firmar Hacienda
 * ADMINISTRADORJURIDICO → aprobar tabla + firmar timeline + editar aprobados
 * ADMINISTRADORTECNICO  → firmar timeline + editar aprobados
 * NOTIFICADOR           → firmar timeline
 * COORDINADOR           → firmar timeline + editar aprobados
 * ADMINISTRADORSUPER    → todos los permisos
 * SUPERADMIN            → todos los permisos
 */
const PERMISOS = {
  RESPONSABLES:          { editarTabla: true,  aprobarTabla: false, editarAprobados: true,  firmarTimeline: false, firmarHacienda: true  },
  ADMINISTRADORJURIDICO: { editarTabla: false, aprobarTabla: true,  editarAprobados: true,  firmarTimeline: true,  firmarHacienda: false },
  ADMINISTRADORTECNICO:  { editarTabla: false, aprobarTabla: false, editarAprobados: true,  firmarTimeline: true,  firmarHacienda: false },
  NOTIFICADOR:           { editarTabla: false, aprobarTabla: false, editarAprobados: false, firmarTimeline: true,  firmarHacienda: false },
  COORDINADOR:           { editarTabla: false, aprobarTabla: false, editarAprobados: true,  firmarTimeline: true,  firmarHacienda: false },
  ADMINISTRADORSUPER:    { editarTabla: true,  aprobarTabla: true,  editarAprobados: true,  firmarTimeline: true,  firmarHacienda: true  },
  SUPERADMIN:            { editarTabla: true,  aprobarTabla: true,  editarAprobados: true,  firmarTimeline: true,  firmarHacienda: true  },
};

// Rol del usuario autenticado — se resuelve al iniciar
let rolesUsuario = [];

/**
 * Llama al endpoint de sesión para obtener el rol.
 * Ajusta la URL y el campo según tu backend (JWT claim, session, etc.)
 *
 * Respuesta esperada: { "rol": "JURIDICA", "nombre": "...", ... }
 */
async function cargarRolDesdeBackend() {
  try {
    const resp = await fetchSeguro("/api/sesion");
    if (!resp.ok) throw new Error("No autorizado");

    const sesion = await resp.json();

    rolesUsuario = (sesion.roles || []).map(r =>
      r.toUpperCase().replace("ROLE_", "").replaceAll("_", "")
    );

    console.log("ROLES USUARIO:", rolesUsuario);

  } catch (e) {
    console.error("No se pudo obtener el rol:", e);
    rolesUsuario = [];
  }
}

/** Devuelve true si el usuario activo tiene el permiso indicado **/
function puede(permiso) {
  return rolesUsuario.some(r => PERMISOS[r]?.[permiso] === true);
}

// ============================================================
//  OPCIONES DE ESTADO
//  value → Integer que guarda el backend (campo estado en BD)
//  label → texto visible en la UI
// ============================================================
const ESTADO_OPCIONES = [
  { value: "RECONOCIDO", label: "Reconocido" },
  { value: "CNF", label: "CNF" },
  { value: "LIQUIDACION", label: "Liquidación" },
  { value: "RENDENCION", label: "Rendención" },
  { value: "EMITIDO", label: "Emitido" },
];
const TIPO_RESOLUCION_OPCIONES = [
  { value: "REDIMIDO", label: "Redimido" },
  { value: "NO REDIMIDO", label: "No Redimido" },
  { value: "ANULADO - REDIMIDO", label: "Anulado - Redimido" },
  { value: "AUTORIZACION DE PAGO FONPET", label: "Autorización de pago FONPET" },
  { value: "BONO COMPLEMENTARIO", label: "Bono Complementario" },
];
const ROLES_POR_PASO = {
  d: ["NOTIFICADOR", "SUPERADMIN"],
  j: ["ADMINISTRADORJURIDICO", "SUPERADMIN"],
  t: ["ADMINISTRADORTECNICO", "SUPERADMIN"],
  c: ["COORDINADOR", "SUPERADMIN"]
};
const ESTADO_COLORES = {
  RECONOCIDO: "bg-blue-100 text-blue-700",
  CNF: "bg-purple-100 text-purple-700",
  LIQUIDACION: "bg-yellow-100 text-yellow-700",
  RENDENCION: "bg-orange-100 text-orange-700",
  EMITIDO: "bg-green-100 text-green-700",
};
function obtenerLabelTipoResolucion(valor) {
  const op = TIPO_RESOLUCION_OPCIONES.find(o => o.value === valor);
  return op ? op.label : (valor || "-");
}
function selectEstado(idItem, valorActual) {
  const opts = ESTADO_OPCIONES.map(o =>
    `<option value="${o.value}" ${Number(valorActual) === o.value ? "selected" : ""}>${o.label}</option>`
  ).join("");
  return `<select id="estado-${idItem}" class="input w-full">
    <option value="">-- Sin estado --</option>
    ${opts}
  </select>`;
}

function badgeEstado(valor) {
  if (!valor) return `<span class="text-gray-400 text-xs italic">Sin estado</span>`;

  const op = ESTADO_OPCIONES.find(o => o.value === valor);
  if (!op) return `<span class="text-gray-400 text-xs italic">Sin estado</span>`;

  const color = ESTADO_COLORES[valor] || "bg-gray-100 text-gray-600";

  return `<span class="px-2 py-0.5 rounded-full text-xs font-semibold ${color}">${op.label}</span>`;
}


// ============================================================
//  1. CARGAR DATOS TABLA PRINCIPAL
// ============================================================
async function cargarProyecciones() {
  try {
    const resp = await fetchSeguro("api/proyecciones");
    const data = await resp.json();

    const tabla = document.getElementById("tablaProyecciones");
    tabla.innerHTML = "";
    data.forEach(item => tabla.appendChild(crearFila(item)));

    aplicarPermisoTabla();
    cargarPendientes();
    cargarAprobados();

  } catch (e) {
    console.error("Error cargando proyecciones:", e);
  }
}

/** Muestra u oculta columnas según el rol activo **/
function aplicarPermisoTabla() {
  document.querySelectorAll(".col-aprobar").forEach(el => {
    el.style.display = puede("aprobarTabla") ? "" : "none";
  });
  document.querySelectorAll(".col-acciones").forEach(el => {
    el.style.display = puede("editarTabla") ? "" : "none";
  });
}


// ============================================================
//  2. CREAR FILA (sin columna Estado)
// ============================================================
function crearFila(item) {
  const tr = document.createElement("tr");
  tr.dataset.id = item.id;

  tr.innerHTML = `
    <td>${item.numeroDocumento || "-"}</td>
    <td>${item.nombrePersona || "-"}</td>
    <td>${item.afp || "-"}</td>

    <td class="editable" data-field="numero_resolucion">${item.numero_resolucion || "-"}</td>
    <td class="editable" data-field="fecha_resolucion">${item.fecha_resolucion || "-"}</td>
    <td class="editable" data-field="valor_resolucion">${item.valor_resolucion ?? "-"}</td>
    <td class="editable" data-field="fecha_capitalizacion">${item.fecha_capitalizacion || "-"}</td>
    <td class="editable" data-field="fecha_drive">${item.fecha_drive || "-"}</td>

    <!-- 🔥 AQUI EL CAMBIO -->
    <td class="editable" data-field="tipo_resolucion" data-value="${item.tipo_resolucion || ""}">
      ${obtenerLabelTipoResolucion(item.tipo_resolucion)}
    </td>

    <td class="editable" data-field="expediente">${item.expediente ? "Sí" : "No"}</td>

    <td class="col-aprobar text-center">
      <button class="aprobar-btn bg-green-600 text-white px-2 py-1 rounded">Aprobar</button>
    </td>

    <td class="col-acciones text-center space-x-2">
      <button class="editar-btn bg-blue-600 text-white px-2 py-1 rounded">Editar</button>
      <button class="guardar-btn bg-emerald-600 text-white px-2 py-1 rounded hidden">Guardar</button>
    </td>
  `;

  agregarEventosFila(tr);
  return tr;
}
function selectTipoResolucion(idItem, valorActual) {
  const opts = TIPO_RESOLUCION_OPCIONES.map(o =>
    `<option value="${o.value}" ${Number(valorActual) === o.value ? "selected" : ""}>${o.label}</option>`
  ).join("");

  return `<select id="tipo-${idItem}" class="input w-full">
    <option value="">-- Sin tipo --</option>
    ${opts}
  </select>`;
}

// ============================================================
//  3. EVENTOS TABLA
// ============================================================
function agregarEventosFila(tr) {
  tr.querySelector(".editar-btn")?.addEventListener("click", () => activarEdicion(tr));
  tr.querySelector(".guardar-btn")?.addEventListener("click", () => guardarEdicion(tr));
  tr.querySelector(".aprobar-btn")?.addEventListener("click", () => aprobarFila(tr));
}


// ============================================================
//  4. ACTIVAR EDICIÓN (solo PROFESIONAL)
// ============================================================
function activarEdicion(tr) {
  if (!puede("editarTabla")) return;

  tr.querySelectorAll(".editable").forEach(td => {
    const field = td.dataset.field;
    const valor = td.innerText.trim();

    if (["fecha_resolucion", "fecha_drive", "fecha_capitalizacion"].includes(field)) {

      td.innerHTML = `<input type="date" class="border p-1 w-full" value="${valor === "-" ? "" : valor}">`;

    } else if (field === "expediente") {

      td.innerHTML = `
        <select class="border p-1 w-full">
          <option value="true"  ${valor === "Sí" ? "selected" : ""}>Sí</option>
          <option value="false" ${valor === "No" ? "selected" : ""}>No</option>
        </select>`;

    } else if (field === "tipo_resolucion") {

      const currentValue = td.dataset.value;

      td.innerHTML = `
        <select class="border p-1 w-full">
          <option value="">-- Seleccionar --</option>
          ${TIPO_RESOLUCION_OPCIONES.map(o => `
            <option value="${o.value}" ${currentValue === o.value ? "selected" : ""}>
              ${o.label}
            </option>
          `).join("")}
        </select>
      `;

    } else {

      td.innerHTML = `<input class="border p-1 w-full" value="${valor === "-" ? "" : valor}">`;
    }
  });

  tr.querySelector(".editar-btn").classList.add("hidden");
  tr.querySelector(".guardar-btn").classList.remove("hidden");
}


// ============================================================
//  5. GUARDAR EDICIÓN
// ============================================================
async function guardarEdicion(tr) {
  if (!puede("editarTabla")) return;

  const id = tr.dataset.id;
  const data = {};

  tr.querySelectorAll(".editable").forEach(td => {
    const field = td.dataset.field;
    const input = td.querySelector("input, select");
    if (!input) return;

    const value = input.value;

    if (field === "valor_resolucion") {
      data[field] = parseFloat(value);

    } else if (field === "expediente") {
      data[field] = value === "true";

    } else if (field === "tipo_resolucion") {
      data[field] = value || null; // 🔥 STRING

    } else {
      data[field] = value;
    }
  });

  try {
    await fetchSeguro(`api/proyecciones/${id}`, {
      method: "PUT",
      body: JSON.stringify(data)
    });

    // 🔄 volver a pintar fila
    tr.querySelectorAll(".editable").forEach(td => {
      const field = td.dataset.field;

      if (field === "expediente") {

        td.textContent = data[field] ? "Sí" : "No";

      } else if (field === "tipo_resolucion") {

        td.dataset.value = data[field];
        td.textContent = obtenerLabelTipoResolucion(data[field]);

      } else {

        td.textContent = data[field] || "-";
      }
    });

    tr.querySelector(".guardar-btn").classList.add("hidden");
    tr.querySelector(".editar-btn").classList.remove("hidden");

  } catch (err) {
    console.error("Error al guardar:", err);
  }
}


// ============================================================
//  6. APROBAR FILA
// ============================================================
async function aprobarFila(tr) {
  if (!puede("aprobarTabla")) return;

  const id = tr.dataset.id;
  try {
    await fetchSeguro(`api/proyecciones/${id}/enviar`, { method: "PUT" });

    tr.style.transition = "0.4s";
    tr.style.backgroundColor = "rgba(0,180,0,0.2)";
    setTimeout(() => tr.style.opacity = "0", 400);
    setTimeout(() => { tr.remove(); cargarPendientes(); }, 900);

  } catch (e) {
    console.error("Error al aprobar:", e);
  }
}


// ============================================================
//  PENDIENTES — timeline con permisos por rol
// ============================================================

/**
 * Pasos del timeline en orden estricto.
 * endpoint → URL del PUT que firma ese paso.
 * campoAnterior → campo que debe estar firmado para poder firmar este paso (null = primero).
 */
const TIMELINE_PASOS = [
  { key: "d", campo: "fechafirmasdireccion",  nombre: "Dirección",    rol: "NOTIFICADOR",           endpoint: "/proyeccion/firmar/direccion",   campoAnterior: null },
  { key: "j", campo: "fechafirmajuridica",     nombre: "Jurídica",     rol: "ADMINISTRADORJURIDICO", endpoint: "/proyeccion/firmar/juridica",    campoAnterior: "fechafirmasdireccion" },
  { key: "t", campo: "fechafirmatecnica",      nombre: "Técnica",      rol: "ADMINISTRADORTECNICO",  endpoint: "/proyeccion/firmar/tecnica",     campoAnterior: "fechafirmajuridica" },
  { key: "c", campo: "fechafirmacoordinacion", nombre: "Coordinación", rol: "COORDINADOR",           endpoint: "/proyeccion/firmar/coordinacion", campoAnterior: "fechafirmatecnica" },
];

async function cargarPendientes() {
  try {
    const response = await fetchSeguro("/proyecciones/pendientes");
    const data = await response.json();
    renderizarPorAprobar(data);
  } catch (e) {
    console.error("Error cargando pendientes:", e);
  }
}

function renderizarPorAprobar(lista) {
  const contenedor = document.getElementById("listaEnviados");
  contenedor.innerHTML = "";

  lista.forEach(item => {
    const fila = document.createElement("div");
    fila.className = "p-4 bg-gray-50 rounded-lg border shadow transition-all duration-300 hover:bg-gray-100";

    // Sección Hacienda (solo visible si ya hay fechaAprobacion)
    let seccionHacienda = "";
    if (item.fechaAprobacion) {
      if (item.fechafirmashacienda) {
        seccionHacienda = `
          <div class="mt-2 p-2 bg-yellow-50 border-l-4 border-yellow-500 rounded flex items-center gap-2">
            <label class="text-xs font-semibold text-yellow-700">Hacienda:</label>
            <span class="text-xs text-green-700 font-semibold">${item.fechafirmashacienda}</span>
          </div>`;
      } else if (puede("firmarHacienda")) {
        seccionHacienda = `
          <div class="mt-2 p-2 bg-yellow-50 border-l-4 border-yellow-500 rounded flex items-center gap-2">
            <label class="text-xs font-semibold text-yellow-700">Hacienda:</label>
            <input type="date" id="hacienda-${item.id}" class="border px-2 py-1 rounded text-xs">
            <button onclick="guardarFirmaHacienda(${item.id})"
                    class="px-2 py-1 bg-green-600 text-white text-xs rounded hover:bg-green-700">
              Guardar
            </button>
          </div>`;
      } else {
        seccionHacienda = `
          <div class="mt-2 p-2 bg-yellow-50 border-l-4 border-yellow-500 rounded">
            <span class="text-xs text-gray-400 italic">Pendiente firma Hacienda</span>
          </div>`;
      }
    }

    fila.innerHTML = `
      <div>
        <p class="font-semibold text-[var(--verde-militar)] text-lg">
          ${item.numero_resolucion ?? "SIN RESOLUCIÓN"}
        </p>
        <p class="text-sm text-gray-700">Valor: ${item.valor_resolucion?.toLocaleString() ?? 0}</p>
        <p class="text-xs text-gray-500">
          Resolución: ${item.fecha_resolucion || "-"} — Capitalización: ${item.fecha_capitalizacion || "-"}
        </p>
        <p class="text-xs text-gray-500 mb-3">${item.nombrePersona} • ${item.numeroDocumento}</p>
        ${seccionHacienda}
      </div>

      <!-- TIMELINE HORIZONTAL -->
      <div class="timeline flex items-center justify-between mt-4">
        ${TIMELINE_PASOS.map((paso, i) => `
          <div class="step flex-1 text-center">
            <div id="punto-${paso.key}-${item.id}" class="w-4 h-4 mx-auto rounded-full mb-1"></div>
            <p id="texto-${paso.key}-${item.id}" class="text-xs"></p>
          </div>
          ${i < TIMELINE_PASOS.length - 1
            ? `<div class="flex-1 h-1 bg-gray-300 mx-1" id="linea-${paso.key}-${item.id}"></div>`
            : ""}
        `).join("")}
      </div>
    `;

    contenedor.appendChild(fila);
    pintarTimelineItem(item);
  });
}

function pintarTimelineItem(item) {
  TIMELINE_PASOS.forEach(({ key, campo, nombre, endpoint, campoAnterior }) => {

    const fecha          = item[campo];
    const pasoAnteriorOk = campoAnterior === null || !!item[campoAnterior];
    const punto          = document.getElementById(`punto-${key}-${item.id}`);
    const texto          = document.getElementById(`texto-${key}-${item.id}`);
    if (!punto || !texto) return;

    // 🔑 roles permitidos para este paso
    const rolesPermitidos = ROLES_POR_PASO[key] || [];

    if (fecha) {
      // ✅ Paso ya firmado
      punto.classList.add("bg-green-600");
      texto.textContent = `${nombre}: ${fecha}`;

    } else if (!pasoAnteriorOk) {
      // 🔒 Paso bloqueado (orden no cumplido)
      punto.classList.add("bg-gray-200");
      texto.textContent = `${nombre}: Bloqueado`;

    } else {
      // 🟡 Paso disponible
      punto.classList.add("bg-gray-400");

      const puedeFirmar =
        puede("firmarTimeline") &&
        rolesUsuario.some(r => rolesPermitidos.includes(r));

      if (puedeFirmar) {
        texto.innerHTML = `
          ${nombre}:
          <button onclick="firmarPaso('${endpoint}', ${item.id})"
                  class="ml-1 px-2 py-1 text-xs bg-blue-600 text-white rounded hover:bg-blue-700">
            ✅ Aprobar
          </button>`;
      } else {
        texto.textContent = `${nombre}: Pendiente`;
      }
    }
  });
	console.log("ITEM:", item);
  colorearLineas(item);
}

function colorearLineas(item) {
  TIMELINE_PASOS.slice(0, -1).forEach(({ key, campo }) => {
    if (item[campo]) {
      const linea = document.getElementById(`linea-${key}-${item.id}`);
      if (linea) linea.classList.replace("bg-gray-300", "bg-green-600");
    }
  });
}

/**
 * Firma un paso del timeline.
 * endpoint: "/proyeccion/firmar/direccion" | "/proyeccion/firmar/juridica" | etc.
 */
async function firmarPaso(endpoint, id) {
  if (!puede("firmarTimeline")) return;
  try {
    const resp = await fetchSeguro(`${endpoint}/${id}`, { method: "PUT" });
    if (resp.ok) {
      cargarPendientes();
      cargarAprobados(); // por si el último paso mueve el ítem a Aprobados
    } else {
      const msg = await resp.text();
      alert("No se pudo firmar: " + msg);
    }
  } catch (e) {
    alert("Error al firmar: " + e.message);
  }
}

async function guardarFirmaHacienda(id) {
  if (!puede("firmarHacienda")) return;
  const inputFecha = document.getElementById(`hacienda-${id}`);
  const fecha = inputFecha?.value;
  if (!fecha) { alert("Seleccione una fecha para Hacienda."); return; }

  try {
    const resp = await fetchSeguro(`/proyeccion/hacienda/${id}`, {
      method: "PUT",
      body: JSON.stringify({ fecha })
    });
    if (!resp.ok) throw new Error("Error guardando fecha");
    alert("Firma de Hacienda guardada correctamente");
    cargarPendientes();
  } catch (err) {
    alert("Error: " + err.message);
  }
}


// ============================================================
//  APROBADOS — card con estado y permisos
// ============================================================
function generarCardAprobado(item) {
  const editable = puede("editarAprobados");

  return `
  <div class="bg-[#e8f3ee] p-4 rounded-xl shadow-sm hover:shadow-md transition-all border border-[#cfe4da]">

    <!-- HEADER -->
    <div class="flex justify-between items-start mb-3">
      <div>
        <p class="font-bold text-lg text-[var(--verde-militar)]">
          ${item.numero_resolucion || "SIN RESOLUCIÓN"} — ${item.nombrePersona} — ${item.numeroDocumento}
        </p>
        <div class="flex items-center gap-2 mt-1 flex-wrap">
          <span class="inline-block px-2 py-0.5 text-xs rounded-full bg-green-100 text-green-700">
            ✅ Aprobado
          </span>
          ${badgeEstado(item.estado)}
        </div>
      </div>

      ${editable ? `
        <button class="editAprobado flex items-center gap-1 text-sm px-3 py-1 rounded-lg
                       bg-[var(--verde-militar)] text-white hover:bg-opacity-90 transition"
                data-id="${item.id}">
          ✏️ Editar
        </button>
      ` : ""}
    </div>

    <!-- INFO -->
    <div class="grid grid-cols-2 gap-3 text-sm mb-3">
      <div>
        <p class="text-gray-500 text-xs">Valor resolución</p>
        <p class="font-semibold text-gray-800">${item.valor_resolucion?.toLocaleString() || "0"}</p>
      </div>
      <div>
        <p class="text-gray-500 text-xs">Fecha resolución</p>
        <p class="text-gray-700">${item.fecha_resolucion || "—"}</p>
      </div>
      <div>
        <p class="text-gray-500 text-xs">Reporte plataforma</p>
        <p class="text-gray-700">${item.fecha_reporte_plataforma || "—"}</p>
      </div>
      <div>
        <p class="text-gray-500 text-xs">N° Radicado</p>
        <p class="text-gray-700 font-medium">${item.numeroRadicadoComunicacion || "—"}</p>
      </div>
    </div>

    <div class="text-xs text-gray-600 mb-3">
      <span class="font-semibold">Comunicación:</span>
      ${item.comunicacion?.fechaComunicacion || "—"}
    </div>

    <!-- FORMULARIO (solo si tiene permiso editarAprobados) -->
    ${editable ? `
    <div id="form-${item.id}" class="hidden mt-4 pt-4 border-t border-dashed space-y-3">
      <p class="text-sm font-semibold text-gray-700 mb-1">✍️ Editar información</p>

      <!-- ESTADO -->
      <div>
        <p class="text-xs font-semibold text-[var(--verde-militar)] mb-1 uppercase tracking-wide">Estado</p>
        ${selectEstado(item.id, item.estado)}
      </div>

      <!-- RESOLUCIÓN -->
      <div>
        <p class="text-xs font-semibold text-[var(--verde-militar)] mb-1 uppercase tracking-wide">Resolución</p>
        <div class="grid grid-cols-2 gap-2">
          <input type="text"   class="input" id="resol-${item.id}"   placeholder="Número de resolución"   value="${item.numero_resolucion || ""}">
          <input type="number" class="input" id="valor-${item.id}"   placeholder="Valor de la resolución" value="${item.valor_resolucion || ""}">
          <input type="date"   class="input col-span-2" id="fechaRes-${item.id}" value="${item.fecha_resolucion || ""}">
        </div>
      </div>

      <!-- PLATAFORMA -->
      <div>
        <p class="text-xs font-semibold text-[var(--verde-militar)] mb-1 uppercase tracking-wide">Plataforma</p>
        <input type="date" class="input w-full" id="fechaPlat-${item.id}" value="${item.fecha_reporte_plataforma || ""}">
      </div>

      <!-- COMUNICACIÓN -->
      <div>
        <p class="text-xs font-semibold text-[var(--verde-militar)] mb-1 uppercase tracking-wide">Comunicación</p>
        <div class="grid grid-cols-2 gap-2">
          <input type="date" class="input" id="com-${item.id}"      value="${item.fechaComunicacion || ""}">
          <input type="text" class="input" id="radicado-${item.id}" placeholder="Número de radicado" value="${item.numeroRadicadoComunicacion || ""}">
        </div>
      </div>

      <div class="flex justify-end pt-2">
        <button class="guardarAprobado bg-blue-600 text-white px-4 py-1.5 rounded-lg text-sm hover:bg-blue-700 transition"
                data-id="${item.id}">
          💾 Guardar cambios
        </button>
      </div>
    </div>
    ` : ""}
  </div>`;
}

function renderizarAprobados(lista) {
  const contenedor = document.getElementById("listaAprobados");
  contenedor.innerHTML = "";
  lista.forEach(item => {
    const wrapper = document.createElement("div");
    wrapper.innerHTML = generarCardAprobado(item);
    contenedor.appendChild(wrapper.firstElementChild);
  });
  activarEventosEdicionAprobados();
}

function activarEventosEdicionAprobados() {
  document.querySelectorAll(".editAprobado").forEach(btn => {
    btn.addEventListener("click", () => {
      document.getElementById(`form-${btn.dataset.id}`).classList.toggle("hidden");
    });
  });

  document.querySelectorAll(".guardarAprobado").forEach(btn => {
    btn.addEventListener("click", async () => {
      if (!puede("editarAprobados")) return;
      const id = btn.dataset.id;
      const estadoVal = document.getElementById(`estado-${id}`)?.value;
      const payload = {
        // estado como Integer (null si vacío, que el backend ignora)
        estado:                   estadoVal || null,
        numero_resolucion:        document.getElementById(`resol-${id}`).value       || null,
        valor_resolucion:         parseFloat(document.getElementById(`valor-${id}`).value) || null,
        fecha_resolucion:         document.getElementById(`fechaRes-${id}`).value    || null,
        fecha_reporte_plataforma: document.getElementById(`fechaPlat-${id}`).value  || null,
        numeroRadicadoComunicacion: document.getElementById(`radicado-${id}`).value || null,
        fechaComunicacion:        document.getElementById(`com-${id}`).value         || null,
      };

      try {
        const resp = await fetchSeguro(`/api/proyecciones/${id}/aprobado`, {
          method: "POST",
          body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error("Error guardando");
        alert("Cambios guardados correctamente");
        cargarAprobados();
      } catch (e) {
        alert("Error al guardar");
      }
    });
  });
}

async function cargarAprobados() {
  try {
    const resp = await fetchSeguro("/api/proyecciones/aprobados");
    const lista = await resp.json();
    renderizarAprobados(lista);
  } catch (e) {
    console.error("Error cargando aprobados:", e);
  }
}


// ============================================================
//  TABS
// ============================================================
function inicializarTabs() {
  const tabPendientesBtn = document.getElementById("tabPendientesBtn");
  const tabAprobadosBtn  = document.getElementById("tabAprobadosBtn");
  const tabPendientes    = document.getElementById("tabPendientes");
  const tabAprobados     = document.getElementById("tabAprobados");

  tabPendientesBtn.addEventListener("click", () => {
    tabPendientes.classList.remove("hidden");
    tabAprobados.classList.add("hidden");
    tabPendientesBtn.classList.add("border-[var(--verde-militar)]", "text-[var(--verde-militar)]");
    tabPendientesBtn.classList.remove("text-gray-400");
    tabAprobadosBtn.classList.remove("border-[var(--verde-militar)]", "text-[var(--verde-militar)]");
    tabAprobadosBtn.classList.add("text-gray-400");
  });

  tabAprobadosBtn.addEventListener("click", () => {
    tabAprobados.classList.remove("hidden");
    tabPendientes.classList.add("hidden");
    tabAprobadosBtn.classList.add("border-[var(--verde-militar)]", "text-[var(--verde-militar)]");
    tabAprobadosBtn.classList.remove("text-gray-400");
    tabPendientesBtn.classList.remove("border-[var(--verde-militar)]", "text-[var(--verde-militar)]");
    tabPendientesBtn.classList.add("text-gray-400");
  });
}


// ============================================================
//  INIT — espera el rol del backend antes de renderizar
// ============================================================
document.addEventListener("DOMContentLoaded", async () => {
  await cargarRolDesdeBackend();  // primero el rol
  inicializarTabs();
  await cargarProyecciones();     // luego los datos, ya con permisos resueltos
});
