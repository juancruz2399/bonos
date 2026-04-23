let solicitudes = [];

function previsualizar() {
    const file = document.getElementById("fileInput").files[0];
    if (!file) {
        alert("Seleccione un archivo");
        return;
    }

    const form = new FormData();
    form.append("file", file);

    fetchSeguro("/preview", {
        method: "POST",
        body: form
    })
    .then(r => {
        if (!r.ok) throw new Error("Error al leer Excel");
        return r.json();
    })
    .then(data => {
        solicitudes = data;
        mostrarPreview(data);
    })
    .catch(e => alert(e.message));
}

function mostrarPreview(data) {
    const head = document.querySelector("#tablaPreview thead");
    const body = document.querySelector("#tablaPreview tbody");

    head.innerHTML = "";
    body.innerHTML = "";

    if (!data || data.length === 0) {
        alert("No hay datos válidos en el archivo");
        return;
    }

    // Encabezados legibles
    const columnas = [
        "numeroDocumento",
        "nombrePersona",
        "nombreAfp",
        "quyne",
        "fechaRadicacion",
        "valorResolucion",
        "estado",
        "nombreResponsable"
    ];

    const hrow = document.createElement("tr");
    columnas.forEach(c => {
        const th = document.createElement("th");
        th.textContent = c;
        hrow.appendChild(th);
    });
    head.appendChild(hrow);

    data.slice(0, 100).forEach(row => {
        const tr = document.createElement("tr");

        columnas.forEach(c => {
            const td = document.createElement("td");
            td.textContent = row[c] ?? "";
            tr.appendChild(td);
        });

        body.appendChild(tr);
    });

    document.getElementById("resumen").innerHTML = `
        <b>Filas detectadas:</b> ${data.length}<br>
        <b>Vista previa:</b> primeras 100 filas
    `;

    document.getElementById("btnImportar").disabled = false;
}

function importar() {
    const file = document.getElementById("fileInput").files[0];
    if (!file) {
        alert("Seleccione un archivo para importar");
        return;
    }

    if (!confirm("¿Desea importar definitivamente estas solicitudes?")) return;

    const form = new FormData();
    form.append("file", file);
	for (let [key, value] of form.entries()) {
	    console.log(key, value);
	}
    fetchSeguro("/importar/cargar-excel", {
        method: "POST",
        body: form
    })
    .then(r => r.text())
    .then(msg => {
        alert(msg);
        solicitudes = [];
        document.querySelector("#tablaPreview tbody").innerHTML = "";
        document.getElementById("fileInput").value = "";
    })
    .catch(e => alert("Error importando: " + e.message));
}