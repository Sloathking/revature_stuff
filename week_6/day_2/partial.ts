interface Employee{
    id : number
    name : string
    salary : number
    department : string
}

const emp1 : Employee = {id: 420, name: "Employee", salary: 15000, department: "HR"};
console.log(emp1);

// partial
function updateEmployee(update : Partial<Employee>) : Employee {
    return {...emp1, ...update};
}
const updatedEmp1 = updateEmployee({salary: 25000});
console.log(updatedEmp1);
const updatedEmp2 = updateEmployee({name: "Steve", department: "IT"});
console.log(updatedEmp2);