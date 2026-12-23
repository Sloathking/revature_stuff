import { Component, inject, signal } from '@angular/core';
import { Data } from '../../services/data';
import { CommonModule } from '@angular/common';

@Component({
  imports: [CommonModule],
  selector: 'app-posts',
  styleUrl: './posts.css',
  templateUrl: './posts.html',
})
export class Posts {
  private data = inject(Data);
  posts = signal<any>([]);

  constructor() {
    this.data.getPosts().subscribe((response: any) => {
      this.posts.set(response)
    });
  }
}
