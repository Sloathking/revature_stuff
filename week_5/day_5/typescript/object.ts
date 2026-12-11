console.log("Objects in TS");

class Person {
    name : string = "";
    age : number = 0;

    displayDetails : Function = () => {
        console.log(this.name)
    }
}

let myPerson : Person = new Person();
myPerson.name = "Steve";
myPerson.age = 44;

console.log(myPerson);
myPerson.name = 'Adam';
myPerson.age = 23;

myPerson.displayDetails();

// defining type explicitly
let product : {
    productId: number;
    productName : string;
    productPrice : number;
} = {
    productId : 100,
    productName : "Fan",
    productPrice : 3.50
};
console.log(product);
