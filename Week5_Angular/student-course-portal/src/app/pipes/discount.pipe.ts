import { Pipe, PipeTransform } from '@angular/core';

@Pipe({ name: 'discount', standalone: true })
export class DiscountPipe implements PipeTransform {
  transform(price: number, percent = 10): number {
    return Number((price - (price * percent / 100)).toFixed(2));
  }
}
