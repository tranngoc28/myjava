document.addEventListener("DOMContentLoaded", function () {

		let currentIndex = 0;
		const categories = document.querySelectorAll(".category-box");
		let categoryUnlocked = Array(categories.length).fill(false);

		/* input チェックして、一以上なら　Unlock category */
		function isCategoryPartiallyAnswered(category) {

		    const inputs = category.querySelectorAll("input");

		    for (let input of inputs) {
		        if (input.checked) return true;
		    }

		    return false;
		}

		/* answered ALL questions　、「次へ」表示するため */
		function isCategoryFullyAnswered(category) {

		    const questionGroups = new Map();
		    const inputs = category.querySelectorAll("input");

		    inputs.forEach(input => {

		        if (!questionGroups.has(input.name)) {
		            questionGroups.set(input.name, false);
		        }

		        if (input.checked) {
		            questionGroups.set(input.name, true);
		        }
		    });

		    return Array.from(questionGroups.values())
		        .every(v => v === true);
		}

		/* Update　カテゴリーボタン*/
		function updateUnlockStatus(index) {

		    if (isCategoryPartiallyAnswered(categories[index])) {
		        categoryUnlocked[index] = true;
		    }

		    renderCategoryNav();
		}

		/*カテゴリーボタン*/
		function renderCategoryNav() {

		    const nav = document.getElementById("categoryNav");
		    nav.innerHTML = "";

		    categories.forEach((_, index) => {

		        const btn = document.createElement("button");

				const title = categories[index].querySelector("h3").innerText;
				btn.innerText = title;
		        btn.type = "button";
		        btn.disabled = !categoryUnlocked[index];

		        btn.onclick = function () {

		            if (!categoryUnlocked[index]) return;

		            currentIndex = index;
		            showCategory(currentIndex);
		        };

		        nav.appendChild(btn);
		    });
		}

	
		function showCategory(index) {

		    categories.forEach((c, i) => {
		        c.style.display = (i === index) ? "block" : "none";
		    });

		    updateNextButton();
		}

		
		function updateNextButton() {

		    const nextBtn = document.getElementById("nextBtn");
		    const submitBtn = document.getElementById("submitBtn");

		    if (isCategoryFullyAnswered(categories[currentIndex])) {

		        if (currentIndex === categories.length - 1) {
		            nextBtn.style.display = "none";
		            submitBtn.style.display = "inline";
		        } else {
		            nextBtn.style.display = "inline";
		            submitBtn.style.display = "none";
		        }

		    } else {

		        nextBtn.style.display = "none";
		        submitBtn.style.display = "none";
		    }
		}

	
		document.querySelectorAll("input").forEach(input => {

		    input.addEventListener("change", function () {

		        updateUnlockStatus(currentIndex);
		        updateNextButton();
		    });
		});

	
		document.getElementById("nextBtn").onclick = function () {

		    if (!isCategoryFullyAnswered(categories[currentIndex])) {
		        alert("全ての質問に回答してください");
		        return;
		    }

		    categoryUnlocked[currentIndex] = true;

		    currentIndex++;
		    showCategory(currentIndex);
		};

		
		categories.forEach((category, index) => {

		    if (isCategoryPartiallyAnswered(category)) {
		        categoryUnlocked[index] = true;
		    }
		});

		renderCategoryNav();
		showCategory(0);

	});