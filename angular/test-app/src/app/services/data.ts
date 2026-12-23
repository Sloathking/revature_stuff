import { HttpClient, HttpParams } from '@angular/common/http';
import { Service, inject } from '@angular/core';

@Service()
export class Data {
    private http = inject(HttpClient);

    getPosts() {
        return this.http.get('https://jsonplaceholder.typicode.com/posts');
    }

    getPhotos() {
        const params = new HttpParams().set('_limit', 100);
        return this.http.get('https://jsonplaceholder.typicode.com/photos', {params});
    }
}
