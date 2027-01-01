import { HttpInterceptorFn } from "@angular/common/http";
import { environment } from "../../environments/environment";

export const xsrf: HttpInterceptorFn = (request, next) => {
  if (!request.url.startsWith(environment.apiBase + "/")) return next(request);
  const token = document.cookie
    .split("; ")
    .find((cookie) => cookie.startsWith("XSRF-TOKEN="))
    ?.split("=")[1];
  return next(
    request.clone({
      withCredentials: true,
      setHeaders: token ? { "X-XSRF-TOKEN": decodeURIComponent(token) } : {},
    }),
  );
};
