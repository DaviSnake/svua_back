import { Component, inject } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  email = '';
  password = '';

  authService = inject(AuthService)
  router = inject(Router);

  login() {
    this.authService.login({
      email: this.email,
      password: this.password
    }).subscribe({
      next: (res) => {
        this.authService.guardarToken(res.accessToken);
        this.authService.guardarRefreshToken(res.refreshToken);
        this.authService.setUserFromToken(); // 🔥
        this.authService.startRefreshTimer();
        this.router.navigateByUrl('/inicio');
      },
      error: () => {
        alert("Credenciales incorrectas");
      }
    });
  }

}
