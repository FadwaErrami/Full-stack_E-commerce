import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

declare const google: any;

@Component({
  selector: 'app-google-login',
  standalone: true,
  imports: [CommonModule],
  template: `<div id="googleBtn"></div>`
})
export class GoogleLoginComponent implements OnInit {
  ngOnInit(): void {
    google.accounts.id.initialize({
      client_id: '656112231208-opvep6bdabn93pa6gnt51m6q0i6rqskv.apps.googleusercontent.com',
      callback: (response: any) => this.handleGoogleLogin(response)
    });

    google.accounts.id.renderButton(
      document.getElementById('googleBtn'),
      { theme: 'outline', size: 'large' }
    );
  }

  handleGoogleLogin(response: any) {
    const token = response.credential;
    // Appel à ton service d’authentification ici
    alert('Connexion Google réussie !');
  }
}
