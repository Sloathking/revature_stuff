console.log("JS Assigment 1");

function Task1(principal, rateOfInterest, timePeriod) {
    let principleInterest = (principal * rateOfInterest * timePeriod) / 100;
    return principal + principleInterest;
}
console.log(`Task1(100, 8, 2): ${Task1(100, 8, 2)}`)

function Task2(num) {
    let even = num % 2 == 0;
    return even ? "Even" : "Odd";
}
console.log(`Task2(2): ${Task2(2)}`);
console.log(`Task2(3): ${Task2(3)}`);

function Task3(a, b, c) {
    if (a > b && a > c) return a;
    else if (b > a && b > c) return b;
    else return c;
}
console.log(`Task3(1,2,3): ${Task3(1,2,3)}`)
console.log(`Task3(3,2,1): ${Task3(3,2,1)}`)

function Task4(grade) {
    switch(true) {
        case (grade < 50): return "Fail";
        case (grade < 75): return "C";
        case (grade < 90): return "B";
        default: return "A"
    }
}
console.log(`Task4(49): ${Task4(49)}`)
console.log(`Task4(74): ${Task4(74)}`)
console.log(`Task4(89): ${Task4(89)}`)
console.log(`Task4(90): ${Task4(90)}`)

function Task5(num) {
    if (num === 0) return 1;
    let temp = 1;
    for (let i = 1; i <= num; i++)
        temp *= i;
    return temp;
}
console.log(`Task5(0): ${Task5(0)}`)
console.log(`Task5(1): ${Task5(1)}`)
console.log(`Task5(10): ${Task5(10)}`)

function Task6(str) {
    return str.split("").reverse().join("");
}

console.log(`Task6(hello): ${Task6("hello")}`)
console.log(`Task6(exception): ${Task6("exception")}`)

function Task7(...arr) {
    console.log("Task 7")
    console.log(arr.reduce((sum, n) => sum += n))
    console.log(Math.max(...arr))
    console.log(arr.filter((x) => x % 2 == 0))
}

Task7(12,5,8,21,3);

function isVowel(c) {
    switch (c.toLowerCase()) {
        case 'a': return true;
        case 'e': return true;
        case 'i': return true;
        case 'o': return true;
        case 'u': return true;
        default: return false;
    }
}

function Task8(str) {
    let count = 0;
    for (let i = 0; i < str.length; i++) {
        if (isVowel(str[i])) count++;
    }
    return count;
}
console.log(`Task8(elegance): ${Task8('elegance')}`)
console.log(`Task8(qwcvt): ${Task8('qwcvt')}`)

class Student {
    #name
    get Name() { return this.#name; }
    #rollNo
    #marks
    constructor (name, rollNo, ...marks) {
        this.#name = name;
        this.#rollNo = rollNo;
        this.#marks = marks;
    }

    getAverage() {
        let avg = 0;
        for (let i = 0; i < this.#marks.length; i++) {
            avg += this.#marks[i];
        }
        return avg / this.#marks.length;
    }
}

function Task9() {
    let student = new Student("Joseph", 12, 74, 81, 69);
    console.log(student.Name, student.getAverage())
}

Task9();

class Employee {
    #name
    #id
    #salary
    get Salary() { return this.#salary; }
    constructor (name, id, salary) {
        this.#name = name;
        this.#id = id;
        this.#salary = salary;
    }

    displayDetails() {
        console.log(`Name: ${this.#name} | ID: ${this.#id} | Salary: ${this.#salary}`)
    }
}

class PermanentEmployee extends Employee {
    #bonus
    constructor (name, id, salary, bonus) {
        super(name, id, salary);
        this.#bonus = bonus;
    }

    displayDetails() {
        super.displayDetails();
        console.log(`Bonus: ${this.#bonus} | Total Salary: ${this.Salary + this.#bonus}`)
    }
}

function Task10() {
    console.log("Task10")
    let employee = new Employee("Employee", 1, 1500)
    let permEmployee = new PermanentEmployee("Permanent Employee", 2, 1500, 500);
    employee.displayDetails();
    permEmployee.displayDetails();
}
Task10();