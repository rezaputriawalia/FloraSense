// FloraSense Care Guide Interactive Checklist (persisted per plant ID in browser localStorage)
document.addEventListener("DOMContentLoaded", function () {
    const panel = document.getElementById("careChecklistPanel");
    if (!panel) return;

    const plantId = panel.getAttribute("data-plant-id") || "default";
    const storageKey = "florasense_care_tasks_" + plantId;
    const checkboxes = panel.querySelectorAll(".care-task-cb");
    const badge = document.getElementById("checklistProgressBadge");
    const progressBar = document.getElementById("checklistProgressBar");
    const resetBtn = document.getElementById("btnResetChecklist");

    function loadSavedTasks() {
        let saved = {};
        try {
            const raw = localStorage.getItem(storageKey);
            if (raw) {
                saved = JSON.parse(raw);
            }
        } catch (e) {
            saved = {};
        }

        checkboxes.forEach(function (cb) {
            const key = cb.getAttribute("data-task-key");
            cb.checked = Boolean(saved[key]);
        });
        updateProgressUI();
    }

    function saveTasks() {
        const state = {};
        checkboxes.forEach(function (cb) {
            const key = cb.getAttribute("data-task-key");
            state[key] = cb.checked;
        });
        try {
            localStorage.setItem(storageKey, JSON.stringify(state));
        } catch (e) {}
        updateProgressUI();
    }

    function updateProgressUI() {
        const total = checkboxes.length;
        let done = 0;
        checkboxes.forEach(function (cb) {
            if (cb.checked) done++;
        });
        const pct = total > 0 ? Math.round((done / total) * 100) : 0;
        if (badge) {
            badge.textContent = done + "/" + total + " Selesai (" + pct + "%)";
        }
        if (progressBar) {
            progressBar.style.width = pct + "%";
        }
    }

    checkboxes.forEach(function (cb) {
        cb.addEventListener("change", saveTasks);
    });

    if (resetBtn) {
        resetBtn.addEventListener("click", function () {
            checkboxes.forEach(function (cb) {
                cb.checked = false;
            });
            try {
                localStorage.removeItem(storageKey);
            } catch (e) {}
            updateProgressUI();
        });
    }

    loadSavedTasks();
});
