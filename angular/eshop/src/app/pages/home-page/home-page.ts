import { Component } from '@angular/core';
import { Header } from '../../components/header/header';
import { Category } from '../../components/category/category';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  imports: [Header, Category, Navbar],
  selector: 'app-home-page',
  styleUrl: './home-page.css',
  templateUrl: './home-page.html',
})
export class HomePage {}
