type Status = "PENDING" | "APPROVED" | "REJECTED" | "CANCELLED"

type ApprovedStatus = Extract<Status, "APPROVED">;

let status1 : ApprovedStatus = "APPROVED";
console.log(status1);

// status1 = "REJECTED";