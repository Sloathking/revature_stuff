console.log("JS Assignment 2")
function Task1() {
    console.log("Task 1");
    const product = {
        id: 101,
        name: "Test product",
        price: 19.99,
        inStock: true,
        tags: ["electronics", "accessories", "wireless"],
        createdOn: new Date(),
        discount: undefined,
        getLabel() {
            return `${this.name} - $${this.price}`;
        }
    }
    console.log(product);

    let pJson = JSON.stringify(product);
    console.log(`JSON string: ${pJson}`);

    let parsed = JSON.parse(pJson);
    console.log("Parsed string:");
    console.log(parsed);

    /*
    Stringify only takes data, so functions get dropped when stringify'ing an object.
    Same for 'undefined' since that has no direct mapable value.
    createdOn goes from a Date object into a string, and without correctly parsing the Date string
        back into a Date object information is dropped about it as well.
    */
}

Task1();

function Task2() {
    console.log("Task 2");
    function isValidJSON(text) {
        try {
            JSON.parse(text);
            return true;
        } catch (error) {
            console.log(`Error: ${error.message}`);
            return false;
        }
    }

    let strs = [
        '{"name": "Asha", "age": 25}',  // passed
        "{'name': 'Asha'}",             // JSON doesn't allow single quotes
        '{"name": "Asha", "age": 25,}', // JSON doesn't allow trailing commas
        '[1, 2, 3]',                    // passed
        '{name: "Asha"}'                // JSON requires all property tnames to be in quotes
    ];
    
    let counter = 0;
    strs.forEach(str => {
        console.log(`String: ${++counter}`);
        isValidJSON(str)
    });
}

Task2();

function Task3() {
    console.log("Task 3")
    const orderJSON = '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"}, \
            "items": [{"item": "Pen", "price": 20, "qty": 5}, \
            {"item": "Book", "price": 350, "qty": 2}, \
            {"item": "Bag", "price": 900, "qty": 1}]}';

    const orderParsed = JSON.parse(orderJSON);
    console.log(`Customer Name: ${orderParsed.customer.name} | City: ${orderParsed.customer.city}`);
    orderParsed.items.map(item => `${item.item} x ${item.qty} = ${item.price * item.qty}`).forEach(txt => console.log(txt));
    console.log("Total: ", orderParsed.items.reduce((total, item) => total + item.qty * item.price, 0));
    orderParsed.status = "PLACED";
    console.log(JSON.stringify(orderParsed, null, 2));
}

Task3();

function Task4() {
    function checkStock(item, qty) {
        return new Promise((resolve, reject) => {
            setTimeout(() => {
                if ((stock[item] ?? 0) >= qty) {
                    resolve(`${qty} ${item}(s) available`);
                }
                else {
                    reject(new Error(`Out of stock: ${item}`));
                }
            }, 1000)
        });
    }

    const stock = { pen: 10, book: 3, bag: 0 };

    console.log("Checking Stock...");
    [["pen", 2], ["book", 5], ["bag", 1]].forEach(([item, qty]) => {
        checkStock(item, qty)
            .then(msg => console.log(`OK: ${msg}`))
            .catch(err => console.log(`FAIL: ${err.message}`))
            .finally(() => console.log(`Stock check complete`));
    })
}

Task4();

function Task5(username) {
    const wait = ms => new Promise(r => setTimeout(r, ms));

    function login(username) {
        return wait(500).then(() => {
            if (!username) throw new Error(`Username is required!`);
            return {id: 1, name: username};
        })
    }

    function getCart(user) {
        return wait(500).then(() => [
            {name: "Pen", price: 1.5},
            {name: "Book", price: 100},
            {name: "Bag", price: 30},
        ]);
    }

    function placeOrder(cart) {
        return wait(500).then(() => {
            const total = cart.reduce((total, item) => total + item.price, 0);
            return `Recepit: ${cart.length} items, total $${total}`;
        })
    }

    return login(username)
            .then(user => { console.log("Loggedn in: ", user.name); return getCart(user);})
            .then(cart => { console.log("Cart loaded: ", cart.length, "items"); return placeOrder(cart); })
            .then(receipt => console.log(receipt))
            .catch(err => console.log("Checkout failed: ", err.message));
}

Task5("Ravi").then(() => {
    console.log("---Second Run---")
    Task5("");
})

function Task8() {
    console.log("Task 8")
    const newPost = {title: "Test Post", body: "The quick brown fox jumps over the lazy dog", userId: 1};

    fetch("https://jsonplaceholder.typicode.com/posts", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(newPost)
    })
    .then(response => {
        console.log(`Status: ${response.status}`);
        if (!response.ok) throw new Error(`HTTP error! Status: ${response.status}`);
        return response.json();
    })
    .then(data => {
        console.log(`Server returned: ${data}`);
        console.log(`New post ID: ${data.id}`);
    })
    .catch(err => console.log(`Error: ${err.message}`));

    /*
        201 means "Created": the server accepted the request and created a new resource.
     */
}

Task8();