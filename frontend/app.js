
// ==========================================
// CONFIGURACIÓN
// ==========================================

const API = "http://localhost:8080/api";
const AUTH_API = "http://localhost:8080/auth";
const TOKEN_KEY = "token";

let productos = [];
let ventas = [];
let detalles = [];


// ==========================================
// AUTENTICACIÓN JWT
// ==========================================

function mostrarLogin(mensaje = "") {
  document.getElementById("appLayout").style.display = "none";
  document.getElementById("loginScreen").style.display = "flex";

  document.getElementById("mensajeLogin").textContent = mensaje;
  document.getElementById("mensajeLogin").style.color = "#dc2626";
  document.getElementById("password").value = "";
}

function mostrarAplicacion() {
  document.getElementById("loginScreen").style.display = "none";
  document.getElementById("appLayout").style.display = "flex";
}

async function iniciarSesion(e) {
  e.preventDefault();

  const username = document.getElementById("username").value.trim();
  const password = document.getElementById("password").value;

  const mensaje = document.getElementById("mensajeLogin");
  const boton = document.getElementById("btnLogin");

  boton.disabled = true;
  boton.textContent = "Ingresando...";
  mensaje.textContent = "";

  try {
    const respuesta = await fetch(`${AUTH_API}/login`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        username: username,
        password: password
      })
    });

    const texto = await respuesta.text();
    const resultado = texto ? JSON.parse(texto) : {};

    if (!respuesta.ok) {
      throw new Error(
          resultado.message || "Usuario o contraseña incorrectos"
      );
    }

    if (!resultado.token) {
      throw new Error("El servidor no devolvió un token JWT");
    }

    // Guardar token
    localStorage.setItem(TOKEN_KEY, resultado.token);

    // Mostrar aplicación
    mostrarAplicacion();

    // Cargar información
    await cargarTodo();

  } catch (error) {
    mensaje.textContent = error.message || "No fue posible iniciar sesión";
    mensaje.style.color = "#dc2626";

    localStorage.removeItem(TOKEN_KEY);

  } finally {
    boton.disabled = false;
    boton.textContent = "Ingresar";
  }
}

function cerrarSesion() {
  localStorage.removeItem(TOKEN_KEY);

  productos = [];
  ventas = [];
  detalles = [];

  document.getElementById("tablaProductos").innerHTML = "";
  document.getElementById("tablaVentas").innerHTML = "";
  document.getElementById("tablaDetalles").innerHTML = "";

  document.getElementById("totalProductos").textContent = "0";
  document.getElementById("totalVentas").textContent = "0";
  document.getElementById("totalDetalles").textContent = "0";

  mostrarLogin("Sesión cerrada correctamente.");
}


// Eventos del login y cierre de sesión

document.getElementById("formLogin")
    .addEventListener("submit", iniciarSesion);

document.getElementById("btnLogout")
    .addEventListener("click", cerrarSesion);


// ==========================================
// NAVEGACIÓN
// ==========================================

function mostrarSeccion(id) {

  document.querySelectorAll(".seccion").forEach(seccion => {
    seccion.classList.add("oculto");
  });

  document.getElementById(id).classList.remove("oculto");

  if (id === "productos") cargarProductos();
  if (id === "ventas") cargarVentas();
  if (id === "detalles") cargarDetalles();
  if (id === "inicio") actualizarIndicadores();
}


// ==========================================
// MENSAJES
// ==========================================

function mostrarMensaje(texto, error = false) {

  const mensaje = document.getElementById("mensaje");

  mensaje.textContent = texto;
  mensaje.style.color = error ? "#dc2626" : "#15803d";
}


// ==========================================
// PETICIONES HTTP CON JWT
// ==========================================

