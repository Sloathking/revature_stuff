"use strict"

class Account {
    static bankName = "CitiBank";
    static numOfAccounts = 0;

    #balance;
    constructor(owner, initBalance = 0) {
        this.owner = owner;
        this.#balance = initBalance;
        Account.numOfAccounts++;
    }

    get Balance() {
        return this.#balance;
    }

    deposit(amount) {
        if (amount <= 0.0) {
            console.log("Invalid deposit amount");
        } else {
            console.log("Account deposit successfully!");
            this.#balance += amount;
        }
    }

    withdraw(amount) {
        if (amount <= 0.0) {
            console.log("Invalid withdraw amount");
        }
        else if (amount > this.#balance) {
            console.log("Insufficient balance");
        }
        else {
            console.log("Withdraw successful");
            this.#balance -= amount;
        }
    }

    displayDetails() {
        console.log(`Bank Name: ${Account.bankName} | Account Num: ${Account.numOfAccounts} | Balance: ${this.#balance}`);
    }
}

class CheckingAccount extends Account {

}

class SavingsAccount extends Account {
    #rate
    constructor(owner, initBalance = 0, initRate) {
        super(owner, initBalance);
        this.#rate = initRate;
    }

    addInterest() {
        let interest = this.Balance * this.#rate;
        this.deposit(interest);
        console.log("Interest Added!");
    }

    displayDetails() {
        super.displayDetails();
        console.log(`Interest Rate: ${this.#rate}`)
    }
}

let savings = new SavingsAccount("Joseph Joestar", 100, 0.08);
savings.displayDetails();
savings.addInterest();
savings.displayDetails();
