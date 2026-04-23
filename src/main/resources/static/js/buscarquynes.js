// ===============================
// 📌 TOGGLE FORMULARIO
// ===============================
document.getElementById("btnRegistroRadicados").addEventListener("click", () => {
  const form = document.getElementById("formRadicados");
  form.classList.toggle("hidden");
});


// ===============================
// 📌 BUSCAR RADICADOS (NORMALES)
// ===============================
document.getElementById("buscarForm").addEventListener("submit", function(e) {
  e.preventDefault();

  const inicio = document.getElementById("fechaInicio").value;
  const fin = document.getElementById("fechaFin").value;

  fetchSeguro(`/radicados/buscar?inicio=${inicio}&fin=${fin}`)
    .then(res => res.json())
    .then(data => {

      const tbody = document.querySelector("#tablaRadicados tbody");
      tbody.innerHTML = "";

      if (data.length === 0) {
        tbody.innerHTML = `
          <tr>
            <td colspan="10" class="text-center py-2">Sin resultados</td>
          </tr>`;
        return;
      }

      data.forEach(r => {

        tbody.innerHTML += `
          <tr>
            <td>
              <input type="text" value="${r.quyne || ''}" 
                class="border px-2 py-1 rounded w-full"
                onchange="actualizarQuyne(${r.id}, this.value)">
            </td>
            <td>${r.fechaRadicacion || ''}</td>
            <td>${r.fechaRecibido || ''}</td>
            <td>${r.asunto || ''}</td>
            <td>${r.estado || ''}</td>
            <td>${r.usuario || ''}</td>
            <td>${r.responsableReparto || ''}</td>
            <td>${r.prestacion || ''}</td>
            <td>${r.folios || ''}</td>
            <td>${r.nuevo || ''}</td>
          </tr>
        `;
      });
    })
    .catch(err => {
      console.error(err);
      alert("Error al buscar radicados");
    });
});


// ===============================
// 📌 ACTUALIZAR QUYNE
// ===============================
function actualizarQuyne(id, nuevoQuyne) {

  fetchSeguro(`/radicados/actualizar-quyne/${id}`, {
    method: "PUT",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify({ quyne: nuevoQuyne })
  })
  .then(res => {
    if (!res.ok) throw new Error();
  })
  .catch(() => {
    alert("Error al actualizar el quyne");
  });
}

let listaResponsables = [];

async function cargarResponsables() {
  try {
    const res = await fetchSeguro("/usuarios/responsables");
    listaResponsables = await res.json();
  } catch (e) {
    console.error("Error cargando responsables", e);
  }
}

// Ejecutar al cargar la página
cargarResponsables();

let listaPrestaciones = [];

async function cargarPrestaciones() {
  try {
    const res = await fetchSeguro("/prestaciones");
    listaPrestaciones = await res.json();
  } catch (e) {
    console.error("Error cargando prestaciones", e);
  }
}

cargarPrestaciones();
// ===============================
// ⚠️ DEVOLUCIONES (CARGA APARTE)
// ===============================
document.getElementById("btnDevoluciones").addEventListener("click", () => {

  const inicio = document.getElementById("fechaInicio").value;
  const fin = document.getElementById("fechaFin").value;

  const contenedor = document.getElementById("contenedorDevoluciones");
  const tbody = document.getElementById("tbodyDevoluciones");

  fetchSeguro(`/devoluciones`)
    .then(res => res.json())
    .then(data => {

      tbody.innerHTML = "";

      if (data.length === 0) {
        tbody.innerHTML = `
          <tr>
            <td colspan="4" class="text-center py-2">
              Sin devoluciones
            </td>
          </tr>`;
      } else {

        data.forEach(r => {
			console.log(r)
		  tbody.innerHTML += `
		    <tr class="bg-red-50 border-b">
		
		      <td>
		        <input type="text" value="${r.quyne || ''}" 
		          class="border px-2 py-1 rounded w-full">
		      </td>
			   <td>
		        <input type="date" value="${r.fechaRadicacion || ''}" 
		          class="border px-2 py-1 rounded w-full">
		      </td>
		      <td>
				  <select class="select-prestacion border px-2 py-1 rounded w-full">
				    <option value="">-- Seleccionar --</option>
				    ${(listaPrestaciones || []).map(p => `
				      <option value="${p.id}" 
				        ${p.id == (r.prestacion || '') ? 'selected' : ''}>
				        ${p.nombre}
				      </option>
				    `).join("")}
				  </select>
				</td>
		
		     
			 <td>
		        <input type="text" value="${r.observaciones || ''}" 
		          class="border px-2 py-1 rounded w-full">
		      </td>
		      <td>
		        <select class="select-responsable border px-2 py-1 rounded">
		          <option value="">-- Reasignar --</option>
		          ${listaResponsables.map(u => `
		            <option value="${u.idUsuario}" ${u.idUsuario == r.idResponsable ? 'selected' : ''}>
		              ${u.nombre}
		            </option>
		          `).join("")}
		        </select>
		      </td>
		
		      <td>
		        <button onclick="guardarFilaDevolucion(this, ${r.idSolicitud})"
		          class="bg-green-600 text-white px-2 py-1 rounded">
		          💾
		        </button>
		      </td>
		
		    </tr>
		  `;
		});

      }

      // Mostrar contenedor
      contenedor.classList.remove("hidden");

    })
    .catch(err => {
      console.error(err);
      alert("Error al cargar devoluciones");
    });
});


// ===============================
// 🧠 OPCIONAL: OCULTAR DEVOLUCIONES SI CAMBIO FILTRO
// ===============================
document.getElementById("fechaInicio").addEventListener("change", ocultarDevoluciones);
document.getElementById("fechaFin").addEventListener("change", ocultarDevoluciones);
async function guardarFilaDevolucion(btn, idSolicitud) {

  const fila = btn.closest("tr");

  const quyne = fila.querySelector("input[type='text']").value;
  const fechaRadicacion = fila.querySelector("input[type='date']").value;
  const asunto = fila.querySelectorAll("input[type='text']")[1].value;
  const idResponsable = fila.querySelector(".select-responsable").value;

  // 🔥 FALTABA ESTO
  const prestacion = fila.querySelector(".select-prestacion").value;

  const data = {
    idSolicitud,
    quyne,
    fechaRadicacion,
    asunto,
    idResponsable,
    prestacion // ✅ correcto
  };
  console.log(data)
  try {
    const res = await fetchSeguro(`/devoluciones/actualizar`, {
      method: "PUT",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(data)
    });

    if (res.ok) {
      alert("✅ Actualizado correctamente");
      fila.classList.remove("bg-red-50");
    } else {
      alert("⚠️ Error al actualizar");
    }

  } catch (err) {
    console.error(err);
    alert("❌ Error de conexión");
  }
}
function ocultarDevoluciones() {
  const contenedor = document.getElementById("contenedorDevoluciones");
  contenedor.classList.add("hidden");
}

