import { Component, inject, signal } from '@angular/core';
import { Data } from '../../services/data';

@Component({
  imports: [],
  selector: 'app-photos',
  styleUrl: './photos.css',
  templateUrl: './photos.html',
})
export class Photos {
  private data = inject(Data);
  photos = signal<any>([]);

  constructor() {
    this.data.getPhotos().subscribe((response) => {
      this.photos.set(response);
    })
  }
}
