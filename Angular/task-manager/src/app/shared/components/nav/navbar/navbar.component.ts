
import { Component, inject } from '@angular/core';
import { CommonModule } from "@angular/common";
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { AuthService } from '../../../../core/services/auth.service';

@Component({
  selector: 'app-navbar',
  standalone:true,
  imports: [CommonModule, MatToolbarModule, MatButtonModule, MatIconModule],
  template: `<mat-toolbar color="primary" class="navbar">
      <span class="brand">🌤️ TaskMaster</span>
      <span class="spacer"></span>
      <span class="user-name">{{ authService.currentUser()?.name }}</span>
      <button mat-icon-button (click)="authService.logout()" title="Logout">
        <mat-icon>logout</mat-icon>
      </button>
    </mat-toolbar>`,
  styles: [`.navbar {
      position: sticky;
      top: 0;
      z-index: 100;
    }
    .brand {
      font-weight: 600;
      font-size: 20px;
    }
    .spacer { flex: 1 1 auto; }
    .user-name {
      margin-right: 8px;
      font-size: 14px;
    }`]
})
export class NavbarComponent {

  authService = inject(AuthService);

}
