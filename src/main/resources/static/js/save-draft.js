document.addEventListener("DOMContentLoaded", function() {

    const form = document.querySelector("form");
    if (!form) return;

    const token = document.querySelector("meta[name='_csrf']").content;
    const header = document.querySelector("meta[name='_csrf_header']").content;

    const surveyId = form.dataset.surveyId;

    const radios = document.querySelectorAll("input[type='radio']");

    radios.forEach(radio => {
        radio.addEventListener("change", function() {

            const questionId = this.dataset.questionId;
            const choiceId = this.value;

            fetch(`/surveys/${surveyId}/answers`, {
                method: "POST",
				credentials: "include",  
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded",

                    // ⭐ VERY IMPORTANT
                    [header]: token
                },
                body: new URLSearchParams({
                    questionId: questionId,
                    choiceId: choiceId
                })
            })
                .then(response => {
                    if (!response.ok) {
                        console.error("保存できません");
                    }
                })
                .catch(error => {
                    console.error("Error:", error);
                });

        });
    });

});