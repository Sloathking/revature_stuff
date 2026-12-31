import { Component } from '@angular/core';
import { ProductList } from '../../components/product-list/product-list';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  imports: [ProductList, Navbar],
  selector: 'app-product-page',
  styleUrl: './product-page.css',
  templateUrl: './product-page.html',
})
export class ProductPage {}
