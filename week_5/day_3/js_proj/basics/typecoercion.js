// type coercion: implicit and explicit
console.log("Implicit Coercion")
let num = 37;
let str = "13";
let combo = str + num   // concatination
console.log(combo)

let rev_combo = num + str
console.log(rev_combo)

let inv_combo = str - num
console.log("Subtraction of string and num: " + inv_combo)

let mult_combo = str * num
console.log(`Multiplication of string and num: ${mult_combo}`)

let div_combo = str / num
console.log(`Division of str and num: ${div_combo}`)

let b = true;
let z = 4;
let res = b + z;
console.log(res)

console.log("Explicit Coercion")
let str1 = "300";
let num1 = Number(str1)
console.log(typeof str1)
console.log(num1)
console.log(typeof num1)

let num2 = 50;
let str2 = String(num2);
console.log(num2)
console.log(typeof num2)
console.log(str2)
console.log(typeof str2)

// num to bool
let bNum = 1;
let boolNum = Boolean(bNum);
console.log(bNum)
console.log(typeof bNum)
console.log(boolNum)
console.log(typeof boolNum)