function EmployeeInfo (constructor: Function) {
    console.log("Employee class decorate executed.")
    console.log(`Class name: ${constructor.name}`)
    console.log(`Employee class has been registered.`)
}

function ExecutionLogger(originalMethod: any, context: ClassMethodDecoratorContext) {
    return function (this: any, ...args: any[]) {
        console.log("Method decorator executed.")
        console.log(`Method name: ${String(context.name)}`)
        console.log(`Number of Args: ${args.length}`)
        console.log(`Arguments: ${args.length === 0 ? "N/A" : args}`);
        const res = originalMethod.call(this, ...args);
        return res;
    }
}

@EmployeeInfo
class Employee {
    id: number;
    name: string;
    department: string;
    
    constructor (id: number, name: string, department: string) {
        this.id = id;
        this.name = name;
        this.department = department
    }

    @ExecutionLogger
    displayDetails(): string {
        return `ID: ${this.id} | Name: ${this.name} | Department: ${this.department}`;
    }

    @ExecutionLogger
    updateEmployee(id: number, name: string, department: string) {
        this.id = id;
        this.name = name;
        this.department = department
    }
}
const emp1 = new Employee(1, "Tracy", "HR");
console.log(emp1.displayDetails());

emp1.updateEmployee(emp1.id, "Test", "IT")