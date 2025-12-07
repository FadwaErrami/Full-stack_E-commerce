import { Component, signal } from '@angular/core';
import { LoginComponent } from './components/login/login';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [LoginComponent],
  template: `
    <div class="app-container">
      <app-login></app-login>
    </div>
  `,
  styleUrls: ['./app.scss'] // si tu as des styles globaux
})
export class App {
  protected readonly title = signal('frontend');
}
