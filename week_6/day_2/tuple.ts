export {};

let person : [string, number] = ["Brett", 35];

const [name, age] = person;

console.log(typeof person);
console.log(person);
console.log(name.toUpperCase(), age * 2 / 3);
// person = [35, "Brett"];

type Point = readonly [x: number, y: number];
let origin : Point = [0,0];
console.log(origin);
// origin[0] = 1;
