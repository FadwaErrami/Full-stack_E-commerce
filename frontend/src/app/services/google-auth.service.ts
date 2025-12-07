import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class GoogleAuthService {

  private apiUrl = 'http://localhost:8080/api/auth/google';

  constructor(private http: HttpClient) {}

  loginWithGoogle(token: string) {
    return this.http.post(this.apiUrl, { token });
  }
}
