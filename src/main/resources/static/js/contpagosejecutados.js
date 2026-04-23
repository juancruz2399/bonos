// Cargar pagos ejecutados
function cargarPagosEjecutados() {
    fetchSeguro('/api/pagos') // Endpoint que devuelve todos los pagos ejecutados
        .then(res => res.json())
        .then(data => {
            const tabla = document.getElementById('tablaPagosEjecutados');
            tabla.innerHTML = '';

            data.forEach(p => {
                const fila = document.createElement('tr');

                fila.innerHTML = `
                    <td class="px-4 py-2">${p.cedula || ''}</td>
                    <td class="px-4 py-2">${p.nombre || ''}</td>
                    <td class="px-4 py-2">${p.numeroResolucion || ''}</td>
                    <td class="px-4 py-2">${p.fechaPago || ''}</td>
                    <td class="px-4 py-2">${p.valorPagado || 0}</td>
                    <td class="px-4 py-2">${p.intereses || 0}</td>
                    <td class="px-4 py-2">${p.medioPago || ''}</td>
                    <td class="px-4 py-2">${p.vigencia || ''}</td>
                    <td class="px-4 py-2">${p.estado || ''}</td>
                `;

                tabla.appendChild(fila);
            });
        })
        .catch(err => console.error('Error cargando pagos ejecutados:', err));
}