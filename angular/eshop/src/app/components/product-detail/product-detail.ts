import { Component, inject, signal } from '@angular/core';
import { Data } from '../../services/data';
import { CurrencyPipe } from '@angular/common';
import { IProduct } from '../../models/product';
import { ActivatedRoute } from '@angular/router';

@Component({
  imports: [CurrencyPipe],
  selector: 'app-product-detail',
  styleUrl: './product-detail.css',
  templateUrl: './product-detail.html',
})
export class ProductDetail {
  private data = inject(Data);
  private route = inject(ActivatedRoute);

  private id!: number;
  product = signal<IProduct | null>(null);

  constructor() {
    this.id = Number(this.route.snapshot.paramMap.get('id'));
    this.data.getProductById(this.id).subscribe((product: IProduct) => {
      this.product.set(product);
      console.log(product);
    })
  }
}
