import { Component, signal } from "@angular/core";
import { CommonModule } from "@angular/common";
import { FormsModule } from "@angular/forms";
import { HttpClient } from "@angular/common/http";
import { models, ModelDefinition } from "../models/model";
import { environment } from "../../environments/environment";

@Component({
  selector: "app-root",
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: ` <main>
    <h1>Application</h1>
    <section *ngIf="!user()">
      <h2>Sign in</h2>
      <label>Username <input [(ngModel)]="username" /></label>
      <label>Password <input type="password" [(ngModel)]="password" /></label>
      <button (click)="login()">Sign in</button>
    </section>
    <section *ngIf="user()">
      <button (click)="logout()">Sign out</button>
      <nav>
        <button *ngFor="let item of models" (click)="select(item)">
          {{ item.name }}
        </button>
      </nav>
      <section *ngIf="selected()">
        <h2>{{ selected()?.name }}</h2>
        <button (click)="newRecord()">New</button>
        <ul>
          <li *ngFor="let row of rows()">
            <button (click)="edit(row)">{{ row | json }}</button>
          </li>
        </ul>
        <form *ngIf="editing()" (ngSubmit)="save()">
          <ng-container *ngFor="let field of selected()?.fields">
            <label *ngIf="field.writable"
              >{{ field.label }}
              <input [name]="field.name" [(ngModel)]="draft()[field.name]"
            /></label> </ng-container
          ><button type="submit">Save</button>
        </form>
      </section>
    </section>
    <p role="alert">{{ error() }}</p>
  </main>`,
})
export class AppComponent {
  readonly models = models;
  readonly user = signal("");
  readonly selected = signal<ModelDefinition | null>(null);
  readonly rows = signal<Record<string, any>[]>([]);
  readonly editing = signal(false);
  readonly draft = signal<Record<string, any>>({});
  readonly error = signal("");
  username = "";
  password = "";
  constructor(private readonly http: HttpClient) {
    this.http
      .get<{ username: string }>(environment.apiBase + "/auth/current-user")
      .subscribe({ next: (v) => this.user.set(v.username), error: () => {} });
  }
  login() {
    this.http
      .post<{ username: string }>(environment.apiBase + "/auth/login", {
        username: this.username,
        password: this.password,
      })
      .subscribe({
        next: (v) => {
          this.user.set(v.username);
          this.error.set("");
          this.password = "";
        },
        error: () => this.error.set("Sign in failed"),
      });
  }
  logout() {
    this.http.post(environment.apiBase + "/auth/logout", {}).subscribe({
      next: () => {
        this.user.set("");
        this.selected.set(null);
      },
      error: () => this.error.set("Sign out failed"),
    });
  }
  select(item: ModelDefinition) {
    this.selected.set(item);
    this.editing.set(false);
    this.http
      .get<Record<string, any>[]>(environment.apiBase + "/domain/" + item.route)
      .subscribe({
        next: (rows) => this.rows.set(rows),
        error: () => this.error.set("Unable to load records"),
      });
  }
  newRecord() {
    this.draft.set({});
    this.editing.set(true);
  }
  edit(row: Record<string, any>) {
    this.draft.set({ ...row });
    this.editing.set(true);
  }
  save() {
    const item = this.selected();
    if (!item) return;
    const draft = { ...this.draft() };
    const link = draft["_links"]?.self;
    delete draft["_links"];
    const request = link
      ? this.http.put(link, draft)
      : this.http.post(environment.apiBase + "/domain/" + item.route, draft);
    request.subscribe({
      next: () => {
        this.editing.set(false);
        this.select(item);
      },
      error: () => this.error.set("Unable to save record"),
    });
  }
}
