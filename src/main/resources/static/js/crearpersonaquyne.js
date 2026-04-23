  
      // Mostrar/ocultar formulario
    document.getElementById("btnNuevaSolicitud").addEventListener("click", () => {
      document.getElementById("formNuevaSolicitud").classList.toggle("hidden");
    });
    document.getElementById("btnNuevaPersona").addEventListener("click", () => {
      document.getElementById("formNuevaPersona").classList.toggle("hidden");
    });


  
  // === Añadir fila ===
  function agregarFilaPersona() {
    const template = document.getElementById("filaTemplate");
    const newRow = template.cloneNode(true);
    newRow.removeAttribute("id");
    newRow.style.display = "";
    document.querySelector("#tablaNuevaPersona tbody").appendChild(newRow);
    enableExcelLikeNavigation(newRow);
  }

  // === Validar y enviar ===
async function guardarPersona() {
  const filas = document.querySelectorAll("#tablaNuevaPersona tbody tr:not(#filaTemplate)");
  const personas = [];

  filas.forEach(fila => {
    fila.classList.remove("table-danger");
    fila.querySelectorAll(".documento-repetido-msg").forEach(el => el.remove());

    const inputs  = fila.querySelectorAll("input");
    const selects = fila.querySelectorAll("select");

    personas.push({
      primerNombre:    inputs[0]?.value.trim() || "",
      segundoNombre:   inputs[1]?.value.trim() || "",
      primerApellido:  inputs[2]?.value.trim() || "",
      segundoApellido: inputs[3]?.value.trim() || "",
      tipoDocumento:   selects[0]?.value || "",
      numeroDocumento: inputs[4]?.value.trim() || "",
      genero:          selects[1]?.value || null,
      afpId:           selects[2]?.value ? Number(selects[2].value) : null,
      epsId:           selects[3]?.value ? Number(selects[3].value) : null,
      municipioId:     selects[4]?.value ? Number(selects[4].value) : null,
    });
  });

  if (personas.length === 0) {
    alert("No hay personas para guardar.");
    return;
  }

  try {
    const res = await fetchSeguro("/nuevapersona", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(personas)
    });

    if (res.ok) {
      alert("✅ Personas guardadas correctamente");
      location.reload();

    } else if (res.status === 409) {
      const data = await res.json();
      const repetidos = data.documentosRepetidos || [];

      filas.forEach(fila => {
        const numDoc = fila.querySelectorAll("input")[4]?.value.trim() || "";

        if (repetidos.includes(numDoc)) {
          fila.classList.add("table-danger");

          const inputDoc = fila.querySelectorAll("input")[4];
          if (inputDoc) {
            const msg = document.createElement("div");
            msg.className = "text-danger small documento-repetido-msg mt-1";
            msg.textContent = "⚠️ Cédula ya registrada";
            inputDoc.insertAdjacentElement("afterend", msg);
          }
        }
      });

      alert(`⚠️ ${repetidos.length} cédula(s) ya existen en la base de datos. Corrígelas antes de guardar.`);

    } else {
      const errText = await res.text();
      console.error("Error del servidor:", errText);
      alert("⚠️ Error al guardar las personas");
    }

  } catch (err) {
    console.error("Error al guardar:", err);
    alert("❌ Error de conexión con el servidor");
  }
}
function limpiarTabla() {
  const tbody = document.querySelector('#tablaNuevaPersona tbody');
  tbody.querySelectorAll('tr:not(#filaTemplate)').forEach(tr => tr.remove());
}

