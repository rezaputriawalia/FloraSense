// FloraSense Explore Catalog Interactivity (Category Selection & Grid/List View Toggle)
function selectCategory(categoryValue) {
    const categoryInput = document.getElementById("categoryInput");
    const filterForm = document.getElementById("filterForm");
    if (categoryInput && filterForm) {
        categoryInput.value = categoryValue;
        filterForm.submit();
    }
}

function setCatalogView(mode) {
    const container = document.getElementById("catalogContainer");
    const btnGrid = document.getElementById("btnGridView");
    const btnList = document.getElementById("btnListView");
    if (!container) return;

    if (mode === "list") {
        container.classList.add("list-view-mode");
        if (btnList) {
            btnList.classList.remove("text-forest/70");
            btnList.classList.add("bg-forest", "text-beige");
        }
        if (btnGrid) {
            btnGrid.classList.remove("bg-forest", "text-beige");
            btnGrid.classList.add("text-forest/70");
        }
    } else {
        container.classList.remove("list-view-mode");
        if (btnGrid) {
            btnGrid.classList.remove("text-forest/70");
            btnGrid.classList.add("bg-forest", "text-beige");
        }
        if (btnList) {
            btnList.classList.remove("bg-forest", "text-beige");
            btnList.classList.add("text-forest/70");
        }
    }
    try {
        localStorage.setItem("florasense_catalog_view", mode);
    } catch (e) {}
}

document.addEventListener("DOMContentLoaded", function () {
    try {
        const savedView = localStorage.getItem("florasense_catalog_view");
        if (savedView === "list") {
            setCatalogView("list");
        }
    } catch (e) {}
});
