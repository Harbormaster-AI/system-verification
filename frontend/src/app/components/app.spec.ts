import { provideHttpClient } from "@angular/common/http";
import {
  HttpTestingController,
  provideHttpClientTesting,
} from "@angular/common/http/testing";
import { provideZonelessChangeDetection } from "@angular/core";
import { TestBed } from "@angular/core/testing";
import { AppComponent } from "./app";

describe("Fullstack application", () => {
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AppComponent],
      providers: [
        provideZonelessChangeDetection(),
        provideHttpClient(),
        provideHttpClientTesting(),
      ],
    });
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  it("restores the session and exposes the model list", () => {
    const fixture = TestBed.createComponent(AppComponent);
    fixture.detectChanges();
    http.expectOne("/api/auth/current-user").flush({ username: "owner" });
    expect(fixture.componentInstance.user()).toBe("owner");
    expect(Array.isArray(fixture.componentInstance.models)).toBeTrue();
  });

  it("signs in with the configured endpoint and clears the password", () => {
    const fixture = TestBed.createComponent(AppComponent);
    fixture.detectChanges();
    http
      .expectOne("/api/auth/current-user")
      .flush({}, { status: 401, statusText: "Unauthorized" });
    fixture.componentInstance.username = "owner";
    fixture.componentInstance.password = "secret";
    fixture.componentInstance.login();
    const request = http.expectOne("/api/auth/login");
    expect(request.request.body).toEqual({
      username: "owner",
      password: "secret",
    });
    request.flush({ username: "owner" });
    expect(fixture.componentInstance.user()).toBe("owner");
    expect(fixture.componentInstance.password).toBe("");
  });
});
