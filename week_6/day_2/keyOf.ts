interface Employee{
    id : number
    name : string
    salary : number
    department : string
}

type EmployeeKeys = keyof Employee;
let key1 : EmployeeKeys = "id";
let key2 : EmployeeKeys = "name";
let key3 : EmployeeKeys = "salary";
let key4 : EmployeeKeys = "department";

console.log(`${key1} ${key2} ${key3} ${key4}`);

function displayEmployeeProperty(key : keyof Employee) : void {
    console.log(key);
}

displayEmployeeProperty("name");
// displayEmployeeProperty("email");

