/* =================================================
   GYMFIT - FUNCIONALIDADES DE LA INTERFAZ
   Evidencia: GA6-220501096-AA3-EV03
================================================= */

document.addEventListener("DOMContentLoaded", () => {

    const API_URL = "https://solid-palm-tree-jr7rv97qggr7hvg-8080.app.github.dev";

    const navbar = document.querySelector(".navbar");
    const menu = document.getElementById("menuPrincipal");
    const menuToggle = document.querySelector(".menu-toggle");
    const menuLinks = document.querySelectorAll(".menu-link");
    const toast = document.getElementById("toast");

    let lastFocusedElement = null;
    let toastTimer;

    // ============================
    // MENÚ RESPONSIVE
    // ============================

    if (menuToggle && menu) {

        menuToggle.addEventListener("click", () => {

            const isOpen = menu.classList.toggle("open");

            menuToggle.setAttribute(
                "aria-expanded",
                String(isOpen)
            );

            menuToggle.setAttribute(
                "aria-label",
                isOpen
                    ? "Cerrar menú de navegación"
                    : "Abrir menú de navegación"
            );

        });

    }

    if (menuLinks.length > 0) {

        menuLinks.forEach((link) => {

            link.addEventListener("click", () => {

                if (menu) {
                    menu.classList.remove("open");
                }

                if (menuToggle) {
                    menuToggle.setAttribute(
                        "aria-expanded",
                        "false"
                    );
                }

            });

        });

    }

    // ============================
    // NAVBAR AL HACER SCROLL
    // ============================

    const updateNavbar = () => {

        if (navbar) {

            navbar.classList.toggle(
                "scrolled",
                window.scrollY > 50
            );

        }

    };

    window.addEventListener(
        "scroll",
        updateNavbar,
        { passive: true }
    );

    updateNavbar();

    // ============================
    // ENLACE ACTIVO SEGÚN SECCIÓN
    // ============================

    const sections =
        document.querySelectorAll(".section-anchor");

    if ("IntersectionObserver" in window) {

        const observer = new IntersectionObserver(
            (entries) => {

                entries.forEach((entry) => {

                    if (!entry.isIntersecting) {
                        return;
                    }

                    menuLinks.forEach((link) => {

                        link.classList.toggle(
                            "active",
                            link.getAttribute("href") ===
                            `#${entry.target.id}`
                        );

                    });

                });

            },
            {
                threshold: 0.45
            }
        );

        sections.forEach((section) => {
            observer.observe(section);
        });

    }

    // ============================
    // MENSAJES DE CONFIRMACIÓN
    // ============================

    const showToast = (message) => {

        if (!toast) {
            return;
        }

        clearTimeout(toastTimer);

        toast.textContent = message;

        toast.classList.add("show");

        toastTimer = setTimeout(() => {

            toast.classList.remove("show");

        }, 4500);

    };

    // ============================
    // MODALES
    // ============================

    const openModal = (modal) => {

        if (!modal) {
            return;
        }

        lastFocusedElement = document.activeElement;

        modal.classList.add("open");

        modal.setAttribute(
            "aria-hidden",
            "false"
        );

        const firstField =
            modal.querySelector(
                "input, select, textarea, button"
            );

        if (firstField) {
            firstField.focus();
        }

        document.body.style.overflow = "hidden";

    };

    const closeModal = (modal) => {

        if (!modal) {
            return;
        }

        modal.classList.remove("open");

        modal.setAttribute(
            "aria-hidden",
            "true"
        );

        document.body.style.overflow = "";

        if (lastFocusedElement) {
            lastFocusedElement.focus();
        }

    };

    const modalReserva =
        document.getElementById("modalReserva");

    const modalLogin =
        document.getElementById("modalLogin");
    // ============================
// CONTROL DE ACCESO
// ============================

if (sessionStorage.getItem("gymfitToken")) {
    document.body.classList.add("authenticated");
} else {
    document.body.classList.remove("authenticated");
    openModal(modalLogin);
}    

    // ============================
    // ABRIR RESERVA
    // ============================

    const btnReserva =
        document.getElementById("btnReserva");

    const solicitarReserva = () => {
        if (!sessionStorage.getItem("gymfitToken")) {
            showToast("Debes iniciar sesión para reservar una clase.");
            openModal(modalLogin);
            return;
        }
        openModal(modalReserva);
    };

    if (btnReserva) {
        btnReserva.addEventListener("click", solicitarReserva);
    }

    // ============================
   // ESTADO DE SESIÓN Y CERRAR SESIÓN
// ============================

const btnLogin = document.getElementById("btnLogin");
const saludoUsuario = document.getElementById("saludoUsuario");

const actualizarEstadoSesion = () => {
    const token = sessionStorage.getItem("gymfitToken");
    const nombre = sessionStorage.getItem("gymfitNombre");

    if (token) {
        document.body.classList.add("authenticated");

        if (saludoUsuario) {
            saludoUsuario.textContent = `Hola, ${nombre || "usuario"}`;
            saludoUsuario.hidden = false;
        }

        if (btnLogin) {
            btnLogin.textContent = "Cerrar sesión";
        }
    } else {
        document.body.classList.remove("authenticated");

        if (saludoUsuario) {
            saludoUsuario.hidden = true;
        }

        if (btnLogin) {
            btnLogin.textContent = "Iniciar Sesión";
        }
    }
};

actualizarEstadoSesion();

if (btnLogin) {
    btnLogin.addEventListener("click", () => {

        if (sessionStorage.getItem("gymfitToken")) {
            sessionStorage.removeItem("gymfitToken");
            sessionStorage.removeItem("gymfitNombre");
            sessionStorage.removeItem("gymfitCorreo");

            actualizarEstadoSesion();

            showToast("Has cerrado sesión correctamente.");
            openModal(modalLogin);

        } else {
            openModal(modalLogin);
        }

    });
}

    // ============================
    // RESERVAR UNA CLASE
    // ============================

    document
        .querySelectorAll(".reservar-clase")
        .forEach((button) => {
            button.addEventListener("click", () => {
                const campoClase =
                    document.getElementById("clase");

                if (campoClase) {
                    campoClase.value = button.dataset.clase;
                }

                solicitarReserva();
            });
        });

    // ============================
 // ============================
// CERRAR MODALES
// ============================

document
    .querySelectorAll("[data-close-modal]")
    .forEach((button) => {
        button.addEventListener("click", () => {
            const modal = button.closest(".modal");

            if (
                modal === modalLogin &&
                !document.body.classList.contains("authenticated")
            ) {
                return;
            }

            closeModal(modal);
        });
    });

[modalReserva, modalLogin]
    .filter(Boolean)
    .forEach((modal) => {
        modal.addEventListener("click", (event) => {
            if (event.target !== modal) return;

            if (
                modal === modalLogin &&
                !document.body.classList.contains("authenticated")
            ) {
                return;
            }

            closeModal(modal);
        });
    });

    // ============================
    // ============================
// CERRAR CON ESC
// ============================

document.addEventListener("keydown", (event) => {
    if (event.key !== "Escape") return;

    document.querySelectorAll(".modal.open").forEach((modal) => {
        if (
            modal === modalLogin &&
            !document.body.classList.contains("authenticated")
        ) {
            return;
        }

        closeModal(modal);
    });
});
    // ============================
    // RESERVA DE CLASE
    // ============================

    const formReserva =
        document.getElementById("formReserva");

    if (formReserva) {
        formReserva.addEventListener("submit", async (event) => {
            event.preventDefault();

            if (!formReserva.checkValidity()) {
                formReserva.reportValidity();
                return;
            }

            const token = sessionStorage.getItem("gymfitToken");

            if (!token) {
                showToast("Debes iniciar sesión para reservar.");
                closeModal(modalReserva);
                openModal(modalLogin);
                return;
            }

            const clase =
                document.getElementById("clase").value;

            const clases = {
                "CrossFit": 1,
                "Spinning": 2,
                "Yoga": 3
            };

            const idClase = clases[clase];

            if (!idClase) {
                showToast("Selecciona una clase válida.");
                return;
            }

            const reserva = {
                idClase: idClase,
                fechaReserva: new Date().toISOString().split("T")[0]
            };

            try {
                const response = await fetch(
                    `${API_URL}/api/reservas`,
                    {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json",
                            "Authorization": `Bearer ${token}`
                        },
                        body: JSON.stringify(reserva)
                    }
                );

                const datos = await response.json().catch(() => ({}));

                if (!response.ok) {
                    if (response.status === 401) {
                        sessionStorage.removeItem("gymfitToken");
                        sessionStorage.removeItem("gymfitNombre");
                        sessionStorage.removeItem("gymfitCorreo");
                        closeModal(modalReserva);
                        openModal(modalLogin);
                    }

                    throw new Error(
                        datos.mensaje || `Error HTTP: ${response.status}`
                    );
                }

                const nombre =
                    sessionStorage.getItem("gymfitNombre") || "Usuario";

                showToast(
                    datos.mensaje ||
                    `Reserva registrada correctamente para ${nombre}: ${clase}.`
                );

                formReserva.reset();
                closeModal(modalReserva);

            } catch (error) {
                console.error("Error al registrar reserva:", error);
                showToast(error.message || "No fue posible registrar la reserva.");
            }
        });
    }

    // ============================
    // INICIO DE SESIÓN
    // ============================

    const formLogin =
        document.getElementById("formLogin");

    if (formLogin) {
        formLogin.addEventListener("submit", async (event) => {
            event.preventDefault();

            if (!formLogin.checkValidity()) {
                formLogin.reportValidity();
                return;
            }

            const correo =
                document.getElementById("loginCorreo").value.trim();

            const contrasena =
                document.getElementById("loginPassword").value;

            try {
                const respuesta = await fetch(
                    `${API_URL}/api/login`,
                    {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json"
                        },
                        body: JSON.stringify({
                            correo: correo,
                            contrasena: contrasena
                        })
                    }
                );

                const datos = await respuesta.json().catch(() => ({}));

                if (!respuesta.ok) {
                    throw new Error(
                        datos.mensaje || "Correo o contraseña incorrectos."
                    );
                }

                if (!datos.token) {
                    throw new Error("El servidor no devolvió el token de acceso.");
                }

                sessionStorage.setItem("gymfitToken", datos.token);
                sessionStorage.setItem("gymfitNombre", datos.nombre || "");
                sessionStorage.setItem("gymfitCorreo", datos.correo || correo);

                const campoNombre =
                    document.getElementById("reservaNombre");
                const campoCorreo =
                    document.getElementById("reservaCorreo");

                if (campoNombre) campoNombre.value = datos.nombre || "";
                if (campoCorreo) campoCorreo.value = datos.correo || correo;

            document.body.classList.add("authenticated");
            actualizarEstadoSesion();

            showToast("¡Inicio de sesión correcto!");
            formLogin.reset();
            closeModal(modalLogin);

            window.scrollTo(0, 0);

            } catch (error) {
                console.error("Error al iniciar sesión:", error);
                showToast(error.message || "No fue posible conectar con el servidor.");
            }
        });
    }

    // ============================
    // REGISTRO DE USUARIO
    // ============================

    const formRegistro =
        document.getElementById("formRegistro");

    if (formRegistro) {
        formRegistro.addEventListener("submit", async (event) => {
            event.preventDefault();

            if (!formRegistro.checkValidity()) {
                formRegistro.reportValidity();
                return;
            }

            const nombre =
                document.getElementById("registroNombre").value.trim();

            const correo =
                document.getElementById("registroCorreo").value.trim();

            const contrasena =
                document.getElementById("registroPassword").value;

            const idPlan =
                Number(document.getElementById("registroPlan").value);

            const usuario = {
                nombre: nombre,
                correo: correo,
                contrasena: contrasena,
                idPlan: idPlan
            };

            try {
                const response = await fetch(
                    `${API_URL}/api/usuarios`,
                    {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json"
                        },
                        body: JSON.stringify(usuario)
                    }
                );

                const datos = await response.json().catch(() => ({}));

                if (!response.ok) {
                    throw new Error(
                        datos.mensaje || `Error HTTP: ${response.status}`
                    );
                }

                if (!datos.token) {
                    throw new Error("La cuenta se creó, pero el servidor no devolvió el token.");
                }

                sessionStorage.setItem("gymfitToken", datos.token);
                sessionStorage.setItem("gymfitNombre", datos.nombre || nombre);
                sessionStorage.setItem("gymfitCorreo", datos.correo || correo);

                const campoNombre =
                    document.getElementById("reservaNombre");
                const campoCorreo =
                    document.getElementById("reservaCorreo");

                if (campoNombre) campoNombre.value = datos.nombre || nombre;
                if (campoCorreo) campoCorreo.value = datos.correo || correo;

                document.body.classList.add("authenticated");
                actualizarEstadoSesion();

    showToast("Cuenta creada correctamente. Ya has iniciado sesión.");
    formRegistro.reset();
    closeModal(modalLogin);

    window.scrollTo(0, 0);

            } catch (error) {
                console.error("Error al registrar usuario:", error);
                showToast(error.message || "No fue posible crear la cuenta.");
            }
        });
    }

    // ============================
    // CONTACTO
    // ============================

    const formContacto =
        document.getElementById("formContacto");

    if (formContacto) {

        formContacto.addEventListener(
            "submit",
            (event) => {

                event.preventDefault();

                if (!formContacto.checkValidity()) {

                    formContacto.reportValidity();

                    return;

                }

                const nombre =
                    document
                        .getElementById("contactoNombre")
                        .value
                        .trim();

                showToast(
                    `Gracias, ${nombre}. Tu mensaje fue enviado correctamente.`
                );

                formContacto.reset();

            }
        );

    }

    // ============================
    // COMPROBAR CONEXIÓN CON BACKEND
    // ============================

    fetch(`${API_URL}/api`)
        .then((response) => {

            if (!response.ok) {

                throw new Error(
                    `Error HTTP: ${response.status}`
                );

            }

            return response.text();

        })
        .then((mensaje) => {

            console.log(
                "Respuesta del backend:",
                mensaje
            );

        })
        .catch((error) => {

            console.error(
                "No fue posible conectar con el backend:",
                error
            );

        });

    // ============================
   // ============================
// ELEGIR PLAN
// ============================

document
    .querySelectorAll(".elegir-plan")
    .forEach((button) => {

        button.addEventListener("click", () => {

            const plan = button.dataset.plan;
            const token = sessionStorage.getItem("gymfitToken");

            // Si ya inició sesión, no volver a pedir acceso
            if (token) {
                showToast(
                    "Ya tienes una sesión iniciada. Tu plan actual está asociado a tu cuenta."
                );
                return;
            }

            // Relacionar el plan con su ID
            const planes = {
                "Básico": "1",
                "Premium": "2",
                "VIP": "3"
            };

            const registroPlan =
                document.getElementById("registroPlan");

            if (registroPlan && planes[plan]) {
                registroPlan.value = planes[plan];
            }

            // Abrir el formulario para crear una cuenta
            openModal(modalLogin);

            const formRegistro =
                document.getElementById("formRegistro");

            if (formRegistro) {
                setTimeout(() => {
                    formRegistro.scrollIntoView({
                        behavior: "smooth",
                        block: "start"
                    });
                }, 200);
            }

        });

    });
});