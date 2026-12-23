import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { ProductDetail } from '../../components/product-detail/product-detail';

@Component({
  imports: [Navbar, ProductDetail],
  selector: 'app-product-detail-page',
  styleUrl: './product-detail-page.css',
  templateUrl: './product-detail-page.html',
})
export class ProductDetailPage {}
