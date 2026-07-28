import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { CourseService } from '../../services/course.service';
import { Course } from '../../models/course.model';
import { DiscountPipe } from '../../pipes/discount.pipe';
import { HighlightDirective } from '../../pipes/highlight.directive';

/** HOL 3: ngFor/ngIf, custom pipe, attribute directive. */
@Component({
  selector: 'app-course-list',
  standalone: true,
  imports: [CommonModule, RouterLink, DiscountPipe, HighlightDirective],
  template: `
    <h2>Available Courses</h2>
    <ul *ngIf="courses.length; else empty">
      <li *ngFor="let c of courses; trackBy: trackById"
          [appHighlight]="'#ffeb3b'"
          [class.inactive]="!c.active">
        <a [routerLink]="['/courses', c.id]">
          <strong>{{ c.code }}</strong> - {{ c.title }}
        </a>
        <span> ({{ c.credits }} credits) </span>
        by {{ c.instructor }} -
        <s>{{ c.price | currency:'INR' }}</s>
        <strong> {{ c.price | discount:15 | currency:'INR' }}</strong>
      </li>
    </ul>
    <ng-template #empty><p>No courses to display.</p></ng-template>
  `,
  styles: [`.inactive { opacity: 0.5; }`]
})
export class CourseListComponent implements OnInit {
  courses: Course[] = [];
  constructor(private svc: CourseService) {}
  ngOnInit() { this.svc.getCourses().subscribe(cs => this.courses = cs); }
  trackById = (_: number, c: Course) => c.id;
}
