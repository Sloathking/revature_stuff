interface UserInterface {
    id : number;
    name : string;
}

type UserType = {
    id : number;
    name : string;
}

const user1 : UserInterface = {id: 12, name: "Tim"};
const user2 : UserType = {id: 14, name: "Tom"};
const user3 : UserInterface = user2;

// console.log(user1);
// console.log(user2);
// console.log(user3);

interface Person {
    name: string;
}

interface Employee extends Person {
    id: number;
}

type PersonT = {
    name: string,
}

type EmployeeT = {
    id: number
} & PersonT;

const emp1 : Employee = {id: 15, name: "Tim"};
const emp2 : EmployeeT = {id: 24, name: "Tom"};

// console.log(emp1);
// console.log(emp2);

// can we extend interface with type?
interface Manager extends PersonT {
    teams: string[];
}

const mang1 : Manager = {name: "Robert", teams: ["Shareholder", "Value", "Maximizers"]};
// console.log(mang1);

// only type can use union
type id = string | number;
const id1 : id = 1234;
const id2 : id = "1234";
// console.log(id1);
// console.log(id2);

// literal union
type Status = "ACTIVE" | "INACTIVE" | "BANNED";
const status1 : Status = "ACTIVE";
// const status2 : Status = "RUNNING";

// tuples
type Point = [x : number, y : number];
const start : Point = [2,7];
// console.log(start);
// console.log(start[0]);
// console.log(start[1]);

type Greeter = (name : string) => string;
const greet : Greeter = (name : string) => {
    return `Welcome, ${name}!`;
}
// console.log(greet("Brett"));

interface Order {
    readonly id : string;
    readonly createdAt : Date;
    status: "PENDING" | "SHIPPED" | "CANCELLED";
    notes?: string;
}

const order1 : Order = {id: "101", createdAt: new Date(), status: "PENDING"};
// console.log(order1);
// order1.id = "12343";
order1.status = "SHIPPED";
// console.log(order1);

interface Settings {
    theme: "LIGHT" | "DARK";
    formSize : number;
}

const set1 : Settings = {theme: "DARK", formSize: 16};
console.log(set1.formSize);
set1.formSize = 12;
console.log(set1.formSize);

function printSettings(settings : Readonly<Settings>) : void {
    // settings.formSize = 12;
}

printSettings(set1);