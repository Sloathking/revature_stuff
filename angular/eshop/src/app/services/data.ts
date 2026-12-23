import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Observable } from 'rxjs';
import { IProduct } from '../models/product';

@Service()
export class Data {
    private http = inject(HttpClient);

    getProducts(): Observable<IProduct[]> {
        return this.http.get<IProduct[]>('https://fakestoreapi.com/products')
    }

    getProductById(id: number): Observable<IProduct> {
        return this.http.get<IProduct>(`https://fakestoreapi.com/products/${id}`)
    }
}
