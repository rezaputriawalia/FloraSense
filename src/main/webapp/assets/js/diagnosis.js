// FloraSense Diagnosis Page Helpers
function clearSymptomCheckboxes() {
    const checkboxes = document.querySelectorAll(".symptom-cb");
    checkboxes.forEach(function (cb) {
        cb.checked = false;
    });
    const notesInput = document.getElementById("notesInput");
    if (notesInput) {
        notesInput.value = "";
    }
}

document.addEventListener("DOMContentLoaded", function () {
    const plantSelect = document.getElementById("diagPlantSelect");
    if (plantSelect) {
        plantSelect.addEventListener("change", function () {
            // When user changes plant and no symptoms are checked yet, reload plant context cleanly
            const checkedCount = document.querySelectorAll(".symptom-cb:checked").length;
            if (checkedCount === 0) {
                window.location.href = "?plant=" + encodeURIComponent(plantSelect.value);
            }
        });
    }
});
