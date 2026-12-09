let myArr = [1,2,3,4,5];
console.log(`myArry before push: ${myArr}`);
myArr.push(6);
console.log(`myArry after push: ${myArr}`);
myArr.pop();
console.log(`myArry after pop: ${myArr}`);
myArr.shift()
console.log(`myArry after shift: ${myArr}`);
myArr.unshift();
console.log(`myArry after unshift: ${myArr}`);

myArr.splice(1,2,5);
console.log(`myArry after splice: ${myArr}`);

myArr.sort((a, b) => b - a)
console.log(`myArry after sort: ${myArr}`);

myArr.reverse();
console.log(`myArry after reverse: ${myArr}`);

console.log(`These methods are non-mutating.`);
let myArr2 = [1,2,3,4,5,6,7,8];
let doubledArr = myArr2.map(x => x * 2)
console.log(`myArry2: ${myArr2}`);
console.log(`myArry2 doubled: ${doubledArr}`);

let filteredArr = myArr2.filter(x => x > 2);
console.log(`filtered array: ${filteredArr}`);

let slicedArr = myArr2.slice(1, 4);
console.log(`slicedArr: ${slicedArr}`);

let concatArr = myArr.concat(myArr2);
console.log(`concatArr: ${concatArr}`);

let reducedArr = concatArr.reduce((sum, n) => sum + n, 0)
console.log(`reducedArr: ${reducedArr}`);

let res = concatArr.find((x) => x > 2);
console.log(`res: ${res}`);

let randomArr = [142, 46, 87, 12, 31, 6]
let toSorted = randomArr.toSorted((x, y) => x - y);
console.log(`toSorted: ${toSorted}`);

let revToSorted = toSorted.toReversed();
console.log(`revToSorted: ${revToSorted}`);