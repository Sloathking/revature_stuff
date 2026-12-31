import { Routes } from '@angular/router';
import { authGuard } from './guard/auth-guard';

export const routes: Routes = [
    {
        path: '',
        loadComponent: () => import('./pages/home-page/home-page').then(m => m.HomePage),
        title: 'Home Page'
    },
    {
        path: `product`,
        loadComponent: () => import('./pages/product-page/product-page').then(m => m.ProductPage),
        title: 'Product Page',
        canActivate: [authGuard]
    },
    {
        path: `product/:id`,
        loadComponent: () => import('./pages/product-detail-page/product-detail-page').then(m => m.ProductDetailPage),
        title: 'Product Detail Page',
        canActivate: [authGuard]
    },
    {
        path: `about`,
        loadComponent: () => import('./pages/about-page/about-page').then(m => m.AboutPage),
        title: 'About'
    },
    {
        path: `contact`,
        loadComponent: () => import('./pages/contact-page/contact-page').then(m => m.ContactPage),
        title: 'Contact'
    },
    {
        path: `register`,
        loadComponent: () => import('./pages/register-page/register-page').then(m => m.RegisterPage),
        title: 'Register'
    },
    {
        path: `login`,
        loadComponent: () => import('./pages/login-page/login-page').then(m => m.LoginPage),
        title: 'Login'
    },
    {
        path: `cart`,
        loadComponent: () => import('./pages/cart-page/cart-page').then(m => m.CartPage),
        title: 'Cart'
    },
];
