import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { CourseService } from './course.service';

describe('CourseService', () => {
  let svc: CourseService;

  beforeEach(() => {
    TestBed.configureTestingModule({ imports: [HttpClientTestingModule] });
    svc = TestBed.inject(CourseService);
  });

  it('returns mock courses', done => {
    svc.getCourses().subscribe(cs => {
      expect(cs.length).toBeGreaterThan(0);
      expect(cs[0].code).toBeDefined();
      done();
    });
  });

  it('finds one by id', done => {
    svc.getCourse(1).subscribe(c => {
      expect(c).toBeTruthy();
      expect(c!.id).toBe(1);
      done();
    });
  });
});
