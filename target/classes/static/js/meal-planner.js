const plannerSelect = document.getElementById("plannerRecipe");
const addBtn = document.getElementById("addRecipeBtn");
const planList = document.getElementById("planList");
const totalCalories = document.getElementById("totalCalories");
const totalMinutes = document.getElementById("totalMinutes");
const clearPlanBtn = document.getElementById("clearPlanBtn");

let caloriesSum = 0;
let minutesSum = 0;

function renderTotal() {
    totalCalories.textContent = String(caloriesSum);
    totalMinutes.textContent = String(minutesSum);
}

function removeItem(li, calories, minutes) {
    caloriesSum -= calories;
    minutesSum -= minutes;
    li.remove();
    renderTotal();
}

if (plannerSelect && addBtn && planList && totalCalories && totalMinutes && clearPlanBtn) {
    addBtn.addEventListener("click", () => {
        const selectedOption = plannerSelect.options[plannerSelect.selectedIndex];
        if (!selectedOption || !selectedOption.value) {
            return;
        }

        const recipeName = selectedOption.value;
        const calories = Number(selectedOption.dataset.calories || 0);
        const minutes = Number(selectedOption.dataset.time || 0);
        caloriesSum += calories;
        minutesSum += minutes;

        const li = document.createElement("li");
        li.className = "planner-item";
        li.textContent = `${recipeName} (${calories} ккал, ${minutes} хв) `;

        const removeButton = document.createElement("button");
        removeButton.type = "button";
        removeButton.textContent = "Видалити";
        removeButton.className = "planner-remove-btn";
        removeButton.addEventListener("click", () => removeItem(li, calories, minutes));

        li.appendChild(removeButton);
        planList.appendChild(li);
        renderTotal();
    });

    clearPlanBtn.addEventListener("click", () => {
        planList.innerHTML = "";
        caloriesSum = 0;
        minutesSum = 0;
        renderTotal();
    });
}
