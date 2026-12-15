interface Employee{
    id? : number;
    name? : string;
    salary? : number;
    department? : string;
}

type CompleteEmployee = Required<Employee>;

const employee : CompleteEmployee = {id: 101, name: "Brett", salary: 12500, department:"IT"};
console.log(employee);