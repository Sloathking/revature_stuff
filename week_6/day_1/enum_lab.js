var Directions;
(function (Directions) {
    Directions[Directions["Up"] = 0] = "Up";
    Directions[Directions["Down"] = 1] = "Down";
    Directions[Directions["Left"] = 2] = "Left";
    Directions[Directions["Right"] = 3] = "Right";
})(Directions || (Directions = {}));
function Task1() {
    console.log(`1. ${Directions.Up} ${Directions.Down} ${Directions.Left} ${Directions.Right}`);
}
Task1();
var Priority;
(function (Priority) {
    Priority[Priority["Low"] = 1] = "Low";
    Priority[Priority["Medium"] = 2] = "Medium";
    Priority[Priority["High"] = 3] = "High";
})(Priority || (Priority = {}));
var HTTPStatus;
(function (HTTPStatus) {
    HTTPStatus[HTTPStatus["OK"] = 200] = "OK";
    HTTPStatus[HTTPStatus["NotFound"] = 404] = "NotFound";
    HTTPStatus[HTTPStatus["ServerError"] = 500] = "ServerError";
})(HTTPStatus || (HTTPStatus = {}));
function Task2() {
    console.log(`2. ${Priority.Low} ${Priority.Medium} ${Priority.High} | ${HTTPStatus.NotFound}`);
}
Task2();
function Task3() {
    console.log(`3. ${Directions[2]}`);
    console.log(`3. Saved valued 3 means: ${Priority[3]}`);
}
Task3();
function Task4() {
    function isUrgent(priority) {
        return priority >= Priority.High;
    }
    console.log(`4. ${isUrgent(Priority.Low)} ${isUrgent(Priority.High)}`);
    // try {
    //     console.log(`4. ${isUrgent("High")}`)
    // }
    // catch (err) {
    //     console.log(err.message);
    // }
}
Task4();
var OrderStatus;
(function (OrderStatus) {
    OrderStatus["Pending"] = "PENDING";
    OrderStatus["Shipped"] = "SHIPPED";
    OrderStatus["Delivered"] = "DELIVERED";
})(OrderStatus || (OrderStatus = {}));
function Task5() {
    let status = OrderStatus.Pending;
    status = OrderStatus.Shipped;
    console.log(`5. ${status}`);
    // status = "SHIPPED";
}
Task5();
function Task6() {
    function getMessage(s) {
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
    function toOrderStatus(input) {
        switch (input) {
            case "PENDING": return OrderStatus.Pending;
            case "SHIPPED": return OrderStatus.Shipped;
            case "DELIVERED": return OrderStatus.Delivered;
            default: return undefined;
        }
    }
    console.log(`8. ${toOrderStatus("DELIVERED")} ${toOrderStatus("LOST")}`);
}
Task8();
export {};
