import { createAction, props } from '@ngrx/store';
import { Course } from '../models/course.model';

export const loadCourses         = createAction('[Courses] Load');
export const loadCoursesSuccess  = createAction('[Courses] Load Success', props<{ courses: Course[] }>());
export const loadCoursesFailure  = createAction('[Courses] Load Failure', props<{ error: string }>());
export const selectCourse        = createAction('[Courses] Select', props<{ id: number }>());
