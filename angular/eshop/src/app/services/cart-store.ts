import { computed, Service, signal } from '@angular/core';
import { ICartItem } from '../models/cart-item';
import { IProduct } from '../models/product';

@Service()
export class CartStore {
    items = signal<ICartItem[]>([]);

    countTotal = computed(() => {
        return this.items().reduce((total, item) => total + item.quantity, 0);
    });

    totalPrice = computed(() => {
        return this.items().reduce((total, item) => total + item.quantity * item.product.price, 0);
    });

    addToCart(product: IProduct) {
        this.items.update((items) => {
            const existing = items.find((item) => item.product.id === product.id);

            if (existing)
                return items.map(item => item.product.id === product.id ? {...item, quantity: item.quantity + 1} : item);
            return [...items, {product, quantity: 1}];
        })
    }

    removeFromCart(productId: number) {
        this.items.update((items) => items.filter((item) => item.product.id !== productId))
    }
}
