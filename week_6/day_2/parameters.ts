function employeeDetails(id: number, name: string, salary: number, department: string) : void {
    console.log(`id: ${id} | name: ${name} | salary: ${salary} | department: ${department}`);
}

type EmployeeParameters = Parameters<typeof employeeDetails>;

let empParams : EmployeeParameters = [1, "Test", 123, "IT"];
console.log(empParams);
// let empParams1 : EmployeeParameters = [1, "Test", "123", "IT"];