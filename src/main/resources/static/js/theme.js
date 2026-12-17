(function () {
    const STORAGE_KEY = 'home-hub-theme';
    const saved = localStorage.getItem(STORAGE_KEY) || 'dark';
    document.documentElement.setAttribute('data-theme', saved);

    function updateButtonLabel(theme) {
        document.querySelectorAll('[data-theme-toggle]').forEach(btn => {
            btn.textContent = theme === 'dark' ? 'Light Mode' : 'Dark Mode';
            btn.setAttribute('aria-label', theme === 'dark' ? 'Switch to light mode' : 'Switch to dark mode');
        });
    }

    window.addEventListener('DOMContentLoaded', function () {
        updateButtonLabel(document.documentElement.getAttribute('data-theme') || 'dark');
        document.querySelectorAll('[data-theme-toggle]').forEach(btn => {
            btn.addEventListener('click', function () {
                const current = document.documentElement.getAttribute('data-theme') || 'dark';
                const next = current === 'dark' ? 'light' : 'dark';
                document.documentElement.setAttribute('data-theme', next);
                localStorage.setItem(STORAGE_KEY, next);
                updateButtonLabel(next);
            });
        });
    });
})();