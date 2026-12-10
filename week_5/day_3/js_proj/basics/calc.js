function addition(a, b) {
    return a + b;
}

function subtraction(a, b) {
    return a - b;
}

function multiplication(a, b) {
    return a * b;
}

function division(a, b) {
    return a / b;
}

function calculate(a, b, callback) {
    return callback(a, b);
}

console.log(calculate(2, 3, addition))
console.log(calculate(2, 3, subtraction))
console.log(calculate(2, 3, multiplication))
console.log(calculate(2, 3, division))