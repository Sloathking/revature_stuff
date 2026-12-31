import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';

@Service()
export class Auth {
    http = inject(HttpClient)

    register(username: string, email: string, password: string) {
        return this.http.post('https://fakestoreapi.com/users', {username, email, password});
    }

    login(username: string, password: string) {
        return this.http.post('https://fakestoreapi.com/auth/login', {username, password});
    }

    logout() {
        localStorage.removeItem('token');
    }

    isLoggedIn() {
        return !!localStorage.getItem('token');
    }
}
