interface Employee{
    id? : number;
    name? : string;
    salary? : number;
    department? : string;
}

const emp1 : Employee = {id: 123, name: "Brett", salary: 12500, department: "HR"};
console.log(emp1);

type PickedEmployee = Pick<Employee, "id" | "name">;

const emp2 : PickedEmployee = {id: 250, name: "Test"};
console.log(emp2);