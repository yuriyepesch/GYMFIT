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
    // ABRIR RESERVA
    // ============================

    const btnReserva =
        document.getElementById("btnReserva");

    if (btnReserva) {

        btnReserva.addEventListener(
            "click",
            () => openModal(modalReserva)
        );

    }

    // ============================
    // ABRIR LOGIN
    // ============================

    const btnLogin =
        document.getElementById("btnLogin");

    if (btnLogin) {

        btnLogin.addEventListener(
            "click",
            () => openModal(modalLogin)
        );

    }

    // ============================
    // RESERVAR UNA CLASE
    // ============================

    document
        .querySelectorAll(".reservar-clase")
        .forEach((button) => {

            button.addEventListener(
                "click",
                () => {

                    const campoClase =
                        document.getElementById("clase");

                    if (campoClase) {

                        campoClase.value =
                            button.dataset.clase;

                    }

                    openModal(modalReserva);

                }
            );

        });

    // ============================
    // CERRAR MODALES
    // ============================

    document
        .querySelectorAll("[data-close-modal]")
        .forEach((button) => {

            button.addEventListener(
                "click",
                () => {

                    closeModal(
                        button.closest(".modal")
                    );

                }
            );

        });

    [modalReserva, modalLogin]
        .filter(Boolean)
        .forEach((modal) => {

            modal.addEventListener(
                "click",
                (event) => {

                    if (event.target === modal) {
                        closeModal(modal);
                    }

                }
            );

        });

    // ============================
    // CERRAR CON ESC
    // ============================

    document.addEventListener(
        "keydown",
        (event) => {

            if (event.key === "Escape") {

                document
                    .querySelectorAll(".modal.open")
                    .forEach((modal) => {

                        closeModal(modal);

                    });

            }

        }
    );

    // ============================
    // RESERVA DE CLASE
    // ============================

    const formReserva =
    document.getElementById("formReserva");

