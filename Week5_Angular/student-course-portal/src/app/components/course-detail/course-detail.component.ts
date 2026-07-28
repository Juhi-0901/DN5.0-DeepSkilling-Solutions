import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { CourseService } from '../../services/course.service';
import { Course } from '../../models/course.model';

@Component({
  selector: 'app-course-detail',
  standalone: true,
  imports: [CommonModule, RouterLink],
  template: `
    <a routerLink="/courses">&larr; back</a>
    <h2 *ngIf="course">{{ course.code }} - {{ course.title }}</h2>
    <p *ngIf="course">Instructor: {{ course.instructor }}, Credits: {{ course.credits }}, Price: {{ course.price | currency:'INR' }}</p>
    <p *ngIf="!course">Course not found.</p>
  `
})
export class CourseDetailComponent implements OnInit {
  course?: Course;
  constructor(private route: ActivatedRoute, private svc: CourseService) {}
  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.svc.getCourse(id).subscribe(c => this.course = c);
  }
}