async function peticion(endpoint, opciones = {}) {

  const token = localStorage.getItem(TOKEN_KEY);

  const headers = {
    "Content-Type": "application/json",
    ...opciones.headers
  };

  // Agregar JWT automáticamente
  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const respuesta = await fetch(`${API}/${endpoint}`, {
    ...opciones,
    headers
  });

  // Sesión vencida o acceso no autorizado
  if (respuesta.status === 401 || respuesta.status === 403) {

    cerrarSesion();

    throw new Error(
        "Tu sesión expiró o no tienes autorización. Inicia sesión nuevamente."
    );
  }

  if (!respuesta.ok) {

    const texto = await respuesta.text();

    throw new Error(
        texto || `Error HTTP ${respuesta.status}`
    );
  }

  if (respuesta.status === 204) {
    return null;
  }

  const texto = await respuesta.text();

  return texto ? JSON.parse(texto) : null;
}


// ==========================================
// OPERACIONES GENERALES
// ==========================================

async function consultar(endpoint) {
  return peticion(endpoint);
}

async function registrar(endpoint, datos) {

  return peticion(endpoint, {
    method: "POST",
    body: JSON.stringify(datos)
  });
}

async function actualizar(endpoint, datos) {

  return peticion(endpoint, {
    method: "PUT",
    body: JSON.stringify(datos)
  });
}

async function eliminar(endpoint) {

  return peticion(endpoint, {
    method: "DELETE"
  });
}


// ==========================================
// INDICADORES
// ==========================================

function actualizarIndicadores() {

  document.getElementById("totalProductos").textContent =
      productos.length;

  document.getElementById("totalVentas").textContent =
      ventas.length;

  document.getElementById("totalDetalles").textContent =
      detalles.length;
}

async function cargarTodo() {

  await Promise.all([
    cargarProductos(),
    cargarVentas(),
    cargarDetalles()
  ]);

  actualizarIndicadores();
}


// ==========================================
// PRODUCTOS
// ==========================================

async function cargarProductos() {

  try {

    productos = await consultar("producto");

    mostrarProductos();
    actualizarIndicadores();

  } catch (error) {

    mostrarMensaje(error.message, true);
  }
}


function mostrarProductos() {

  const tabla = document.getElementById("tablaProductos");

  const filtro = document
      .getElementById("buscarProducto")
      .value.toLowerCase();

  tabla.innerHTML = "";

  productos
      .filter(p =>
          p.nombre.toLowerCase().includes(filtro) ||
          p.marca.toLowerCase().includes(filtro)
      )
      .forEach(p => {

        tabla.innerHTML += `
                <tr>
                    <td>${p.id}</td>
                    <td>${p.nombre}</td>
                    <td>${p.marca}</td>
                    <td>${p.precioCompra}</td>
                    <td>${p.precioVenta}</td>
                    <td>${p.stock}</td>
                    <td>
                        <button onclick="editarProducto(${p.id})">
                            Editar
                        </button>

                        <button onclick="eliminarProducto(${p.id})">
                            Eliminar
                        </button>
                    </td>
                </tr>
            `;
      });
}


// Buscador de productos

document.getElementById("buscarProducto")
    .addEventListener("input", mostrarProductos);


// Registrar producto

document.getElementById("formProducto")
    .addEventListener("submit", async e => {

      e.preventDefault();

      const datos = {

        nombre: document.getElementById("nombre").value,

        marca: document.getElementById("marca").value,

        precioCompra: Number(
            document.getElementById("precioCompra").value
        ),

        precioVenta: Number(
            document.getElementById("precioVenta").value
        ),

        stock: Number(
            document.getElementById("stock").value
        )
      };

      try {

        await registrar("producto", datos);

        mostrarMensaje("Producto registrado correctamente");

        e.target.reset();

        await cargarProductos();

      } catch (error) {

        mostrarMensaje(error.message, true);
      }
    });


// Editar producto

