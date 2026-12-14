export {};

enum Directions {
    Up,
    Down,
    Left,
    Right
}
function Task1() {
    console.log(`1. ${Directions.Up} ${Directions.Down} ${Directions.Left} ${Directions.Right}`)
}
Task1();

enum Priority {
    Low = 1,
    Medium,
    High
}

enum HTTPStatus {
    OK = 200,
    NotFound = 404,
    ServerError = 500
}
function Task2() {
    console.log(`2. ${Priority.Low} ${Priority.Medium} ${Priority.High} | ${HTTPStatus.NotFound}`)
}
Task2();

function Task3() {
    console.log(`3. ${Directions[2]}`);
    console.log(`3. Saved valued 3 means: ${Priority[3]}`)
}
Task3();

function Task4() {
    function isUrgent(priority: Priority) {
        return priority >= Priority.High;
    }
    console.log(`4. ${isUrgent(Priority.Low)} ${isUrgent(Priority.High)}`)
    // try {
    //     console.log(`4. ${isUrgent("High")}`)
    // }
    // catch (err) {
    //     console.log(err.message);
    // }
}
Task4();

enum OrderStatus {
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED"
}
function Task5() {
    let status : OrderStatus = OrderStatus.Pending;
    status = OrderStatus.Shipped;
    console.log(`5. ${status}`)
    // status = "SHIPPED";
}
Task5();

function Task6() {
    function getMessage(s : OrderStatus) {
        switch (s) {
            case OrderStatus.Pending: return "Your order is being prepared.";
            case OrderStatus.Shipped: return "Your order is on the way.";
            case OrderStatus.Delivered: return "Your order has arrived.";
        }
    }

    console.log(`6. ${getMessage(OrderStatus.Shipped)}`);
}
Task6();

function Task7() {
    console.log(`7. ${Object.values(OrderStatus)}`);
    console.log(`7. ${Object.keys(Directions)}`);
    console.log(`7. ${Object.values(Directions).filter(key => Number.isNaN(Number(key)))}`);
}
Task7();

function Task8() {
    function toOrderStatus(input: string) : OrderStatus  | undefined {
        switch (input) {
            case "PENDING": return OrderStatus.Pending;
            case "SHIPPED": return OrderStatus.Shipped;
            case "DELIVERED": return OrderStatus.Delivered;
            default: return undefined;
        }
    }
    console.log(`8. ${toOrderStatus("DELIVERED")} ${toOrderStatus("LOST")}`)
}
Task8();