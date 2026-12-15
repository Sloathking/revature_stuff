type EmployeeName = string | null | undefined;

type ValidEmployeeName = NonNullable<EmployeeName>;

let name1 : ValidEmployeeName = "Mine";
// let name2 : ValidEmployeeName = null;
// let name3 : ValidEmployeeName = undefined;

interface Employee{
    id : number;
    name : string | null;
    salary : number | null | undefined;
    department : string;
}

type ValidEmployee = {
    id: number;
    name: NonNullable<Employee["name"]>;
    salary: NonNullable<Employee["salary"]>;
    department: string;
};

let emp1 : ValidEmployee = {id:1, name:"Test", salary:12500, department:"HR"};
console.log(emp1);

// let emp2 : ValidEmployee = {id:1, name:"", salary:null, department:"HR"};
// console.log(emp2)