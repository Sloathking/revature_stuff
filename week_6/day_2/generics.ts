function display<T>(value : T) {
    return value;
}

const res1 = display(1);
// console.log(`res1: ${res1}`)
// console.log(`res1 type: ${typeof res1}`)

const res2 = display("2");
// console.log(`res2: ${res2}`)
// console.log(`res2 type: ${typeof res2}`)

const res3 = display(true);
// console.log(`res3: ${res3}`)
// console.log(`res3 type: ${typeof res3}`)

function getFirst<T>(items : T[]) : T | undefined {
    return items[0];
}

// console.log(`${getFirst([1, 2, 3])}`)
// console.log(`${getFirst(["Z", "Y", "X"])}`)
// console.log(`${getFirst([false, true, true])}`)
// console.log(`${getFirst([])}`)

function combine<A, B>(first : A, second : B) : [A, B] {
    return [first, second];
}

const student = combine<string, number>("StudentID", 420);
const employee = combine<number, string>(69, "Test");
// console.log(student);
// console.log(employee);

function getLength<T>(array : T[]) : number {
    return array.length;
}
// console.log(`${getLength([4,6,2,7,8,0])}`);

function getLongest<T extends {length : number}>(first : T, second : T) : T {
    return first.length > second.length ? first : second;
}
// console.log(`getLongest("Test", "Blarg"): ${getLongest("Test", "Blarg")}`);
// console.log(`getLongest([1,2,3,4], [5,6,7,8,9]): ${getLongest([1,2,3,4], [5,6,7,8,9])}`);
// console.log(`getLongest(true, false): ${getLongest(true, false)}`);

class Box<T> {
    private value : T;

    constructor (value : T) {
        this.value = value;
    }

    get Value () : T {
        return this.value
    }
}

const boxedString : Box<String> = new Box("I am Box");
// console.log(boxedString);
// console.log(boxedString.Value);

const boxedNum : Box<Number> = new Box(69);
// console.log(boxedNum);
// console.log(boxedNum.Value);

const boxedBool : Box<boolean> = new Box(false);
// console.log(boxedBool);
// console.log(boxedBool.Value);


/*
Write a TypeScript program to implement a generic class named Stack<T> that can store and manage elements of different data types.
Your class should provide the following functionality:
Declare a private array named items to store stack elements.
Implement a push(item: T) method to add an element to the stack.
Implement a pop() method to remove and return the topmost element. Return undefined if the stack is empty.
Implement a display() method to return all elements currently stored in the stack.
Create one stack for numbers and another stack for strings.
Insert elements into both stacks, display their contents, and remove one element from the number stack.
*/

class Stack<T> {
    private items : Array<T> = [];

    push(thing : T) {
        this.items.push(thing);
    }

    pop() : T | undefined {
        return this.items.pop();
    }

    display() {
        return this.items;
    }
}

const numStack = new Stack<number>();
for (let i = 0; i < 10; i++)
    numStack.push(i);
// console.log(`${numStack.display()}`);

const strStack = new Stack<string>();
strStack.push("A");
strStack.push("Z");
strStack.push("B");
strStack.push("Y");
// console.log(`${strStack.display()}`);
let stackTop = strStack.pop();
// console.log(`strStack top: ${stackTop}`);
// console.log(`${strStack.display()}`); 

// default generic type
interface Container<T = string> {
    value : T;
}
const stringContainer : Container = {value: "someStr"};
console.log(stringContainer.value);

const numContainer : Container<number> = {value: 125};
console.log(numContainer.value);