function mostrarToast(mensaje, tipo) {
  const toast = document.createElement('div');
  toast.textContent = mensaje;
  toast.className = `toast-notificacion ${tipo}`;
  document.body.appendChild(toast);
  setTimeout(() => toast.remove(), 4000);
}

  // === Navegación tipo Excel ===
  function enableExcelLikeNavigation(row) {
    const inputs = row.querySelectorAll(".celda");
    inputs.forEach(input => {
      input.addEventListener("keydown", e => {
        const cells = Array.from(document.querySelectorAll(".celda"));
        const index = cells.indexOf(e.target);
        const cols = row.querySelectorAll(".celda").length;
        let next = null;
        switch (e.key) {
          case "ArrowRight": next = cells[index + 1]; break;
          case "ArrowLeft": next = cells[index - 1]; break;
          case "ArrowDown": next = cells[index + cols]; break;
          case "ArrowUp": next = cells[index - cols]; break;
        }
        if (next) {
          e.preventDefault();
          next.focus();
        }
      });
    });
  }

  // === Copiar/Pegar tipo Excel ===
  document.addEventListener("paste", e => {
    const target = e.target;
    if (!target.classList.contains("celda")) return;
    const text = e.clipboardData.getData("text");
    const values = text.split(/\t|\n/).filter(v => v.trim() !== "");
    if (values.length > 1) {
      e.preventDefault();
      const inputs = Array.from(document.querySelectorAll(".celda"));
      let idx = inputs.indexOf(target);
      values.forEach(val => {
        if (inputs[idx]) inputs[idx++].value = val;
      });
    }
  });
  
  let contadorFilas = 0;

