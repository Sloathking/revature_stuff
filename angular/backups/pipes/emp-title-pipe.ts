import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'empTitle',
})
export class EmpTitlePipe implements PipeTransform {
  transform(value: string, gender: string): string {
        if (gender == 'Dude') return `Mr. ${value}`
        else return `Ms. ${value}`
    }
}
