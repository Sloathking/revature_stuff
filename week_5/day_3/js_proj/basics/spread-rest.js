let marks = [80, 90, 55, 74, 32];

// spread operator
let copiedMarks = [...marks];

console.log(marks);
console.log(copiedMarks);

let arr1 = [1,2,3];
let arr2 = [4,5,6];
let arr3 = [...arr1, ...arr2];
console.log(arr3);

console.log(`Max of array: ${Math.max(...arr3)}`);


function displayStudents(name, age, ...subjects) {
    console.log(`Name: ${name}`);
    console.log(`Age: ${age}`);
    console.log(`Subjects: ${subjects}`);
}

displayStudents("Joseph", 29, "Math", "Science", "Art", "Suicide", "Terminal");