function agregarFilaSolicitud() {
  const tabla = document.querySelector("#tablaNuevaSolicitud tbody");
  const filaOriginal = document.querySelector("#filaSolicitud");
  const nuevaFila = filaOriginal.cloneNode(true);

  nuevaFila.style.display = "";
  nuevaFila.removeAttribute("id");

  contadorFilas++;

  nuevaFila.querySelectorAll("input, select").forEach(el => {
    if (el.type === "checkbox") el.checked = false;
    else el.value = "";
  });

  inicializarBuscadorDocumento(nuevaFila);
  inicializarBuscadorRemitente(nuevaFila);   // ← NUEVO
  enableExcelLikeNavigation(nuevaFila);

  tabla.appendChild(nuevaFila);
}
// ─── BUSCADOR REMITENTE (AFP) ─────────────────────────────────────────────────
function inicializarBuscadorRemitente(fila) {
  const input  = fila.querySelector(".remitente-input");
  const lista  = fila.querySelector(".sugerencias-remitente");
  const hidden = fila.querySelector(".remitente-id");
  const btnCrear = fila.querySelector(".btn-crear-remitente");

  let timeout;

  input.addEventListener("input", () => {
    const term = input.value.trim();
    hidden.value = "";
    lista.innerHTML = "";
    lista.style.display = "none";

    // Mostrar botón "Crear" solo si hay texto y no hay id seleccionado
    btnCrear.style.display = term.length >= 2 ? "inline-block" : "none";

    if (term.length < 2) return;

    clearTimeout(timeout);
    timeout = setTimeout(async () => {
      try {
        const res = await fetchSeguro(`/afp/buscar?q=${encodeURIComponent(term)}`);
        if (!res.ok) throw new Error("Error al buscar remitentes");
        const remitentes = await res.json();

        lista.innerHTML = "";

        if (remitentes.length === 0) {
          // No hay coincidencias — mantener botón "Crear" visible
          return;
        }

        remitentes.forEach(r => {
          const li = document.createElement("li");
          li.classList.add("list-group-item", "list-group-item-action");
          li.textContent = r.text;   // espera { id, text } igual que personas
          li.dataset.id  = r.id;
          li.addEventListener("click", () => {
            input.value  = r.text;
            hidden.value = r.id;
            lista.innerHTML = "";
            lista.style.display = "none";
            btnCrear.style.display = "none";  // ya existe, no crear
          });
          lista.appendChild(li);
        });
        lista.style.display = "block";

      } catch (err) {
        console.error("Error buscando remitente:", err);
      }
    }, 300);
  });

  // Crear nuevo remitente
  btnCrear.addEventListener("click", async () => {
    const nombre = input.value.trim();
    if (!nombre) return;

    try {
      const res = await fetchSeguro("/afp/crear-rapido", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nombre })
      });
      if (!res.ok) throw new Error("No se pudo crear el remitente");
      const nuevo = await res.json();   // espera { id, text }

      input.value  = nuevo.text;
      hidden.value = nuevo.id;
      btnCrear.style.display = "none";
      lista.innerHTML = "";
      lista.style.display = "none";

      // feedback visual breve
      input.classList.add("is-valid");
      setTimeout(() => input.classList.remove("is-valid"), 1500);

    } catch (err) {
      console.error("Error creando remitente:", err);
      alert("❌ No se pudo crear el remitente");
    }
  });

  // Ocultar sugerencias al hacer clic fuera
  document.addEventListener("click", e => {
    if (!fila.contains(e.target)) {
      lista.style.display = "none";
    }
  });
}
function inicializarBuscadorDocumento(fila) {
  const input = fila.querySelector(".documento-input");
  const lista = fila.querySelector(".sugerencias");
  const hidden = fila.querySelector(".persona-id");

  let timeout;

  input.addEventListener("input", () => {
    const term = input.value.trim();
    hidden.value = ""; // limpiar id si cambia texto
    lista.innerHTML = "";
    lista.style.display = "none";

    if (term.length < 2) return; // no buscar con menos de 2 caracteres

    clearTimeout(timeout);
    timeout = setTimeout(async () => {
      try {
        const res = await fetchSeguro(`/personas/buscar?q=${encodeURIComponent(term)}`);
        if (!res.ok) throw new Error("Error al buscar personas");
        const personas = await res.json();

        if (personas.length === 0) return;

        lista.innerHTML = "";
        personas.forEach(p => {
          const li = document.createElement("li");
          li.classList.add("list-group-item", "list-group-item-action");
          li.textContent = p.text;
          li.dataset.id = p.id;
          li.addEventListener("click", () => {
            input.value = p.text;
            hidden.value = p.id;
            lista.innerHTML = "";
            lista.style.display = "none";
          });
          lista.appendChild(li);
        });
        lista.style.display = "block";
      } catch (err) {
        console.error("Error:", err);
      }
    }, 300);
  });

  // Ocultar sugerencias si se hace clic fuera
  document.addEventListener("click", e => {
    if (!fila.contains(e.target)) {
      lista.style.display = "none";
    }
  });
}
async function guardarSolicitud() {
  const filas = document.querySelectorAll("#tablaNuevaSolicitud tbody tr:not(#filaSolicitud)");
  const solicitudes = [];

  filas.forEach(fila => {
    const tipoSolicitud   = fila.querySelector(".select-tipo")?.value        || "";   // ← NUEVO
    const idPersona       = fila.querySelector(".persona-id")?.value         || null;
    const quyne           = fila.querySelector("input[placeholder='Ej. S-2232349']")?.value || "";
    const fechaRadicacion = fila.querySelectorAll("input[type='date']")[0]?.value || "";
    const fechaRecibido   = fila.querySelectorAll("input[type='date']")[1]?.value || "";
    const idAfp           = fila.querySelector(".remitente-id")?.value        || null;  // ← usa hidden del buscador
    const prestacion      = fila.querySelector(".select-prestacion")?.value   || null;
    const idResponsable   = fila.querySelector(".select-responsable")?.value  || null;
    const asunto          = fila.querySelector("input[placeholder='Ej. certificados']")?.value || "";
    const nuevo           = fila.querySelector("input[type='checkbox']")?.checked || false;
    const folios          = fila.querySelector("input[type='number']")?.value  || 0;

    solicitudes.push({
      tipoSolicitud,   // ← campo incluido ahora
      idPersona,
      quyne,
      fechaRadicacion,
      fechaRecibido,
      idAfp,
      prestacion,
      asunto,
      idResponsable,
      nuevo,
      folios
    });
  });

  if (solicitudes.length === 0) {
    alert("No hay solicitudes para guardar.");
    return;
  }

  try {
    const res = await fetchSeguro("/nuevasolicitud", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(solicitudes)
    });

    if (res.ok) {
      alert("✅ Solicitudes guardadas correctamente");
      location.reload();
    } else {
      const errText = await res.text();
      console.error("Error del servidor:", errText);
      alert("⚠️ Error al guardar las solicitudes");
    }
  } catch (err) {
    console.error("Error al guardar:", err);
    alert("❌ Error de conexión con el servidor");
  }
}
