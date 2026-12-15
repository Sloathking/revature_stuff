interface Employee{
    id : number;
    name : string;
    salary : number;
    department : string;
}

type OmitEmployee = Omit<Employee, "department">;

const oEmp1 : OmitEmployee = {id:1, name:"Test",salary:12500};
console.log(oEmp1);