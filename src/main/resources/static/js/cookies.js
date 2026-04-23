function getCookie(name) {
    const value = `; ${document.cookie}`;
    const parts = value.split(`; ${name}=`);
    if (parts.length === 2) return parts.pop().split(';').shift();
}	 
async function fetchSeguro(url, options = {}) {

  const csrfToken = getCookie('XSRF-TOKEN');

  options.headers = {
    ...(options.headers || {}),
    ...(csrfToken ? { 'X-XSRF-TOKEN': csrfToken } : {})
  };

  if (!(options.body instanceof FormData)) {
    options.headers['Content-Type'] = 'application/json';
  }

  options.credentials = 'same-origin';

  try {
    const response = await fetch(url, options);

    if (response.status === 401 || response.status === 403) {
      window.location.href = '/login';
      return;
    }

    return response;

  } catch (err) {
    console.error("Error de red:", err);
    alert("No se pudo conectar con el servidor");
    throw err;
  }
}
// 👇 FORZAR COOKIE CSRF correctamente
document.addEventListener("DOMContentLoaded", () => {
    fetchSeguro('/csrf');
});