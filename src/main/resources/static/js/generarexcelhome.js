document.getElementById("btnExcel").addEventListener("click", function() {
    const table = document.getElementById("tablaRadicados");
    const rows = Array.from(table.querySelectorAll("tbody tr"));

    if(rows.length === 0){
        alert("No hay datos para exportar.");
        return;
    }

    // Convertimos filas a objetos
    const data = rows.map(row => {
	    const cells = row.querySelectorAll("td");
	    // Convertimos fecha a dd/mm/yyyy
	    const formatDate = d => d ? new Date(d).toLocaleDateString() : '';
	    return {
	        Quyne: cells[0].innerText,
	        FechaRadicacion: formatDate(cells[1].innerText),
	        FechaRecibido: formatDate(cells[2].innerText),
	        Asunto: cells[3].innerText,
	        Estado: cells[4].innerText,
	        Usuario: cells[5].innerText,
	        Responsable: cells[6].innerText,
	        Prestacion: cells[7].innerText,
	        Folios: Number(cells[8].innerText),
	        Nuevo: cells[9].innerText === 'true' ? "Sí" : "No"
	    };
	});


    // Creamos workbook y hoja
    const wb = XLSX.utils.book_new();
    const ws = XLSX.utils.json_to_sheet(data);

    // Ajuste opcional: ancho de columnas automático
    // Ajustamos ancho de columnas automático para que se vea bonito
const colWidths = Object.keys(data[0]).map(k => ({ wch: Math.max(k.length, 15) }));
ws['!cols'] = colWidths;


    XLSX.utils.book_append_sheet(wb, ws, "Radicados");

    // Nombre dinámico usando fechas
    const inicio = document.getElementById("fechaInicio").value;
    const fin = document.getElementById("fechaFin").value;
    XLSX.writeFile(wb, `Radicados_${inicio}_a_${fin}.xlsx`);
});