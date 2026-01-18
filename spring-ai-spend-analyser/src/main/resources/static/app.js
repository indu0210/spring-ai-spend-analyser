function analyse() {
    const text = document.getElementById("expenseInput").value;

    fetch("/expenses/analyse", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ text })
    })
    .then(res => res.json())
    .then(data => {
        document.getElementById("result").innerText =
            JSON.stringify(data, null, 2);
    })
    .catch(err => {
        alert("Error analyzing expense");
        console.error(err);
    });
}
