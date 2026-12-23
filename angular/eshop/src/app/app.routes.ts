import { Routes } from '@angular/router';

export const routes: Routes = [
    {
        path: '',
        loadComponent: () => import('./pages/home-page/home-page').then(m => m.HomePage),
        title: 'Home Page'
    },
    {
        path: `product`,
        loadComponent: () => import('./pages/product-page/product-page').then(m => m.ProductPage),
        title: 'Product Page'
    },
    {
        path: `product/:id`,
        loadComponent: () => import('./pages/product-detail-page/product-detail-page').then(m => m.ProductDetailPage),
        title: 'Product Detail Page'
    }
];
