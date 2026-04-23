
// ===============================
//  HISTORIAL (SECCIÓN 2 DEL MODAL)
// ===============================
function cargarHistorial(id) {
    const cont = document.getElementById("contenedorHistorial");

    cont.innerHTML = `
        <p class="text-gray-400 animate-pulse">Cargando historial...</p>
    `;

    fetchSeguro(`/timeline/${id}`)
        .then(res => res.json())
        .then(data => {
           
            if (!Array.isArray(data)) {
                cont.innerHTML = `<p class="text-red-500">Error: la respuesta no es una lista.</p>`;
                return;
            }

            // Agrupar por fecha
            const grupos = data.reduce((acc, ev) => {
                const fecha = ev.fecha.split("T")[0];
                if (!acc[fecha]) acc[fecha] = [];
                acc[fecha].push(ev);
                return acc;
            }, {});

            cont.innerHTML = "";

            Object.keys(grupos).forEach(fecha => {

                cont.insertAdjacentHTML("beforeend", `
                    <div class="mb-6">

                        <!-- Título de la fecha -->
						<h3 class="text-lg font-bold flex items-center mb-2" style="color:#4B5320;">
						    <span class="w-3 h-3 bg-green-700 rounded-full mr-2"></span>
						
						    ${fecha}
						    ${grupos[fecha][0].radicado ? ` - <span class="text-sm text-gray-600">Radicado: ${grupos[fecha][0].radicado}</span>` : ""}
						</h3>


                        <!-- Contenedor de items -->
                        <div class="ml-6 border-l pl-4">

                            ${grupos[fecha].map((ev, i) => {
                                const itemId = `item_${fecha}_${i}`.replace(/\W/g, "_");
								
                                return `
                                    <div class="mb-3">

                                        <!-- Resumen clickable -->
                                        <div 
                                            onclick="toggleItem('${itemId}')"
                                            class="p-3 bg-gray-100 rounded-lg shadow cursor-pointer hover:bg-gray-200 transition flex justify-between items-center"
                                        >
                                            <p><strong>${ev.tipo}, Radicado: ${ev.radicado}</strong> - ${ev.nombre} </p>
                                            <span class="text-xl font-bold text-gray-500">+</span>
                                        </div>

                                        <!-- Contenido desplegable -->
                                        <div id="${itemId}" class="hidden p-3 mt-1 bg-white border rounded-lg shadow">
                                            <p><strong>Tipo:</strong> ${ev.tipo}</p>
                                            <p><strong>Nombre:</strong> ${ev.nombre}</p>
                                            <p><strong>Descripción:</strong> ${ev.descripcion ?? "Sin descripción"}</p>
                                            <p><strong>Usuario:</strong> ${ev.usuario ?? "No registrado"}</p>

                                            ${
                                                ev.fecha ? 
                                                `<p><strong>Fecha completa:</strong> ${ev.fecha.replace("T", " ")}</p>` : 
                                                ""
                                            }
                                        </div>

                                    </div>
                                `;
                            }).join("")}

                        </div>

                    </div>
                `);
            });
        });
}

// Abre/cierra un item
function toggleItem(id) {
    document.getElementById(id).classList.toggle("hidden");
}


// ===============================
//  TABS INTERNOS DEL MODAL
// ===============================
const tabCheck = document.getElementById("tab-check");
const tabHistorial = document.getElementById("tab-historial");
const contenidoCheck = document.getElementById("contenidoCheck");
const contenidoHistorial = document.getElementById("contenidoHistorial");

tabCheck.addEventListener("click", () => {
    tabCheck.classList.add("tab-active");
    tabHistorial.classList.remove("tab-active");
    contenidoCheck.classList.remove("hidden");
    contenidoHistorial.classList.add("hidden");
});

tabHistorial.addEventListener("click", () => {
    tabHistorial.classList.add("tab-active");
    tabCheck.classList.remove("tab-active");
    contenidoHistorial.classList.remove("hidden");
    contenidoCheck.classList.add("hidden");
});