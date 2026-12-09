console.log("var demo")
var x = 1
console.log(x)

if (true) {
    var x = 2
    console.log(x)
}

console.log(x)

console.log("let demo")
let y = 10
console.log(y)
if (true) {
    let y = 12
    console.log(y)
}
console.log(y)

console.log("-------Datatypes-------")
let n = 123
console.log(n)

let m = 1.2313
console.log(m)
console.log(m / 0)

console.log("The stand user could be anyone." / 2)

let str = "Hello"
let str2 = "World"
let str3 = `We are going to embed another string ${str2}`
console.log(str3)

let b = true
let c = false
console.log(`b: ${b} | c: ${c}`)
let d = 2 > 3
console.log(d)

let h = null
console.log(h)

h = undefined;
console.log(h)
console.log(typeof 0)
console.log(typeof str)
console.log(typeof 10n)
console.log(typeof b)
console.log(typeof null)