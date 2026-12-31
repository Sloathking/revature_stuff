import { Component } from '@angular/core';
import { ProductDetail } from '../../components/product-detail/product-detail';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  imports: [ProductDetail, Navbar],
  selector: 'app-product-detail-page',
  styleUrl: './product-detail-page.css',
  templateUrl: './product-detail-page.html',
})
export class ProductDetailPage {}
