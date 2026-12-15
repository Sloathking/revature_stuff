// retrieve return type of a function
function getEmployeeName() : string {
    return "Test Name";
}

type EmployeeName = ReturnType<typeof getEmployeeName>;

let name1 : EmployeeName = "tester";
// console.log(name1);
// console.log(typeof name1);

function getSalary() : number {
    return 1200;
}

type Salary = ReturnType<typeof getSalary>;
let sal1 : Salary = 1200;
console.log(sal1);
console.log(typeof sal1);