let username : String = "Blarg";
let age : number = 20;
console.log(`Username: ${username} | Age: ${age}`)

let flag : boolean = true;
console.log(`Flag: ${flag}`)

function add(a : number, b  : number) {
    return a + b;
}
console.log(`add(2, 3): ${add(2,3)}`)

let data : any = 100;
console.log(`Data: ${data}`);

let value : unknown = "Welcome to TypeScript";
console.log(`value: ${value}`)
value = 100;
if (typeof value === "string") {
    console.log(value.toUpperCase())
}
else {
    console.log("Not a string");
}

function display() : void {
    console.log("void function");
}

display();

let uName : string | null = "Steve";
console.log(`uName: ${uName}`);
uName = null;
console.log(`uName: ${uName}`);

let newAge : number | undefined;
console.log(`newAge: ${newAge}`);
newAge = 120;
console.log(`newAge: ${newAge}`);

function throwError() : never {
    throw new Error("Test Error");
}

// throwError();

function displayAgain(input : number | string) {
    console.log(`Input Provided: ${input}`);
}

displayAgain(1);
displayAgain("1");
// displayAgain(true);