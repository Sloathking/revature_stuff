import { Component, inject, signal } from '@angular/core';
import { Data } from '../../services/data';
import { IProduct } from '../../models/product';
import { ActivatedRoute } from '@angular/router';
import { CartStore } from '../../services/cart-store';
import { CurrencyPipe } from '@angular/common';

@Component({
  imports: [CurrencyPipe],
  selector: 'app-product-detail',
  styleUrl: './product-detail.css',
  templateUrl: './product-detail.html',
})
export class ProductDetail {
  private data = inject(Data);
  private route = inject(ActivatedRoute);
  private cartStore = inject(CartStore);

  private id!: number;
  product = signal<IProduct | null>(null);
  added = signal(false);

  constructor() {
    this.id = Number(this.route.snapshot.paramMap.get('id'));
    this.data.getProductById(this.id).subscribe((product: IProduct) => {
      this.product.set(product);
      console.log(product);
    })
  }

  addToCart() {
    const product = this.product();
    if (product) {
      this.cartStore.addToCart(product);
      this.added.set(true);
    }
  }
}
