const API_CONFIG = {
    baseUrl: window.location.origin
};

const api = {
    async request(path, options = {}) {
        const response = await fetch(`${API_CONFIG.baseUrl}${path}`, {
            headers: { "Content-Type": "application/json", ...(options.headers || {}) },
            ...options
        });
        if (!response.ok) {
            let detail = `Error HTTP ${response.status}`;
            try {
                const body = await response.json();
                detail = body.message || detail;
                if (body.validationErrors) {
                    detail = Object.entries(body.validationErrors)
                        .map(([field, message]) => `${field}: ${message}`)
                        .join(" | ");
                }
            } catch (_) {}
            throw new Error(detail);
        }
        if (response.status === 204) return null;
        return response.json();
    },
    aprendices: {
        list: () => api.request("/api/aprendices"),
        get: id => api.request(`/api/aprendices/${id}`),
        search: texto => api.request(`/api/aprendices/buscar?texto=${encodeURIComponent(texto)}`),
        create: data => api.request("/api/aprendices", { method: "POST", body: JSON.stringify(data) }),
        update: (id, data) => api.request(`/api/aprendices/${id}`, { method: "PUT", body: JSON.stringify(data) }),
        delete: id => api.request(`/api/aprendices/${id}`, { method: "DELETE" })
    },
    programas: {
        list: () => api.request("/api/programas"),
        get: id => api.request(`/api/programas/${id}`),
        create: data => api.request("/api/programas", { method: "POST", body: JSON.stringify(data) }),
        update: (id, data) => api.request(`/api/programas/${id}`, { method: "PUT", body: JSON.stringify(data) }),
        delete: id => api.request(`/api/programas/${id}`, { method: "DELETE" })
    }
};
