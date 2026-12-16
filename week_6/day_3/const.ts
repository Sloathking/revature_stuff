// widening to string
let appStatus = 'ACTIVE';
// console.log(appStatus);
// console.log(typeof appStatus);

appStatus = 'INACTIVE'
// console.log(appStatus);

const env = "prod";
// console.log(`${typeof env} ${env}`)

const config = {
    env: "prod",
    rety: 3
} as const; // makes the type readonly and properties literal type
console.log(typeof config)
console.log(config)

// config.env = "dev";