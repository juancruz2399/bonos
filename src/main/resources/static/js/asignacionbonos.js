document.addEventListener("DOMContentLoaded", async () => {

  
  const cuerpoTabla = document.getElementById("cuerpoTabla");

  // 1) Cargar usuarios
  const usuarios = await fetchSeguro("/usuarios/listar")
    .then(res => res.ok ? res.json() : [])
    .catch(err => {
      console.error("Error cargando usuarios:", err);
      return [];
    });

  // 2) Cargar solicitudes
  const solicitudes = await fetchSeguro("/solicitudes/listar")
    .then(res => res.ok ? res.json() : [])
    .catch(err => {
      console.error("Error cargando solicitudes:", err);
      return [];
    });

  console.log("Solicitudes:", solicitudes);

  // 3) Renderizar la tabla (y añadir data-id en cada fila)
  cuerpoTabla.innerHTML = "";
  solicitudes.forEach(sol => {
    const fila = document.createElement("tr");
    // usa un campo que realmente identifique la solicitud devuelta por tu backend
    // ajusta 'id' / 'id_Solicitud' / 'idSolicitud' según tu API
    const idSolicitud = sol.id_Solicitud ?? sol.id ?? sol.idSolicitud ?? sol.idSolicitud;

    fila.dataset.id = idSolicitud; // data-id para delegación
    fila.innerHTML = `
      <td>${sol.idResponsable ?? ""}</td>
      <td>${sol.nombrePersona ?? ""}</td>
      <td>${sol.quyne ?? ""}</td>
      <td>${sol.idAfp ? sol.nombreAfp : "N/A"}</td>
      <td>${sol.nombrePrestacion ?? ""}</td>
      <td>${sol.idResponsable ? sol.nombreResponsable : "<span class='text-gray-400'>Sin asignar</span>"}</td>
      <td>${sol.fechaRadicacion ?? ""}</td>
      <td>${sol.estado ?? ""}</td>
      <td>${sol.folios ?? ""}</td>
      <td>
        <select class="selectUsuario w-full border border-gray-300 rounded p-1 text-sm">
          <option value="">Seleccionar...</option>
          ${usuarios.map(u => `<option value="${u.id_Usuario ?? u.id ?? u.idUsuario}">${u.nombre}</option>`).join("")}
        </select>
        <button type="button" class="btnAsignar bg-[var(--verde-militar)] text-white rounded px-2 py-1 mt-1 text-xs hover:bg-[#3b4219]">Asignar</button>
      </td>
    `;
    cuerpoTabla.appendChild(fila);
  });

  // 4) Inicializar Select2 sobre todos los selects generados
  if (window.jQuery && $.fn.select2) {
    $('.selectUsuario').select2({
      width: '100%',
      placeholder: "Seleccionar usuario...",
      allowClear: true
    });
  }

  // 5) Delegación de eventos: una sola escucha para todo el tbody
  cuerpoTabla.addEventListener('click', async (e) => {
    const btn = e.target.closest('.btnAsignar');
    if (!btn) return; // no se pulsó un botón Asignar

    // Obtener la fila asociada y el id de la solicitud desde data-id
    const fila = btn.closest('tr');
    const idSolicitud = fila?.dataset?.id;
    if (!idSolicitud) {
      alert("No se pudo identificar la solicitud (falta data-id).");
      return;
    }

    // Obtener select (Select2 puede haber envuelto el select original)
    // Si Select2 está activo, buscar el <select> original
    let select = fila.querySelector('.selectUsuario');
    // Si Select2 reemplazó el select visualmente, el value sigue en el original <select>
    const idUsuario = select ? select.value : null;

    if (!idUsuario) {
      alert("Seleccione un responsable antes de asignar.");
      return;
    }

    const confirmacion = confirm(`¿Asignar usuario ID ${idUsuario} a la solicitud ${idSolicitud}?`);
    if (!confirmacion) return;

    try {
      // Ajusta la URL de acuerdo a tu API real (añadí /api/ según tus endpoints previos)
      const url = `/asignar/${encodeURIComponent(idSolicitud)}/${encodeURIComponent(idUsuario)}`;

      const res = await fetchSeguro(url, { method: 'PUT' });

      if (res.ok) {
        // Si tu endpoint devuelve texto o JSON, podrías leerlo:
        // const body = await res.text();
        alert("Asignado correctamente ✅");
        // Opcional: actualizar solo la fila en lugar de recargar toda la página
        // aquí recargamos todo para simplificar
        location.reload();
      } else {
        const text = await res.text().catch(() => '');
        console.error("Error en asignación:", res.status, text);
        alert("❌ Error al asignar: " + (text || res.status));
      }
    } catch (err) {
      console.error("Error fetch asignar:", err);
      alert("❌ Error de conexión al asignar");
    }
  });

}); // DOMContentLoaded