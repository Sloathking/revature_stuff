// type guard runtime check that TS understands

// === - type guard
function formatValue(value : string | number) {
    if (typeof value === "string") return value.toUpperCase(); 
    else if (typeof value === "number") return value.toFixed(2);
}

// console.log(`formatValue("asdasd"): ${formatValue("asdasd")}`);
// console.log(`formatValue(42.069): ${formatValue(42.069)}`);

function describeError(err : unknown) : string {
    if (err instanceof TypeError) return `TypeError: ${err.message}`;
    if (err instanceof Error) return `Error: ${err.message}`;
    return "IDK";
}

// console.log(`describeError(new TypeError("Wrong Type")): ${describeError(new TypeError("Wrong Type"))}`);
// console.log(`describeError(new Error("Ya Goofed")): ${describeError(new Error("Ya Goofed"))}`);
// console.log(`describeError("test"): ${describeError("test")}`);

function formatDate(input : Date | string) : string {
    if (input instanceof Date) return input.toDateString();
    else return input;
}

// console.log(`formatDate(new Date()): ${formatDate(new Date())}`);
// console.log(`formatDate("2026-12-16"): ${formatDate("2026-12-16")}`);

type Fish = {name : string, swim : () => string};
type Bird = {name : string, fly : () => string};

function move(animal : Fish | Bird) : string {
    // 'in' type guard that checks for properties of an object
    if ("swim" in animal) return animal.swim();
    if ("fly" in animal) return animal.fly();
    return "N/A";
}

// console.log(move({
//     name: "Trout",
//     swim: () => {
//         return "Swimming"
//     }
// }));

// console.log(move({
//     name: "Bald Eagle",
//     fly: () => {
//         return "Flying";
//     }
// }));


// check truthy / falsey
function greet(name : string | undefined) : string {
    if (name) return `Hello, ${name}!`;
    else return `Hello, Guest!`;
}

// console.log(greet("Brett"));
// console.log(greet(""));
// console.log(greet(undefined));
// console.log(greet(null));

function showCount(count : number | undefined) : string {
    if (count) return `${count}`;
    else return "No count";
}
// console.log(`showCount(5): ${showCount(5)}`);
// console.log(`showCount(undefined): ${showCount(undefined)}`);

// Array.isArray
function toList(input : string | string[]) : string[] {
    if (Array.isArray(input)) return input;
    else return [input];
}
console.log(toList("test"));
console.log(toList(["test", "retest", "bash head"]));