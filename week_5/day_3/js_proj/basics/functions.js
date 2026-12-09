function myFunc(a, b) {
    return a / b;
}

const myFuncVal = myFunc(10, 20);
console.log(`Result of myFunc(10, 20): ${myFuncVal}`)

const square = function (x) {
    return x * x;
}

console.log(`res of square(2): ${square(2)}`);

// convert F to C
function toCelsius(fahrenheit) {
    return (fahrenheit - 32) * 5/9;
}

console.log(`32F = ${toCelsius(32)}C`)
console.log(`220F = ${toCelsius(220)}C`)

const hello = () => {return "Hello"}
console.log(hello())

const hello1 = (val) => { return `Hello ${val}`}
console.log(hello1("weiner"))