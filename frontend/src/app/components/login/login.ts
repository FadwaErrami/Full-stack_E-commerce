import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router'; // <-- Ajouter RouterModule
import { AuthService } from '../../services/auth.service';
import { GoogleLoginComponent } from '../google-login/google-login';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [
    CommonModule, 
    FormsModule, 
    GoogleLoginComponent,
    RouterModule 
  ],
  templateUrl: './login.html', // 
  styleUrls: ['./login.scss']
})
export class LoginComponent {
  email = '';
  password = '';
  error = '';

  constructor(
    private authService: AuthService, 
    private router: Router
  ) {}

  login() {
    this.error = '';
    this.authService.login({ 
      email: this.email, 
      password: this.password 
    }).subscribe({
      next: (res) => {
        if (res.token) {
          this.authService.saveToken(res.token);
          this.router.navigate(['/dashboard']);
        }
      },
      error: (err) => {
        this.error = err.error?.error || 'Login failed';
      }
    });
  }
}