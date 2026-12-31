import { Component, inject } from '@angular/core';
import { CartStore } from '../../services/cart-store';
import { RouterLink } from '@angular/router';
import { CurrencyPipe } from '@angular/common';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  imports: [RouterLink, CurrencyPipe, Navbar],
  selector: 'app-cart-page',
  styleUrl: './cart-page.css',
  templateUrl: './cart-page.html',
})
export class CartPage {
  cart = inject(CartStore);
}
