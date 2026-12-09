console.log("If Switch For");

function getExperienceLevel(experience) {
    if (experience < 1) return "Beginner";
    else if (experience < 3) return "Intermediate";
    else if (experience < 5) return "Experienced";
    else return "Expert";
}

console.log(getExperienceLevel(0));
console.log(getExperienceLevel(1));
console.log(getExperienceLevel(2));
console.log(getExperienceLevel(3));
console.log(getExperienceLevel(4));
console.log(getExperienceLevel(5));
console.log(getExperienceLevel(6));
console.log()

function getExperienceLevelSwitch(experience) {
    switch (true) {
        case (experience < 1): return "Beginner"; break;
        case (experience < 3): return "Intermediate"; break;
        case (experience < 5): return "Experienced"; break;
        default: return "Expert"; break;
    }
}

console.log(getExperienceLevelSwitch(0));
console.log(getExperienceLevelSwitch(1));
console.log(getExperienceLevelSwitch(2));
console.log(getExperienceLevelSwitch(3));
console.log(getExperienceLevelSwitch(4));
console.log(getExperienceLevelSwitch(5));
console.log(getExperienceLevelSwitch(6));
console.log();

for (let i = 0; i <= 6; i++) {
    console.log(getExperienceLevel(i))
}