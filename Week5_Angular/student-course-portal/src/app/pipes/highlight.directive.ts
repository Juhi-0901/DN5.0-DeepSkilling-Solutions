import { Directive, ElementRef, HostListener, Input } from '@angular/core';

@Directive({ selector: '[appHighlight]', standalone: true })
export class HighlightDirective {
  @Input('appHighlight') color = 'yellow';
  constructor(private el: ElementRef<HTMLElement>) {}
  @HostListener('mouseenter') onEnter() { this.el.nativeElement.style.backgroundColor = this.color; }
  @HostListener('mouseleave') onLeave() { this.el.nativeElement.style.backgroundColor = ''; }
}
