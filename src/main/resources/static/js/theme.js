(function () {
    const STORAGE_KEY = "homehub_theme";
    const root = document.documentElement;

    function applyTheme(theme) {
        const next = theme === "light" ? "light" : "dark";
        root.setAttribute("data-theme", next);
        try {
            localStorage.setItem(STORAGE_KEY, next);
        } catch (_) {
            // Ignore storage restrictions in private browsing
        }
        const btn = document.getElementById("themeToggleBtn");
        if (btn) {
            const isDark = next === "dark";
            btn.setAttribute("aria-pressed", String(!isDark));
            btn.textContent = isDark ? "Light mode" : "Dark mode";
        }
    }

    document.addEventListener("DOMContentLoaded", function () {
        let saved = "dark";
        try {
            saved = localStorage.getItem(STORAGE_KEY) || "dark";
        } catch (_) {
            saved = "dark";
        }
        applyTheme(saved);

        const btn = document.getElementById("themeToggleBtn");
        if (btn) {
            btn.addEventListener("click", function () {
                const current = root.getAttribute("data-theme") || "dark";
                applyTheme(current === "dark" ? "light" : "dark");
            });
        }
    });
})();