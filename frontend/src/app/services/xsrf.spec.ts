import { HttpRequest, HttpResponse } from "@angular/common/http";
import { of } from "rxjs";
import { xsrf } from "./xsrf";

describe("session CSRF interceptor", () => {
  afterEach(() => {
    document.cookie = "XSRF-TOKEN=; Max-Age=0; path=/";
  });

  it("enables credentials and forwards the readable XSRF token to API requests", () => {
    document.cookie = "XSRF-TOKEN=test%20token; path=/";
    const request = new HttpRequest("POST", "/api/domain/accounts", {});
    const next = jasmine
      .createSpy("next")
      .and.returnValue(of(new HttpResponse({ status: 200 })));
    xsrf(request, next);
    const forwarded = next.calls.mostRecent().args[0] as HttpRequest<unknown>;
    expect(forwarded.withCredentials).toBeTrue();
    expect(forwarded.headers.get("X-XSRF-TOKEN")).toBe("test token");
  });

  it("does not modify requests outside the API", () => {
    const request = new HttpRequest("GET", "https://example.test/asset");
    const next = jasmine
      .createSpy("next")
      .and.returnValue(of(new HttpResponse({ status: 200 })));
    xsrf(request, next);
    expect(next.calls.mostRecent().args[0]).toBe(request);
    expect(request.withCredentials).toBeFalse();
  });
});
