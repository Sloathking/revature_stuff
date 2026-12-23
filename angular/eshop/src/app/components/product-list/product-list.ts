import { Component, inject, signal } from '@angular/core';
import { Data } from '../../services/data';
import { IProduct } from '../../models/product';
import { RouterLink } from '@angular/router';

@Component({
  imports: [RouterLink],
  selector: 'app-product-list',
  styleUrl: './product-list.css',
  templateUrl: './product-list.html',
})
export class ProductList {
  private data = inject(Data);
  products = signal<IProduct[]>([]);

  constructor() {
    this.data.getProducts().subscribe((response) => {
      this.products.set(response);
    })
  }
}
