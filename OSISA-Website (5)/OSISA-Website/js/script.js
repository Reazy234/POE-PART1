document.addEventListener("DOMContentLoaded", () => {
    const enquiryForm = document.getElementById("enquiryForm");
    const contactForm = document.getElementById("contactForm");

    function validateAndSubmit(event) {
        event.preventDefault();
        let isValid = true;

        // Clear existing errors
        document.querySelectorAll(".error-msg").forEach(el => el.remove());
        document.querySelectorAll(".error-border").forEach(el => el.classList.remove("error-border"));

        // Validate Email
        const emailInput = document.getElementById("email") || document.querySelector("input[type='email']");
        if (emailInput) {
            const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailRegex.test(emailInput.value.trim())) {
                showError(emailInput, "Please enter a valid email address.");
                isValid = false;
            }
        }

        // Validate Name or Required Fields
        const nameInput = document.getElementById("fullName") || document.querySelector("input[type='text']");
        if (nameInput && nameInput.value.trim().length < 2) {
            showError(nameInput, "Please enter at least 2 characters.");
            isValid = false;
        }

        if (isValid) {
            simulateAjaxSubmission(event.target);
        }
    }

    function showError(input, message) {
        input.classList.add("error-border");
        const small = document.createElement("small");
        small.className = "error-msg";
        small.style.color = "red";
        small.style.display = "block";
        small.style.marginTop = "5px";
        small.textContent = message;
        input.parentNode.appendChild(small);
    }

    function simulateAjaxSubmission(form) {
        let feedback = document.getElementById("ajaxFeedback");
        if (!feedback) {
            feedback = document.createElement("div");
            feedback.id = "ajaxFeedback";
            feedback.style.marginTop = "15px";
            feedback.style.fontWeight = "bold";
            form.appendChild(feedback);
        }

        feedback.textContent = "Processing submission via AJAX...";
        feedback.style.color = "blue";

        // Simulating asynchronous server response (AJAX)
        setTimeout(() => {
            feedback.textContent = "Success! Your form has been submitted and processed.";
            feedback.style.color = "green";
            form.reset();
        }, 1000);
    }

    if (enquiryForm) enquiryForm.addEventListener("submit", validateAndSubmit);
    if (contactForm) contactForm.addEventListener("submit", validateAndSubmit);
});