async function editarProducto(id) {

  const p = productos.find(item => item.id === id);

  if (!p) return;

  const nombre = prompt("Nombre:", p.nombre);
  if (nombre === null) return;

  const marca = prompt("Marca:", p.marca);
  if (marca === null) return;

  const precioCompra = prompt("Precio de compra:", p.precioCompra);
  if (precioCompra === null) return;

  const precioVenta = prompt("Precio de venta:", p.precioVenta);
  if (precioVenta === null) return;

  const stock = prompt("Stock:", p.stock);
  if (stock === null) return;

  const datos = {

    nombre,

    marca,

    precioCompra: Number(precioCompra),

    precioVenta: Number(precioVenta),

    stock: Number(stock)
  };

  try {

    await actualizar(`producto/${id}`, datos);

    mostrarMensaje("Producto actualizado correctamente");

    await cargarProductos();

  } catch (error) {

    mostrarMensaje(error.message, true);
  }
}


// Eliminar producto

async function eliminarProducto(id) {

  if (!confirm("¿Deseas eliminar este producto?")) return;

  try {

    await eliminar(`producto/${id}`);

    mostrarMensaje("Producto eliminado correctamente");

    await cargarProductos();

  } catch (error) {

    mostrarMensaje(
        "No se pudo eliminar. Puede tener detalles de venta asociados.",
        true
    );
  }
}


// ==========================================
// VENTAS
// ==========================================

async function cargarVentas() {

  try {

    ventas = await consultar("venta");

    mostrarVentas();
    actualizarIndicadores();

  } catch (error) {

    mostrarMensaje(error.message, true);
  }
}


function mostrarVentas() {

  const tabla = document.getElementById("tablaVentas");

  const filtro = document
      .getElementById("buscarVenta")
      .value.toLowerCase();

  tabla.innerHTML = "";

  ventas
      .filter(v =>
          String(v.id).includes(filtro) ||
          String(v.cliente).includes(filtro)
      )
      .forEach(v => {

        tabla.innerHTML += `
                <tr>
                    <td>${v.id}</td>
                    <td>${v.total}</td>
                    <td>${v.cliente}</td>
                    <td>${v.vueltos}</td>
                    <td>
                        <button onclick="editarVenta(${v.id})">
                            Editar
                        </button>

                        <button onclick="eliminarVenta(${v.id})">
                            Eliminar
                        </button>
                    </td>
                </tr>
            `;
      });
}


// Buscador de ventas

document.getElementById("buscarVenta")
    .addEventListener("input", mostrarVentas);


// Registrar venta

document.getElementById("formVenta")
    .addEventListener("submit", async e => {

      e.preventDefault();

      const datos = {

        total: Number(
            document.getElementById("total").value
        ),

        cliente: Number(
            document.getElementById("cliente").value
        ),

        vueltos: Number(
            document.getElementById("vueltos").value
        )
      };

      try {

        await registrar("venta", datos);

        mostrarMensaje("Venta registrada correctamente");

        e.target.reset();

        await cargarVentas();

      } catch (error) {

        mostrarMensaje(error.message, true);
      }
    });


// Editar venta

async function editarVenta(id) {

  const v = ventas.find(item => item.id === id);

  if (!v) return;

  const total = prompt("Total:", v.total);
  if (total === null) return;

  const cliente = prompt("ID del cliente:", v.cliente);
  if (cliente === null) return;

  const vueltos = prompt("Vueltos:", v.vueltos);
  if (vueltos === null) return;

  const datos = {

    total: Number(total),

    cliente: Number(cliente),

    vueltos: Number(vueltos)
  };

  try {

    await actualizar(`venta/${id}`, datos);

    mostrarMensaje("Venta actualizada correctamente");

    await cargarVentas();

  } catch (error) {

    mostrarMensaje(error.message, true);
  }
}


// Eliminar venta

async function eliminarVenta(id) {

  if (!confirm("¿Deseas eliminar esta venta?")) return;

  try {

    await eliminar(`venta/${id}`);

    mostrarMensaje("Venta eliminada correctamente");

    await cargarVentas();

  } catch (error) {

    mostrarMensaje(
        "No se pudo eliminar. Puede tener detalles asociados.",
        true
    );
  }
}


// ==========================================
// DETALLES DE VENTA
// ==========================================

