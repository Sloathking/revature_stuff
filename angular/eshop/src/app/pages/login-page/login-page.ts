import { Component, inject } from '@angular/core';
import { ReactiveFormsModule, Validators, FormBuilder } from '@angular/forms';
import { Auth } from '../../services/auth';
import { Router } from '@angular/router';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  imports: [ReactiveFormsModule, Navbar],
  selector: 'app-login-page',
  styleUrl: './login-page.css',
  templateUrl: './login-page.html',
})
export class LoginPage {
  private fb = inject(FormBuilder);
  private auth = inject(Auth);
  private router = inject(Router)

  loginForm = this.fb.group({
    email: [null, [Validators.required]],
    password: [null, [Validators.required, Validators.minLength(6)]],
  });

  get email() {
    return this.loginForm.get('email');
  }

  get password() {
    return this.loginForm.get('password');
  }

  onSubmitHandler() {
    console.log(this.loginForm.value);
    this.auth.login(this.loginForm.value.email!, this.loginForm.value.password!)
    .subscribe((response: any) => {
      console.log(response);
      localStorage.setItem('token', response.token);
      this.router.navigate(['/']);
    })
  }
}
