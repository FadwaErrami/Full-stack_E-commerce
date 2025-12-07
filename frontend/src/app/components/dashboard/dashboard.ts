import { Component } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  template: `
    <div class="container mt-5">
      <h1>Bienvenue sur le Dashboard</h1>
      <p>Ceci est votre espace personnel.</p>
    </div>
  `,
  styles: [`
    .container {
      max-width: 800px;
    }
  `]
})
export class DashboardComponent {}
