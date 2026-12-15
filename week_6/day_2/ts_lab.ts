export {};
console.log("TypeScript Lab Exercises – Tuple, keyof and Utility Types")

function Task1() {
    console.log("Task 1");
    const student : [number, string, number] = [101, "Amit", 85];
    console.log(`\tID: ${student[0]} | Name: ${student[1]} | Marks: ${student[2]}`);
    const [id, name, marks] = student;
    console.log(`\tName is uppercase: ${name.toUpperCase()}`);
}
Task1();

function Task2() {
    console.log("Task 2");
    interface Product {
        id: number;
        name: string;
        price: number;
        category: string;
    }

    type ProductKeys = keyof Product;

    function displayProductProperty(obj: Product, key: ProductKeys) : void {
        console.log(`\t${obj[key]}`);
    }

    let p1 : Product = {id: 101, name: "Laptop", price: 3.50, category: "electronics"};

    displayProductProperty(p1, "id");
    displayProductProperty(p1, "name");
    displayProductProperty(p1, "price");
    displayProductProperty(p1, "category");

}
Task2();

function Task3() {
    console.log("Task 3");

    interface Book {
        id: number;
        title: string;
        author: string;
        price: number;
    }

    type UpdateBook = Partial<Book>;

    function update(book: Book, update: UpdateBook) : Book {
        return {...book, ...update};
    }

    const b1 : Book = {id: 14-23-53, title: "Test Book", author: "Mr. Tester", price: 3.50};
    const bookUpdate : UpdateBook = {price:  13.50};
    const updatedBook = update(b1, bookUpdate);

    console.log(b1);
    console.log(updatedBook);
}
Task3();

function Task4() {
    console.log("Task 4");

    interface Customer {
        id: number;
        name: string;
        email: string;
        password: string;
    }

    type CustomerNameEmail = Pick<Customer, "name" | "email">;
    type CustomerNoPassword = Omit<Customer, "password">;

    const cus : Customer = {id: 101, name: "Test", email: "test@email.com", password:"TestTest"};
    const cus1 : CustomerNameEmail = {name:"Test", email:"test@email.com"};
    const cus2 : CustomerNoPassword = {id: 101, name: "Test", email: "test@email.com"};

    console.log(cus);
    console.log(cus1);
    console.log(cus2);
}
Task4();

function Task5() {
    console.log("Task 5");
    
    interface Vehicle {
        id?: number;
        brand?: string;
        model?: string;
    }

    type reqVehicle = Required<Vehicle>;
    type readVehicle = Readonly<reqVehicle>;

    const v1 : reqVehicle = {id: 101, brand:"Toyota", model:"Innova"};
    const v2 : readVehicle = v1;

    console.log(v1);
    console.log(v2);

    // v2.id = 102;
}
Task5();

function Task6() {
    console.log("Task 6");

    function log(originalMethod: any, context: ClassMemberDecoratorContext) {
        const methodName = String(context.name);
        
        // return a replacement function that logs, then calls originalMethod
        return function (this: any, ...args: any[]) {
            console.log(`Calling ${methodName} with arguments: ${args.join(",")}`);
            const res = originalMethod.call(this, ...args);
            console.log(`Result: ${res}`);
            return res;
        }
    }

    class Calculator {
        @log
        add (a : number, b : number) : number {
            return a + b;
        }

        @log
        subtract (a : number, b : number) : number {
            return a - b;
        }

        @log
        multiply (a : number, b : number) : number {
            return a * b;
        }

        @log
        divide (a : number, b : number) : number {
            if (b === 0)  return NaN;
            return a / b;
        }
    }

    const calc : Calculator = new Calculator();
    calc.add(15, 12);
    calc.multiply(4, 3);
}
Task6();

function Task7() {
    console.log("Task 7");

    interface LibraryItem {
        id: number;
        title: string;
        author: string;
        copies: number;
        isbn?: string;
    }

    type NewItem = Omit<LibraryItem, "id">;
    type ItemUpdate = Partial<NewItem>;
    type ItemSummary = Pick<LibraryItem, "title" | "author">;
    type CatalogRecord = Readonly<Required<LibraryItem>>;
    
    type Loan = [itemID: number, borrower: string, days: number];

    const inventory: LibraryItem[] = [];
    let nextId = 1;

    function addItem(item: NewItem) : LibraryItem {
        let temp : LibraryItem = {id: nextId++, ...item};
        inventory.push(temp);
        return temp;
    }

    function updateItem(id: number, changes: ItemUpdate) : LibraryItem | undefined {
        const index = inventory.findIndex(i => i.id === id);
        if (index === -1) return undefined;
        inventory[index] = {...inventory[index]!, ...changes};
        return inventory[index];
    }

    function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K) : LibraryItem[K] {
        return item[key];
    }

    addItem({
        title: "Clean Code",
        author: "Robert C. Martin",
        copies: 3,
        isbn: "9780132350884"
    });

    addItem({
        title: "Refactoring",
        author: "Martin Fowler",
        copies: 2,
    });

    console.log("Inventory:");
    for (const item of inventory) {
        console.log(`${item.id}. ${item.title} by ${item.author} (${item.copies})`)
    }

    const updated = updateItem(2, {copies: 5});
    console.log(`Updated copies of "${updated?.title}": ${updated?.copies}`);

    const loans: Loan[] = [
        [1, "Amit", 14],
        [2, "Priya", 7]
    ];

    console.log("Loans: ");
    for (const [itemId, borrower, days] of loans) {
        const title = inventory.find(i => i.id === itemId)?.title;
        console.log(`${borrower} borrowed "${title}" for ${days} days`);
    }

    const record : CatalogRecord = {isbn: "N/A", ...inventory[1]!};
    console.log(`Catalog Record: ${record.id} | ${record.title} | ISBN: ${record.isbn}`);
}
Task7();