async function cargarDetalles() {

  try {

    detalles = await consultar("detalle");

    mostrarDetalles();
    actualizarIndicadores();

  } catch (error) {

    mostrarMensaje(error.message, true);
  }
}


function mostrarDetalles() {

  const tabla = document.getElementById("tablaDetalles");

  const filtro = document
      .getElementById("buscarDetalle")
      .value.toLowerCase();

  tabla.innerHTML = "";

  detalles
      .filter(d =>
          String(d.id).includes(filtro) ||
          String(d.productoId).includes(filtro) ||
          String(d.ventaId).includes(filtro)
      )
      .forEach(d => {

        tabla.innerHTML += `
                <tr>
                    <td>${d.id}</td>
                    <td>${d.cantidad}</td>
                    <td>${d.subtotal}</td>
                    <td>${d.productoId}</td>
                    <td>${d.ventaId}</td>
                    <td>
                        <button onclick="editarDetalle(${d.id})">
                            Editar
                        </button>

                        <button onclick="eliminarDetalle(${d.id})">
                            Eliminar
                        </button>
                    </td>
                </tr>
            `;
      });
}


// Buscador de detalles

document.getElementById("buscarDetalle")
    .addEventListener("input", mostrarDetalles);


// Registrar detalle

document.getElementById("formDetalle")
    .addEventListener("submit", async e => {

      e.preventDefault();

      const datos = {

        cantidad: Number(
            document.getElementById("cantidad").value
        ),

        subtotal: Number(
            document.getElementById("subtotal").value
        ),

        productoId: Number(
            document.getElementById("productoId").value
        ),

        ventaId: Number(
            document.getElementById("ventaId").value
        )
      };

      try {

        await registrar("detalle", datos);

        mostrarMensaje("Detalle registrado correctamente");

        e.target.reset();

        await cargarDetalles();

      } catch (error) {

        mostrarMensaje(error.message, true);
      }
    });


// Editar detalle

async function editarDetalle(id) {

  const d = detalles.find(item => item.id === id);

  if (!d) return;

  const cantidad = prompt("Cantidad:", d.cantidad);
  if (cantidad === null) return;

  const subtotal = prompt("Subtotal:", d.subtotal);
  if (subtotal === null) return;

  const productoId = prompt("ID del producto:", d.productoId);
  if (productoId === null) return;

  const ventaId = prompt("ID de la venta:", d.ventaId);
  if (ventaId === null) return;

  const datos = {

    cantidad: Number(cantidad),

    subtotal: Number(subtotal),

    productoId: Number(productoId),

    ventaId: Number(ventaId)
  };

  try {

    await actualizar(`detalle/${id}`, datos);

    mostrarMensaje("Detalle actualizado correctamente");

    await cargarDetalles();

  } catch (error) {

    mostrarMensaje(error.message, true);
  }
}


// Eliminar detalle

async function eliminarDetalle(id) {

  if (!confirm("¿Deseas eliminar este detalle?")) return;

  try {

    await eliminar(`detalle/${id}`);

    mostrarMensaje("Detalle eliminado correctamente");

    await cargarDetalles();

  } catch (error) {

    mostrarMensaje(error.message, true);
  }
}


// ==========================================
// INICIO DE LA APLICACIÓN
// ==========================================

async function iniciarAplicacion() {

  const token = localStorage.getItem(TOKEN_KEY);

  // Si no hay token, mostrar login
  if (!token) {

    mostrarLogin();

    return;
  }

  try {

    // Comprobar que el token todavía sea válido
    await consultar("producto");

    // Si responde correctamente, mostrar panel
    mostrarAplicacion();

    // Cargar información del sistema
    await cargarTodo();

  } catch (error) {

    // Token inválido o vencido
    localStorage.removeItem(TOKEN_KEY);

    mostrarLogin(
        "Tu sesión ha expirado. Inicia sesión nuevamente."
    );
  }
}


// Ejecutar aplicación
iniciarAplicacion();
