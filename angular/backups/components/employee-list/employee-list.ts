import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Data } from '../../services/data';

@Component({
  imports: [CommonModule],
  selector: 'app-employee-list',
  styleUrl: './employee-list.css',
  templateUrl: './employee-list.html',
})
export class EmployeeList {
  employees: any = []

  constructor(private data: Data) {
    this.employees = data.getEmployees();
  }
}
