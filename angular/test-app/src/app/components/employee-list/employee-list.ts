import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { EmpTitlePipe } from '../../pipes/emp-title-pipe';

@Component({
  imports: [CommonModule, EmpTitlePipe],
  selector: 'app-employee-list',
  styleUrl: './employee-list.css',
  templateUrl: './employee-list.html',
})
export class EmployeeList {
  employees = [
    {id: 'emp101', name:'Brett', gender: "Dude", salary: 5000, dateOfBirth: '1993-01-01'},
    {id: 'emp102', name:'Sorcha', gender: "Dudette", salary: 5000, dateOfBirth: '2003-05-01'},
    {id: 'emp103', name:'Nick', gender: "Dude", salary: 5000, dateOfBirth: '2003-08-01'},
    {id: 'emp104', name:'Malcom', gender: "Dude", salary: 5000, dateOfBirth: '2003-03-01'},
    {id: 'emp105', name:'Skanda', gender: "Dude", salary: 5000, dateOfBirth: '2003-06-01'},
    {id: 'emp106', name:'Aidan', gender: "Dude", salary: 5000, dateOfBirth: '2003-01-01'},
  ]
}
