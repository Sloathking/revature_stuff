"use strict";
var Roles;
(function (Roles) {
    Roles[Roles["Admin"] = 0] = "Admin";
    Roles[Roles["Manager"] = 1] = "Manager";
    Roles[Roles["QA"] = 2] = "QA";
    Roles[Roles["Developer"] = 3] = "Developer";
    Roles[Roles["User"] = 4] = "User";
})(Roles || (Roles = {}));
// console.log(Roles.Admin);
// console.log(Roles.Manager);
// console.log(Roles.Developer);
var HTTPStatusCode;
(function (HTTPStatusCode) {
    HTTPStatusCode[HTTPStatusCode["OK"] = 200] = "OK";
    HTTPStatusCode[HTTPStatusCode["NotFound"] = 404] = "NotFound";
    HTTPStatusCode[HTTPStatusCode["Server"] = 500] = "Server";
})(HTTPStatusCode || (HTTPStatusCode = {}));
// console.log(HTTPStatusCode.OK);
// console.log(HTTPStatusCode.NotFound);
// console.log(HTTPStatusCode.Server);
// console.log(Roles);
let myRole = Roles.Developer;
// console.log(myRole);
function CanDeploy(role) {
    return role <= Roles.Manager;
}
console.log(CanDeploy(Roles.Admin));
console.log(CanDeploy(Roles.QA));
// console.log(CanDeploy(Roles.Tester));
console.log(Object.keys(Roles));
