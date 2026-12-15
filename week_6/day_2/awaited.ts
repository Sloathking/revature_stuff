// Awaited - extracts resolved value type from promise
function getEmployeeName() : Promise<string> {
    return Promise.resolve("MyName");
}

type EmployeeName = Awaited<ReturnType<typeof getEmployeeName>>;

let name1 : EmployeeName = "Asd";
console.log(name1);
console.log(typeof name1);