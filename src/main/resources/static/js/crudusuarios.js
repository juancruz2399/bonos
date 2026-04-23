

async function crearUsuario() {

    const data = {
        nombre: document.getElementById("nombre").value,
        apellido: document.getElementById("apellido").value,
        cedula: document.getElementById("cedula").value,
        tipoCargoUsuario: document.getElementById("cargo").value,
        area: parseInt(document.getElementById("area").value)
    };

    const res = await fetchSeguro("/api/admin/usuarios", {
	    method: "POST",
	    body: JSON.stringify(data)
	});


    const pass = await res.text();

    const box = document.getElementById("tempPass");
    box.classList.remove("hidden");
    box.innerHTML = `
        Usuario creado correctamente<br>
        Password temporal:
        <span class="font-bold text-lg">${pass}</span>
    `;
}




async function cambiarPassword() {

    const nueva = document.getElementById("nueva").value;
    const confirmar = document.getElementById("confirmar").value;

    const msg = document.getElementById("msgPass");

    if(nueva !== confirmar){
        msg.className = "mt-4 p-3 rounded-lg bg-red-100 text-red-800";
        msg.innerText = "Las contraseñas no coinciden";
        msg.classList.remove("hidden");
        return;
    }

    const data = {
        actual: document.getElementById("actual").value,
        nueva: nueva
    };

    const res = await fetchSeguro("/api/usuarios/cambiar-password", {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    const txt = await res.text();

    msg.className = "mt-4 p-3 rounded-lg bg-green-100 text-green-800";
    msg.innerText = txt;
    msg.classList.remove("hidden");
}
	
	

function cargarUsuariosRoles() {
  fetchSeguro('/usuarios/roles')
    .then(res => res.json())
    .then(usuarios => {
      const tbody = document.getElementById('tablaUsuarios');
      tbody.innerHTML = '';

      usuarios.forEach(u => {
        const badges = u.roles.length > 0
          ? u.roles.map(r =>
              `<span class="badge bg-info me-1">${r}</span>`
            ).join('')
          : `<span class="text-muted">Sin roles</span>`;

        tbody.innerHTML += `
          <tr>
            <td>${u.nombre} ${u.apellido}</td>
            <td>${badges}</td>
            <td>
              <button class="btn btn-sm btn-warning"
                onclick="abrirModalRoles(${u.idUsuario})">
                Gestionar roles
              </button>
            </td>
          </tr>
        `;
      });
    });
}
let usuarioSeleccionado = null;

function abrirModalRoles(idUsuario) {
  usuarioSeleccionado = idUsuario;

  fetchSeguro(`/usuario/${idUsuario}/roles`)
    .then(res => res.json())
    .then(roles => {
      const tbody = document.getElementById('tablaRoles');
      tbody.innerHTML = '';

      roles.forEach(r => {
        tbody.innerHTML += `
          <tr>
            <td>${r.authority}</td>
            <td class="text-center">
              <input type="checkbox"
                     data-rol-id="${r.idRol}"
                     ${r.asignado ? 'checked' : ''}>
            </td>
          </tr>
        `;
      });

      $('#modalRoles').modal('show');
    });
}
function guardarRoles() {
  const roles = [];

  document
    .querySelectorAll('#tablaRoles input[type=checkbox]')
    .forEach(chk => {
      roles.push({
        idRol: Number(chk.dataset.rolId),
        asignado: chk.checked
      });
    });

  fetchSeguro('/usuario/asignar-roles', {
    method: 'POST',
    body: JSON.stringify({
      idUsuario: usuarioSeleccionado,
      roles: roles
    })
  })
  .then(() => {
    cargarUsuariosRoles();
    $('#modalRoles').modal('hide');
  });
}
	
let rolSeleccionado = null;
function cargarRoles() {

  fetchSeguro('/roles')
    .then(res => res.json())
    .then(roles => {
	  console.log(roles)
      const select = document.getElementById('selectRoles');
      select.innerHTML = '<option value="">Seleccione un rol</option>';

      roles.forEach(r => {
        select.innerHTML += `
          <option value="${r.idRol}">
            ${r.authority}
          </option>
        `;
      });
    })
    .catch(err => console.error('Error cargando roles', err));
}
function seleccionarRol(idRol) {

  if (!idRol) return;
  console.log(idRol)
  cargarPermisosRol(idRol);
}

function cargarPermisosRol(idRol) {
  rolSeleccionado = idRol;

  const btnGuardar = document.getElementById('btnGuardarPermisos');
  btnGuardar.disabled = true; // se deshabilita al cargar

  fetchSeguro(`/roles/${idRol}/permisos`)
    .then(res => res.json())
    .then(data => {
      const tbody = document.getElementById('tablaPermisos');
      tbody.innerHTML = '';

      data.forEach(p => {
        tbody.innerHTML += `
          <tr>
            <td>${p.codigo}</td>
            <td>${p.descripcion}</td>
            <td>
              <input type="checkbox"
                     data-id="${p.idPermiso}"
                     ${p.asignado ? 'checked' : ''}
                     onchange="habilitarGuardar()">
            </td>
          </tr>
        `;
      });
    });
}

function guardarPermisos() {
  const permisosIds = [];

  document.querySelectorAll('#tablaPermisos input[type="checkbox"]:checked')
    .forEach(cb => permisosIds.push(Number(cb.dataset.id)));

  fetchSeguro(`/roles/${rolSeleccionado}/permisos`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(permisosIds)
  })
  .then(() => alert('Permisos actualizados'));
}
function habilitarGuardar() {
  document.getElementById('btnGuardarPermisos').disabled = false;
}
document.addEventListener('DOMContentLoaded', () => {
  
  cargarUsuariosRoles();
  cargarRoles();
});