if (formReserva) {

    formReserva.addEventListener(
        "submit",
        async (event) => {

            event.preventDefault();

            if (!formReserva.checkValidity()) {

                formReserva.reportValidity();

                return;
            }

            const nombre =
                document
                    .getElementById("reservaNombre")
                    .value
                    .trim();

            const correo =
                document
                    .getElementById("reservaCorreo")
                    .value
                    .trim();

            const clase =
                document
                    .getElementById("clase")
                    .value;

            const clases = {
                "CrossFit": 1,
                "Spinning": 2,
                "Yoga": 3
            };

            const idClase = clases[clase];

            try {

                // Buscar usuario por correo
                const respuestaUsuarios =
                    await fetch(
                        `${API_URL}/api/usuarios`
                    );

                if (!respuestaUsuarios.ok) {

                    throw new Error(
                        "No fue posible consultar los usuarios."
                    );
                }

                const usuarios =
                    await respuestaUsuarios.json();

                const usuario =
                    usuarios.find(
                        (u) =>
                            u.correo.toLowerCase() ===
                            correo.toLowerCase()
                    );

                if (!usuario) {

                    showToast(
                        "No encontramos una cuenta con ese correo."
                    );

                    return;
                }

                const reserva = {

                    idUsuario: usuario.idUsuario,

                    idClase: idClase,

                    fechaReserva:
                        new Date()
                            .toISOString()
                            .split("T")[0]
                };

                const response =
                    await fetch(
                        `${API_URL}/api/reservas`,
                        {
                            method: "POST",

                            headers: {
                                "Content-Type":
                                    "application/json"
                            },

                            body:
                                JSON.stringify(reserva)
                        }
                    );

                const mensaje =
                    await response.text();

                if (!response.ok) {

                    throw new Error(
                        mensaje ||
                        `Error HTTP: ${response.status}`
                    );
                }

                console.log(
                    "Respuesta del backend:",
                    mensaje
                );

                showToast(
                    `Reserva registrada correctamente para ${nombre}: ${clase}.`
                );

                formReserva.reset();

                closeModal(modalReserva);

            } catch (error) {

                console.error(
                    "Error al registrar reserva:",
                    error
                );

                showToast(
                    "No fue posible registrar la reserva."
                );
            }
        }
    );
}
    // ============================
    // INICIO DE SESIÓN
    // ============================

    const formLogin =
        document.getElementById("formLogin");

    if (formLogin) {

        formLogin.addEventListener(
            "submit",
            async (event) => {

                event.preventDefault();

                if (!formLogin.checkValidity()) {

                    formLogin.reportValidity();

                    return;

                }

                const correo =
                    document
                        .getElementById("loginCorreo")
                        .value
                        .trim();

                const contrasena =
                    document
                        .getElementById("loginPassword")
                        .value;

                try {

                    const respuesta =
                        await fetch(
                            `${API_URL}/api/login`,
                            {
                                method: "POST",

                                headers: {
                                    "Content-Type":
                                        "application/json"
                                },

                                body: JSON.stringify({
                                    correo: correo,
                                    contrasena: contrasena
                                })
                            }
                        );

                    const mensaje =
                        await respuesta.text();

                    if (!respuesta.ok) {

                        throw new Error(
                            `Error HTTP: ${respuesta.status}`
                        );

                    }

                    if (
                        mensaje ===
                        "Inicio de sesión correcto"
                    ) {

                        showToast(
                            "¡Inicio de sesión correcto!"
                        );

                        formLogin.reset();

                        closeModal(modalLogin);

                    } else {

                        showToast(
                            mensaje
                        );

                    }

                } catch (error) {

                    console.error(
                        "Error al iniciar sesión:",
                        error
                    );

                    showToast(
                        "No fue posible conectar con el servidor."
                    );

                }

            }
        );

    }

    // ============================
    // REGISTRO DE USUARIO
    // ============================

    const formRegistro =
        document.getElementById("formRegistro");

    if (formRegistro) {

        formRegistro.addEventListener(
            "submit",
            async (event) => {

                event.preventDefault();
                console.log("FORMULARIO REGISTRO EJECUTADO");

                if (!formRegistro.checkValidity()) {

                    formRegistro.reportValidity();

                    return;

                }

                const nombre =
                    document
                        .getElementById("registroNombre")
                        .value
                        .trim();

                const correo =
                    document
                        .getElementById("registroCorreo")
                        .value
                        .trim();

                const contrasena =
                    document
                        .getElementById("registroPassword")
                        .value;

                const idPlan =
                    Number(
                        document
                            .getElementById("registroPlan")
                            .value
                    );

                const usuario = {

                    nombre: nombre,

                    correo: correo,

                    contrasena: contrasena,

                    idPlan: idPlan

                };

                try {

                    const response =
                        await fetch(
                            `${API_URL}/api/usuarios`,
                            {
                                method: "POST",

                                headers: {
                                    "Content-Type":
                                        "application/json"
                                },

                                body:
                                    JSON.stringify(usuario)

                            }
                        );

                    const mensaje =
                        await response.text();

                    if (!response.ok) {

                        throw new Error(
                            mensaje ||
                            `Error HTTP: ${response.status}`
                        );

                    }

                    console.log(
                        "Respuesta del backend:",
                        mensaje
                    );

                    showToast(
                        "Cuenta creada correctamente."
                    );

                    formRegistro.reset();

                } catch (error) {

                    console.error(
                        "Error al registrar usuario:",
                        error
                    );

                    showToast(
                        "No fue posible crear la cuenta."
                    );

                }

            }
        );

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
    document
    .querySelectorAll(".elegir-plan")
    .forEach((button) => {

        button.addEventListener(
            "click",
            () => {

                const plan =
                    button.dataset.plan;

                const registroPlan =
                    document.getElementById("registroPlan");

                // Convertir el nombre del plan
                // al ID utilizado por la base de datos
                const planes = {
                    "Básico": "1",
                    "Premium": "2",
                    "VIP": "3"
                };

                if (registroPlan && planes[plan]) {

                    registroPlan.value =
                        planes[plan];

                }

                // Abrir el formulario de inicio de sesión
                // y creación de cuenta
                openModal(modalLogin);

                // Llevar al usuario hasta Crear cuenta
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

            }
        );

    });
    });
