let myPromise = new Promise((resolve, reject) => {
    let payment = true;
    if (payment) {
        resolve("Payment Successful");
    }
    else {
        reject("Payment Failed");
    }
});

myPromise
    .then((result) => {
        console.log(result);
    })
    .catch((error) => {
        console.log(error);
    });
console.log("Payment in process...")
