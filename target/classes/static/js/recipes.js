const searchInput = document.getElementById("searchInput");
const categoryFilter = document.getElementById("categoryFilter");
const sortBy = document.getElementById("sortBy");
const cards = Array.from(document.querySelectorAll(".recipe-card"));
const recipeList = document.getElementById("recipeList");

function applyFiltersAndSort() {
    const query = searchInput.value.trim().toLowerCase();
    const category = categoryFilter.value.trim().toLowerCase();
    const sortMode = sortBy ? sortBy.value : "title-asc";

    cards.forEach((card) => {
        const title = card.querySelector("h3").textContent.toLowerCase();
        const cardCategory = (card.dataset.category || "").toLowerCase();
        const matchTitle = !query || title.includes(query);
        const matchCategory = !category || cardCategory === category;
        card.style.display = matchTitle && matchCategory ? "block" : "none";
    });

    const sorted = [...cards].sort((a, b) => {
        const titleA = a.querySelector("h3").textContent.toLowerCase();
        const titleB = b.querySelector("h3").textContent.toLowerCase();
        const caloriesA = Number(a.dataset.calories || 0);
        const caloriesB = Number(b.dataset.calories || 0);
        const timeA = Number(a.dataset.time || 0);
        const timeB = Number(b.dataset.time || 0);

        switch (sortMode) {
            case "title-desc":
                return titleB.localeCompare(titleA, "uk");
            case "calories-asc":
                return caloriesA - caloriesB;
            case "calories-desc":
                return caloriesB - caloriesA;
            case "time-asc":
                return timeA - timeB;
            case "time-desc":
                return timeB - timeA;
            case "title-asc":
            default:
                return titleA.localeCompare(titleB, "uk");
        }
    });

    sorted.forEach((card) => recipeList.appendChild(card));
}

if (searchInput && categoryFilter && recipeList) {
    searchInput.addEventListener("input", applyFiltersAndSort);
    categoryFilter.addEventListener("change", applyFiltersAndSort);
    if (sortBy) {
        sortBy.addEventListener("change", applyFiltersAndSort);
    }
    applyFiltersAndSort();
}
