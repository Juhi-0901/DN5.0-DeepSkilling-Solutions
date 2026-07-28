# Week 5 - Angular v20 - Student Course Portal (10 Hands-On)

A single unified Angular v20 project consolidating all 10 hands-on exercises.
Uses standalone components (Angular's modern approach - no NgModules).

## Exercise Map

| Hands-On | Topic | Files |
|----------|-------|-------|
| 1 | Setup / First component | `app.component.*`, `home.component.*` |
| 2 | Data binding + lifecycle | `home.component.ts` |
| 3 | Course Listing (ngFor, pipes, directives) | `course-list.component.*`, `pipes/discount.pipe.ts`, `pipes/highlight.directive.ts` |
| 4 | Template-driven form | `enrollment-form.component.*` |
| 5 | Reactive form + validation | `reactive-enrollment.component.*` |
| 6 | Services + DI + Routing | `services/course.service.ts`, `app.routes.ts` |
| 7 | Route Guards | `guards/auth.guard.ts` |
| 8 | HttpClient + Interceptors | `services/api.service.ts`, `interceptors/auth.interceptor.ts` |
| 9 | NgRx (store, actions, reducers, effects, selectors) | `store/*` |
| 10 | Jasmine / Karma tests | `*.spec.ts` |

## Bootstrap

```
npm install -g @angular/cli
ng new student-course-portal --routing --style=css --standalone
# copy files under src/app/ from this folder into the generated project
cd student-course-portal
npm install @ngrx/store @ngrx/effects @ngrx/entity @ngrx/router-store @ngrx/store-devtools
npm install -g json-server
ng serve
ng test
```
