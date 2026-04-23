async function cargarRequerimientos() {
   const response = await fetchSeguro("/requerimientosobp/all", {
	        method: "GET",
	        headers: { "Content-Type": "application/json" }
	    });
  return await response.json();
	    
}

// ======================================================
// INICIALIZAR
// ======================================================
document.addEventListener("DOMContentLoaded", async () => {

  const data = await cargarRequerimientos();

  // =================== GRAFICA 1 ===================
  const entregados = data.filter(d => d.entregado).length;
  const noEntregados = data.length - entregados;

  new Chart(document.getElementById("grafEntregados"), {
    type: "doughnut",
    data: {
      labels: ["Entregados", "No Entregados"],
      datasets: [{
        data: [entregados, noEntregados],
        backgroundColor: ["#4b5320", "#d6cfb2"]
      }]
    }
  });

  // =================== GRAFICA 2 ===================
  const porTipo = {};
  data.forEach(d => porTipo[d.tipo_solicitud] = (porTipo[d.tipo_solicitud] || 0) + 1);

  new Chart(document.getElementById("grafTipo"), {
    type: "bar",
    data: {
      labels: Object.keys(porTipo),
      datasets: [{
        label: "Cantidad",
        data: Object.values(porTipo),
        backgroundColor: "#4b5320"
      }]
    }
  });

  // =================== GRAFICA 3 ===================
  const fechas = {};
  data.forEach(d => fechas[d.fecha_requerimiento] = (fechas[d.fecha_requerimiento] || 0) + 1);

  new Chart(document.getElementById("grafFechas"), {
    type: "line",
    data: {
      labels: Object.keys(fechas),
      datasets: [{
        label: "Requerimientos",
        data: Object.values(fechas),
        borderWidth: 2,
        borderColor: "#4b5320",
        fill: false
      }]
    }
  });

  // =================== TABLA ===================
$("#tablaRequerimientos").DataTable({
    data: data,
    columns: [
      { data: "nombre" },
      { data: "tipo_solicitud" },
      {
        data: "entregado",
        render: function (value, type, row) {
            let checked = value ? "checked" : "";
            return `
                <label class="inline-flex items-center cursor-pointer">
                  <input type="checkbox" class="entregadoToggle" data-id="${row.idRequerimiento}" ${checked}>
                </label>
            `;
        }
      },
      { data: "fecha_requerimiento" },
      { data: "nombrePersona" },
      { data: "numeroDocumentopersona" },
      { data: "idSolicitud" },
      {
        data: "idRequerimiento",
        orderable: false,
        title: "Acciones",
        render: function (id) {
            return `
                <button class="btnEliminar px-2 py-1 rounded bg-red-600 text-white text-xs hover:bg-red-700"
                        data-id="${id}">
                    <i class="fas fa-trash-alt"></i> Eliminar
                </button>
            `;
        }
      }
    ],
    language: {
        decimal: "",
        emptyTable: "No hay datos disponibles",
        info: "Mostrando _START_ a _END_ de _TOTAL_ registros",
        infoEmpty: "Mostrando 0 a 0 de 0 registros",
        infoFiltered: "(filtrado de _MAX_ registros totales)",
        lengthMenu: "Mostrar _MENU_ registros",
        loadingRecords: "Cargando...",
        processing: "Procesando...",
        search: "Buscar:",
        zeroRecords: "No se encontraron resultados",
        paginate: {
            first: "Primero",
            last: "Último",
            next: "Siguiente",
            previous: "Anterior"
        }
    }
});
	$('#tablaRequerimientos').on("change", ".entregadoToggle", function () {
    const id = $(this).data("id");
    const nuevoEstado = $(this).is(":checked");

    fetchSeguro(`/requerimientosobp/update-entregado/${id}?estado=${nuevoEstado}`, {
        method: "PUT"
    })
    .then(r => {
        if (!r.ok) throw "Error actualizando estado";
        return r.text();
    })
    .then(msg => console.log(msg))
    .catch(err => {
        alert("Hubo un error al actualizar el estado");
        console.error(err);
        $(this).prop("checked", !nuevoEstado); // revertir si falla
    });
});
 $('#tablaRequerimientos').on("click", ".btnEliminar", async function () {
    const id = $(this).data("id");
    const fila = $(this).closest("tr");

    const response = await fetchSeguro(`/requerimientosobp/delete/${id}`, {
      method: "DELETE"
    });

    if (!response) return;

    if (response.ok) {
      $("#tablaRequerimientos").DataTable().row(fila).remove().draw();
    } else {
      alert("Hubo un error al eliminar el requerimiento");
    }
  });
});
