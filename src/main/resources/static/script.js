const algorithm = document.getElementById("algorithm");
const message = document.getElementById("message");
const key = document.getElementById("key");

const encryptBtn = document.getElementById("encryptBtn");
const decryptBtn = document.getElementById("decryptBtn");
const clearBtn = document.getElementById("clearBtn");
const copyBtn = document.getElementById("copyBtn");

const resultText = document.getElementById("resultText");
const resultPlaceholder = document.getElementById("resultPlaceholder");
const feedback = document.getElementById("feedback");

const charCount = document.getElementById("charCount");
const algorithmDescription = document.getElementById("algorithmDescription");
const keyHint = document.getElementById("keyHint");


// Algorithm information
const algorithmInfo = {

    "caesar": {
        description: "A substitution technique that shifts each letter by a fixed numerical value.",
        hint: "Enter a numerical key, for example 3."
    },

    "xor": {
        description: "Transforms message bytes through the bitwise Exclusive OR operation.",
        hint: "Enter a text-based key, for example KEY."
    },

    "vigenere": {
        description: "A polyalphabetic substitution technique based on a repeating keyword.",
        hint: "Enter English letters only, for example KEY."
    },

    "rail-fence": {
        description: "Rearranges message characters using a zigzag transposition pattern.",
        hint: "Enter the number of rails, for example 3."
    },

    "double-columnar": {
        description: "Performs two consecutive columnar transposition operations using separate keywords.",
        hint: "Enter two keywords separated by a comma, for example ZEBRA,TIGER."
    }
};


// Update information when algorithm changes
algorithm.addEventListener("change", () => {

    const selected = algorithm.value;

    algorithmDescription.textContent =
        algorithmInfo[selected].description;

    keyHint.textContent =
        algorithmInfo[selected].hint;

    clearResult();
});


// Character counter
message.addEventListener("input", () => {

    charCount.textContent =
        `${message.value.length} characters`;

});


// Clear previous result
function clearResult() {

    resultText.textContent = "";

    resultPlaceholder.style.display = "block";

    feedback.textContent = "";

    copyBtn.disabled = true;
}


// Show result
function showResult(result, operation) {

    resultPlaceholder.style.display = "none";

    resultText.textContent = result;

    feedback.textContent =
        `${operation} completed successfully.`;

    copyBtn.disabled = false;
}


// Communicate with Spring Boot backend
async function processCipher(operation) {

    const selectedAlgorithm = algorithm.value;
    const enteredMessage = message.value;
    const enteredKey = key.value;

    clearResult();

    if (!enteredMessage.trim()) {

        feedback.textContent = "Please enter a message.";

        return;
    }

    if (!enteredKey.trim()) {

        feedback.textContent = "Please provide an encryption key.";

        return;
    }

    const button =
        operation === "encrypt" ? encryptBtn : decryptBtn;

    const originalText = button.innerHTML;

    button.disabled = true;
    button.textContent = "Processing...";

    try {

        const response = await fetch(
            `/api/cipher/${operation}`,
            {
                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({

                    algorithm: selectedAlgorithm,

                    text: enteredMessage,

                    key: enteredKey

                })
            }
        );

        const data = await response.json();

        if (!response.ok) {

            throw new Error(data.error || "Unable to process the request.");

        }

        showResult(
            data.result,
            operation === "encrypt" ? "Encryption" : "Decryption"
        );

    } catch (error) {

        feedback.textContent = error.message;

    } finally {

        button.disabled = false;
        button.innerHTML = originalText;

    }

}


// Encrypt button
encryptBtn.addEventListener("click", () => {

    processCipher("encrypt");

});


// Decrypt button
decryptBtn.addEventListener("click", () => {

    processCipher("decrypt");

});


// Clear button
clearBtn.addEventListener("click", () => {

    message.value = "";
    key.value = "";

    charCount.textContent = "0 characters";

    clearResult();

});


// Copy result
copyBtn.addEventListener("click", async () => {

    const result = resultText.textContent;

    try {

        await navigator.clipboard.writeText(result);

        feedback.textContent = "Result copied successfully.";

    } catch (error) {

        feedback.textContent = "Unable to copy the result.";

    }

});