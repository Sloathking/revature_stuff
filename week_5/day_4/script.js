let nextId = 1;
let tasks = [
    {id: nextId++, text: "Task 1", completed:false},
    {id: nextId++, text: "Task 2", completed:false},
    {id: nextId++, text: "Task 3", completed:false},
    {id: nextId++, text: "Really long task to test", completed:false},
];

const MAX_LENGTH = 25;

const taskInput = document.getElementById("taskInput");
const addBtn = document.getElementById("addBtn");
const taskList = document.getElementById("taskList");
const message = document.getElementById("message");

function showMessage(text, type) {
    message.textContent = text;
    message.className = "message " + type;
}

function addTask() {
    const text = taskInput.value.trim();
    if (text === "") {
        showMessage("Please enter a task.", "error")
        return;
    }

    if (text.length > MAX_LENGTH) {
        showMessage(`Task is too long ${text.length} / ${MAX_LENGTH} characters`, "error");
        return;
    }

    tasks.push({id: nextId++, text: text, completed: false});

    taskInput.value = "";
    taskInput.focus();
    showMessage(`Task ${text} added.`, "success");
    renderTasks();
}

function toggleTask(id) {
    const task = tasks.find((task) => { return task.id === id; })
    task.completed = !task.completed;
    showMessage(task.completed ? "Task marked as completed" : "Task marked as pending", "info");
    renderTasks();
}

function deleteTask(id) {
    tasks = tasks.filter((task) => { return task.id !== id; });
    showMessage("Task deleted.", "info");
    renderTasks();
}

function renderTasks() {
    taskList.innerHTML = "";
    tasks.forEach((task) => {
        const li = document.createElement("li");
        if (task.completed) li.classList.add("completed");

        const checkbox = document.createElement("input");
        checkbox.type = "checkbox";
        checkbox.checked = task.completed;
        checkbox.addEventListener("change", () => { toggleTask(task.id);});

        const span = document.createElement("span");
        span.textContent = task.text;

        const delBtn = document.createElement("button");
        delBtn.textContent = "Delete";
        delBtn.className = "delete-btn";
        delBtn.addEventListener("click", () => { deleteTask(task.id);});
        li.append(checkbox, span, delBtn);
        taskList.appendChild(li);
    })
}

addBtn.addEventListener("click", addTask);

taskInput.addEventListener("keydown", (event) => {
    if (event.key === "Enter") addTask();
});

taskInput.addEventListener("input", () => {
    const len = taskInput.value.trim().length;
    if (len > MAX_LENGTH) showMessage(`Too long: ${len} / ${MAX_LENGTH} characters`, "error");
    else if (len > 0) showMessage(`${len} / ${MAX_LENGTH} characters.`, "info")
    else showMessage("", "info");
})

renderTasks();