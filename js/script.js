/* =================================================
   GYMFIT - FUNCIONALIDADES DE LA INTERFAZ
   Evidencia: GA6-220501096-AA3-EV03
================================================= */

document.addEventListener("DOMContentLoaded", () => {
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
    menuToggle.addEventListener("click", () => {
        const isOpen = menu.classList.toggle("open");
        menuToggle.setAttribute("aria-expanded", String(isOpen));
        menuToggle.setAttribute("aria-label", isOpen ? "Cerrar menú de navegación" : "Abrir menú de navegación");
    });

    menuLinks.forEach((link) => {
        link.addEventListener("click", () => {
            menu.classList.remove("open");
            menuToggle.setAttribute("aria-expanded", "false");
        });
    });

    // ============================
    // NAVBAR AL HACER SCROLL
    // ============================
    const updateNavbar = () => {
        navbar.classList.toggle("scrolled", window.scrollY > 50);
    };

    window.addEventListener("scroll", updateNavbar, { passive: true });
    updateNavbar();

    // ============================
    // ENLACE ACTIVO SEGÚN SECCIÓN
    // ============================
    const sections = document.querySelectorAll(".section-anchor");

    const observer = new IntersectionObserver((entries) => {
        entries.forEach((entry) => {
            if (!entry.isIntersecting) return;

            menuLinks.forEach((link) => {
                link.classList.toggle("active", link.getAttribute("href") === `#${entry.target.id}`);
            });
        });
    }, { threshold: 0.45 });

    sections.forEach((section) => observer.observe(section));

    // ============================
    // MENSAJES DE CONFIRMACIÓN
    // ============================
    const showToast = (message) => {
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
        lastFocusedElement = document.activeElement;
        modal.classList.add("open");
        modal.setAttribute("aria-hidden", "false");

        const firstField = modal.querySelector("input, select, textarea, button");
        if (firstField) firstField.focus();

        document.body.style.overflow = "hidden";
    };

    const closeModal = (modal) => {
        modal.classList.remove("open");
        modal.setAttribute("aria-hidden", "true");
        document.body.style.overflow = "";

        if (lastFocusedElement) lastFocusedElement.focus();
    };

    const modalReserva = document.getElementById("modalReserva");
    const modalLogin = document.getElementById("modalLogin");

    document.getElementById("btnReserva").addEventListener("click", () => openModal(modalReserva));
    document.getElementById("btnLogin").addEventListener("click", () => openModal(modalLogin));

    document.querySelectorAll(".reservar-clase").forEach((button) => {
        button.addEventListener("click", () => {
            document.getElementById("clase").value = button.dataset.clase;
            openModal(modalReserva);
        });
    });

    document.querySelectorAll("[data-close-modal]").forEach((button) => {
        button.addEventListener("click", () => {
            closeModal(button.closest(".modal"));
        });
    });

    [modalReserva, modalLogin].forEach((modal) => {
        modal.addEventListener("click", (event) => {
            if (event.target === modal) closeModal(modal);
        });
    });

    document.addEventListener("keydown", (event) => {
        if (event.key === "Escape") {
            document.querySelectorAll(".modal.open").forEach(closeModal);
        }
    });

    // ============================
    // RESERVA DE CLASE
    // ============================
    const formReserva = document.getElementById("formReserva");

    formReserva.addEventListener("submit", (event) => {
        event.preventDefault();

        if (!formReserva.checkValidity()) {
            formReserva.reportValidity();
            return;
        }

        const nombre = document.getElementById("reservaNombre").value.trim();
        const clase = document.getElementById("clase").value;

        showToast(`Reserva registrada correctamente para ${nombre}: ${clase}.`);
        formReserva.reset();
        closeModal(modalReserva);
    });

    // ============================
    // INICIO DE SESIÓN (DEMO)
    // ============================
    const formLogin = document.getElementById("formLogin");

    formLogin.addEventListener("submit", (event) => {
        event.preventDefault();

        if (!formLogin.checkValidity()) {
            formLogin.reportValidity();
            return;
        }

        showToast("Inicio de sesión validado correctamente en esta demostración.");
        formLogin.reset();
        closeModal(modalLogin);
    });

    // ============================
    // CONTACTO
    // ============================
    const formContacto = document.getElementById("formContacto");

    formContacto.addEventListener("submit", (event) => {
        event.preventDefault();

        if (!formContacto.checkValidity()) {
            formContacto.reportValidity();
            return;
        }

        const nombre = document.getElementById("contactoNombre").value.trim();
        showToast(`Gracias, ${nombre}. Tu mensaje fue enviado correctamente.`);
        formContacto.reset();
    });

    // ============================
    // SELECCIÓN DE PLAN
    // ============================
    document.querySelectorAll(".elegir-plan").forEach((button) => {
        button.addEventListener("click", () => {
            const plan = button.dataset.plan;
            showToast(`Has seleccionado el plan ${plan}. Próximamente podrás continuar con el proceso de pago.`);
        });
    });
});
