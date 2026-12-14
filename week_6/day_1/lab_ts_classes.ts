export {};

function Task1() {
    class Book {
        title : string = "";
        author : string = "";

        constructor(title : string, author : string) {
            this.title = title;
            this.author = author;
        }

        getInfo() : string {
            return `${this.title} but ${this.author}`
        }
    }

    let b1 = new Book("My True Story", "Big McLiar");
    console.log(`1. ${b1.getInfo()}`);
}
Task1();

class LibraryMember {
    readonly memberId : string = "";
    private borrowedCount : number = 0;

    constructor(memberId : string) {
        this.memberId = memberId;
    }

    borrow() : void {
        if (this.borrowedCount >= 3)
            console.log("Limit reached: you can borrow only 3 books");
        else
            this.borrowedCount++;
    }

    getBorrowedCount() : number {
        return this.borrowedCount;
    }
}
function Task2() {
    let lm = new LibraryMember("1");
    lm.borrow();    // 1
    lm.borrow();    // 2
    lm.borrow();    // 3
    lm.borrow();    // 4 - fails
    console.log(`2. Member: ${lm.memberId} has borrowed ${lm.getBorrowedCount()}`)
    // lm.memberId = "2";
    // console.log(lm.borrowedCount)
}
Task2();

function Task3() {
    class Laptop {
        public brand : string = "";
        private price : number = 0;

        constructor(brand : string, price : number) {
            this.brand = brand;
            this.price = price;
        }

        priceAfterDiscount(percent: number) : number {
            return this.price - (this.price * (percent / 100));
        }
    }

    let laptop = new Laptop("Dell", 50000);
    console.log(`3. ${laptop.brand} after 10% discount: ${laptop.priceAfterDiscount(10)}`)
}
Task3();

class Result {
    private _score : number = 0;

    public set score(value : number) {
        if (value < 0 || value > 100)
            console.log(`4. Invalid score: ${value}`);
        else
            this._score = value;
    }

    public get grade() : string {
        if (this._score < 50) return "F";
        else if (this._score < 75) return "C";
        else if (this._score < 90) return "B";
        else return "A";
    }
}
function Task4() {
    const res = new Result();
    res.score = 120;
    res.score = 82;
    console.log(`4. Grade: ${res.grade}`);
}
Task4();

function Task5() {
    class IdGenerator {
        static nextId : number = 1;

        static generate() : string {
            return `EMP-${IdGenerator.nextId++}`;
        }
    }

    console.log(`5. ${IdGenerator.generate()} ${IdGenerator.generate()} ${IdGenerator.generate()}`)
}
Task5();

function Task6() {
    class Employee {
        name : string = "";
        salary : number = 1;

        constructor (name : string, salary : number) {
            this.name = name;
            this.salary = salary;
        }

        describe() {
            return `${this.name} earns $${this.salary}`;
        }
    }

    class Manager extends Employee {
        teamSize : number = 0;
        constructor (name : string, salary : number, teamSize : number) {
            super(name, salary);
            this.teamSize = teamSize;
        }

        describe(): string {
            return super.describe() + ` and manages ${this.teamSize} people.`;
        }
    }

    let emp = new Employee("Employee", 12000);
    let mng = new Manager("Manager", 15000, 4);
    console.log(`6. ${emp.describe()}`);
    console.log(`6. ${mng.describe()}`);
}
Task6();

function Task7() {
    abstract class Vehicle {
        name : string = "";

        constructor (name : string) {
            this.name = name;
        }

        abstract wheels() : number;

        info() : string {
            return `${this.name} has ${this.wheels()} wheels`;
        }
    }

    class Car extends Vehicle {
        wheels(): number {
            return 4;
        }
    }

    class Motorcycle extends Vehicle {
        wheels(): number {
            return 2;
        }
    }

    let vehicles : Vehicle[] = [new Car("Swift"), new Motorcycle("Pulsar")];
    vehicles.forEach(vehicle => console.log(`7. ${vehicle.info()}`))
}
Task7();

function Task8() {
    interface Payable {
        pay(amount : number) : string;
    }

    class UPIPayment implements Payable {
        upiId : string = "";

        constructor (id : string) {
            this.upiId = id;
        }

        pay(amount: number): string {
            return `Paid ${amount} using UPI (${this.upiId})`;
        }
    }

    class CardPayment implements Payable {
        lastFour : string = "";

        constructor (four : string) {
            this.lastFour = four;
        }

        pay(amount: number): string {
            return `Paid ${amount} using card ending in ${this.lastFour}`;
        }
    }

    let payments : Payable[] = [new UPIPayment("brett@usaa"), new CardPayment("1234")];
    payments.forEach(payment => console.log(`8. ${payment.pay(500)}`));
}
Task8();