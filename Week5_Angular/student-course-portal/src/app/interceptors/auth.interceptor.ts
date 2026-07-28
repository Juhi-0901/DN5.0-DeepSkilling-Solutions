import { HttpInterceptorFn } from '@angular/common/http';
import { catchError, throwError } from 'rxjs';

/** HOL 8: Functional interceptor - injects auth header, logs errors. */
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('token') || 'demo-token';
  const cloned = req.clone({ setHeaders: { Authorization: `Bearer ${token}` } });
  return next(cloned).pipe(
    catchError(err => {
      console.error(`HTTP ${err.status}: ${err.message}`);
      return throwError(() => err);
    })
  );
};
