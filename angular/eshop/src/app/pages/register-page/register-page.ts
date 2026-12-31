import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { IUser } from '../../models/user';
import { Auth } from '../../services/auth';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  imports: [CommonModule, FormsModule, Navbar],
  selector: 'app-register-page',
  styleUrl: './register-page.css',
  templateUrl: './register-page.html',
})
export class RegisterPage {
  private auth = inject(Auth);
  
  userModel : IUser = {}

  onSubmitHandler() {
    console.log(this.userModel);
    this.auth.register(this.userModel.firstName!, this.userModel.email!, this.userModel.password!)
    .subscribe((response: any) => {
      console.log(response);
    });
  }
}
