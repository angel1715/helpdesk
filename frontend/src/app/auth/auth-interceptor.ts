import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('token');
  if (!token || req.url.startsWith('/api/auth/')) return next(req);  // Login va sin token
  return next(req.clone({ setHeaders: { Authorization: `Bearer ${token}` } }));
};
