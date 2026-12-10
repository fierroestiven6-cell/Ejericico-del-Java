const state = { aprendices: [], programas: [], searchTimer: null };

const elements = {
    loading: document.getElementById("loading"),
    alert: document.getElementById("alert"),
    sidebar: document.getElementById("sidebar"),
    pageTitle: document.getElementById("pageTitle")
};

function showLoading(visible) { elements.loading.hidden = !visible; }
function showAlert(message, isError = false) {
    elements.alert.textContent = message;
    elements.alert.className = `alert${isError ? " error" : ""}`;
    elements.alert.hidden = false;
    window.setTimeout(() => { elements.alert.hidden = true; }, 5000);
}

function escapeHtml(value) {
    return String(value ?? "").replace(/[&<>"']/g, char =>
        ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#039;" }[char]));
}

async function loadData() {
    showLoading(true);
    try {
        [state.aprendices, state.programas] = await Promise.all([
            api.aprendices.list(),
            api.programas.list()
        ]);
        renderDashboard();
        renderAprendices(state.aprendices);
        renderProgramas(state.programas);
    } catch (error) {
        showAlert(error.message, true);
    } finally {
        showLoading(false);
    }
}

function renderDashboard() {
    document.getElementById("statAprendices").textContent = state.aprendices.length;
    document.getElementById("statAprendicesActivos").textContent =
        state.aprendices.filter(item => item.estado?.toLowerCase() === "activo").length;
    document.getElementById("statProgramas").textContent = state.programas.length;
    document.getElementById("statProgramasActivos").textContent =
        state.programas.filter(item => item.estado?.toLowerCase() === "activo").length;
}

function renderAprendices(items) {
    const body = document.getElementById("aprendicesTableBody");
    document.getElementById("aprendicesEmpty").hidden = items.length !== 0;
    body.innerHTML = items.map(item => `
        <tr>
            <td>${escapeHtml(item.documento)}</td>
            <td>${escapeHtml(item.nombres)}</td>
            <td>${escapeHtml(item.apellidos)}</td>
            <td>${escapeHtml(item.correo)}</td>
            <td>${escapeHtml(item.ciudad || "—")}</td>
            <td><span class="status-badge ${escapeHtml(item.estado)}">${escapeHtml(item.estado)}</span></td>
            <td><div class="row-actions">
                <button class="icon-action" data-edit-aprendiz="${item.id}">Editar</button>
                <button class="icon-action danger" data-delete-aprendiz="${item.id}">Eliminar</button>
            </div></td>
        </tr>`).join("");
}

function renderProgramas(items) {
    const body = document.getElementById("programasTableBody");
    document.getElementById("programasEmpty").hidden = items.length !== 0;
    body.innerHTML = items.map(item => `
        <tr>
            <td>${escapeHtml(item.codigo)}</td>
            <td>${escapeHtml(item.nombre)}</td>
            <td>${escapeHtml(item.nivel)}</td>
            <td>${escapeHtml(item.duracion)} meses</td>
            <td><span class="status-badge ${escapeHtml(item.estado)}">${escapeHtml(item.estado)}</span></td>
            <td><div class="row-actions">
                <button class="icon-action" data-edit-programa="${item.id}">Editar</button>
                <button class="icon-action danger" data-delete-programa="${item.id}">Eliminar</button>
            </div></td>
        </tr>`).join("");
}

function showView(viewName) {
    document.querySelectorAll(".view").forEach(view => view.hidden = true);
    document.getElementById(`${viewName}View`).hidden = false;
    document.querySelectorAll(".nav-link").forEach(link =>
        link.classList.toggle("active", link.dataset.view === viewName));
    const titles = { dashboard: "Panel principal", aprendices: "Gestión de aprendices", programas: "Gestión de programas" };
    elements.pageTitle.textContent = titles[viewName];
    elements.sidebar.classList.remove("open");
}

document.querySelectorAll("[data-view]").forEach(button =>
    button.addEventListener("click", () => showView(button.dataset.view)));
document.querySelectorAll("[data-go]").forEach(button =>
    button.addEventListener("click", () => showView(button.dataset.go)));
document.getElementById("menuButton").addEventListener("click", () =>
    elements.sidebar.classList.toggle("open"));

const aprendizDialog = document.getElementById("aprendizDialog");
const programaDialog = document.getElementById("programaDialog");
document.querySelectorAll("[data-close]").forEach(button =>
    button.addEventListener("click", () => document.getElementById(button.dataset.close).close()));

const phoneExamples = {
    "57": "3001234567",
    "1": "2025550123",
    "52": "5512345678",
    "34": "612345678",
    "54": "1123456789",
    "55": "11912345678",
    "56": "912345678",
    "51": "912345678",
    "593": "991234567",
    "58": "4121234567"
};

function normalizePhoneDigits(value) {
    return String(value || "").replace(/\D/g, "");
}

function updatePhoneCountryHelp() {
    const country = document.getElementById("telefonoPais");
    const help = document.getElementById("telefonoAyuda");
    const code = country.value;
    country.parentElement.querySelector("#telefono").placeholder = phoneExamples[code] || "";
    help.textContent = `Formato internacional: +${code}${phoneExamples[code] || ""}`;
}

function splitExistingPhone(value) {
    const original = String(value || "").trim();
    if (!original) return { country: "57", national: "" };
    if (original.startsWith("+")) {
        const digits = normalizePhoneDigits(original);
        const countrySelect = document.getElementById("telefonoPais");
        const codes = Array.from(countrySelect.options).map(option => option.value)
            .sort((a, b) => b.length - a.length);
        const code = codes.find(candidate => digits.startsWith(candidate));
        if (code) return { country: code, national: digits.slice(code.length) };
    }
    return { country: "57", national: normalizePhoneDigits(original) };
}

function validatePhoneForCountry(countryCode, nationalNumber) {
    if (!nationalNumber) return true;
    const option = Array.from(document.getElementById("telefonoPais").options)
        .find(item => item.value === countryCode);
    return option ? new RegExp(option.dataset.pattern).test(nationalNumber) : false;
}

document.getElementById("telefonoPais").addEventListener("change", updatePhoneCountryHelp);
updatePhoneCountryHelp();

function openAprendizDialog(aprendiz = null) {
    document.getElementById("aprendizForm").reset();
    document.getElementById("telefonoPais").value = "57";
    updatePhoneCountryHelp();
    document.getElementById("aprendizId").value = aprendiz?.id || "";
    document.getElementById("aprendizDialogTitle").textContent =
        aprendiz ? "Editar aprendiz" : "Nuevo aprendiz";
    if (aprendiz) {
        document.getElementById("documento").value = aprendiz.documento || "";
        document.getElementById("nombres").value = aprendiz.nombres || "";
        document.getElementById("apellidos").value = aprendiz.apellidos || "";
        document.getElementById("correo").value = aprendiz.correo || "";
        const phone = splitExistingPhone(aprendiz.telefono);
        document.getElementById("telefonoPais").value = phone.country;
        document.getElementById("telefono").value = phone.national;
        updatePhoneCountryHelp();
        document.getElementById("fechaNacimiento").value = aprendiz.fechaNacimiento || "";
        document.getElementById("ciudad").value = aprendiz.ciudad || "";
        document.getElementById("estado").value = aprendiz.estado || "activo";
    }
    aprendizDialog.showModal();
}

document.getElementById("newAprendizButton").addEventListener("click", () => openAprendizDialog());
document.getElementById("aprendizForm").addEventListener("submit", async event => {
    event.preventDefault();
    const id = document.getElementById("aprendizId").value;
    const countryCode = document.getElementById("telefonoPais").value;
    const phoneDigits = normalizePhoneDigits(document.getElementById("telefono").value);
    if (phoneDigits && !validatePhoneForCountry(countryCode, phoneDigits)) {
        showAlert("El número telefónico no corresponde al formato del país seleccionado.", true);
        document.getElementById("telefono").focus();
        return;
    }
    const phoneE164 = phoneDigits ? `+${countryCode}${phoneDigits}` : "";
    const data = {
        documento: document.getElementById("documento").value.trim(),
        nombres: document.getElementById("nombres").value.trim(),
        apellidos: document.getElementById("apellidos").value.trim(),
        correo: document.getElementById("correo").value.trim(),
        telefono: phoneE164,
        fechaNacimiento: document.getElementById("fechaNacimiento").value || null,
        ciudad: document.getElementById("ciudad").value.trim(),
        estado: document.getElementById("estado").value
    };
    try {
        showLoading(true);
        id ? await api.aprendices.update(id, data) : await api.aprendices.create(data);
        aprendizDialog.close();
        showAlert(id ? "Aprendiz actualizado correctamente." : "Aprendiz registrado correctamente.");
        await loadData();
    } catch (error) {
        showAlert(error.message, true);
    } finally {
        showLoading(false);
    }
});

async function searchAprendices() {
    const texto = document.getElementById("apSearch").value.trim();
    try {
        showLoading(true);
        renderAprendices(texto ? await api.aprendices.search(texto) : await api.aprendices.list());
    } catch (error) {
        showAlert(error.message, true);
    } finally {
        showLoading(false);
    }
}
document.getElementById("apSearch").addEventListener("input", () => {
    clearTimeout(state.searchTimer);
    state.searchTimer = setTimeout(searchAprendices, 300);
});
document.getElementById("clearAprendizSearch").addEventListener("click", async () => {
    document.getElementById("apSearch").value = "";
    await searchAprendices();
});

function openProgramaDialog(programa = null) {
    document.getElementById("programaForm").reset();
    document.getElementById("programaId").value = programa?.id || "";
    document.getElementById("programaDialogTitle").textContent =
        programa ? "Editar programa" : "Nuevo programa";
    if (programa) {
        document.getElementById("codigo").value = programa.codigo || "";
        document.getElementById("nombrePrograma").value = programa.nombre || "";
        document.getElementById("nivel").value = programa.nivel || "Técnico";
        document.getElementById("duracion").value = programa.duracion || 1;
        document.getElementById("estadoPrograma").value = programa.estado || "activo";
    }
    programaDialog.showModal();
}

document.getElementById("newProgramaButton").addEventListener("click", () => openProgramaDialog());
document.getElementById("programaForm").addEventListener("submit", async event => {
    event.preventDefault();
    const id = document.getElementById("programaId").value;
    const data = {
        nombre: document.getElementById("nombrePrograma").value.trim(),
        codigo: document.getElementById("codigo").value.trim(),
        nivel: document.getElementById("nivel").value,
        duracion: Number(document.getElementById("duracion").value),
        estado: document.getElementById("estadoPrograma").value
    };
    try {
        showLoading(true);
        id ? await api.programas.update(id, data) : await api.programas.create(data);
        programaDialog.close();
        showAlert(id ? "Programa actualizado correctamente." : "Programa registrado correctamente.");
        await loadData();
    } catch (error) {
        showAlert(error.message, true);
    } finally {
        showLoading(false);
    }
});

document.addEventListener("click", async event => {
    const editAprendiz = event.target.closest("[data-edit-aprendiz]");
    if (editAprendiz) {
        const item = state.aprendices.find(aprendiz =>
            aprendiz.id === Number(editAprendiz.dataset.editAprendiz));
        if (item) openAprendizDialog(item);
        return;
    }

    const deleteAprendiz = event.target.closest("[data-delete-aprendiz]");
    if (deleteAprendiz) {
        const id = Number(deleteAprendiz.dataset.deleteAprendiz);
        if (window.confirm("¿Desea eliminar este aprendiz? Esta acción no se puede deshacer.")) {
            try {
                showLoading(true);
                await api.aprendices.delete(id);
                showAlert("Aprendiz eliminado correctamente.");
                await loadData();
            } catch (error) {
                showAlert(error.message, true);
            } finally {
                showLoading(false);
            }
        }
        return;
    }

    const editPrograma = event.target.closest("[data-edit-programa]");
    if (editPrograma) {
        const item = state.programas.find(programa =>
            programa.id === Number(editPrograma.dataset.editPrograma));
        if (item) openProgramaDialog(item);
        return;
    }

    const deletePrograma = event.target.closest("[data-delete-programa]");
    if (deletePrograma) {
        const id = Number(deletePrograma.dataset.deletePrograma);
        if (window.confirm("¿Desea eliminar este programa? Esta acción no se puede deshacer.")) {
            try {
                showLoading(true);
                await api.programas.delete(id);
                showAlert("Programa eliminado correctamente.");
                await loadData();
            } catch (error) {
                showAlert(error.message, true);
            } finally {
                showLoading(false);
            }
        }
    }
});

loadData();
