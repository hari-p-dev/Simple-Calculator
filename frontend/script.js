function calculate() {
    let a = document.getElementById("num1").value;
    let b = document.getElementById("num2").value;
    let op = document.getElementById("operation").value;

    fetch(`http://localhost:8080/api/calculator/calculate?a=${a}&b=${b}&operation=${op}`)
        .then(res => res.text())
        .then(data => {
            document.getElementById("result").innerText = "Result: " + data;
        })
        .catch(() => {
            document.getElementById("result").innerText = "Error";
        });
}
