interface Employee{
    id : number;
    name : string;
    salary : number;
    department : string;
}

const emp1 : Readonly<Employee> = {id:123, name:"Test", salary:12500, department:"IT"};
console.log(emp1);
console.log(emp1.id);
console.log(emp1.name);
console.log(emp1.salary);
console.log(emp1.department);

// emp1.name = "Not My Name";