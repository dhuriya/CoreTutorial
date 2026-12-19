import { Component, inject, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { NavbarComponent } from '../../shared/components/nav/navbar/navbar.component';
import { WeatherWidgetComponent } from '../../shared/components/weather-widget/weather-widget/weather-widget.component';
import { TaskService } from '../../core/services/task.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    MatCardModule,
    MatIconModule,
    NavbarComponent,
    WeatherWidgetComponent
  ],
  template: `
    <app-navbar></app-navbar>

    <div class="dashboard-container">
      <h1 class="welcome">📊 Dashboard</h1>

      <div class="grid">
        <app-weather-widget></app-weather-widget>

        <mat-card class="stats-card">
          <mat-card-content>
            <div class="stats">
              <div class="stat">
                <div class="stat-value">{{ totalCount() }}</div>
                <div class="stat-label">Total Tasks</div>
              </div>
              <div class="stat">
                <div class="stat-value completed">{{ completedCount() }}</div>
                <div class="stat-label">Completed</div>
              </div>
              <div class="stat">
                <div class="stat-value pending">{{ pendingCount() }}</div>
                <div class="stat-label">Pending</div>
              </div>
            </div>
          </mat-card-content>
        </mat-card>
      </div>

      <mat-card class="placeholder-card">
        <mat-card-content>
          <p>🚧 Task list yahan aayegi — Phase 5 me banayenge</p>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`
    .dashboard-container {
      padding: 24px;
      max-width: 1200px;
      margin: 0 auto;
    }
    .welcome { margin-bottom: 24px; }
    .grid {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 24px;
      margin-bottom: 24px;
    }
    @media (max-width: 768px) {
      .grid { grid-template-columns: 1fr; }
    }
    .stats {
      display: flex;
      justify-content: space-around;
      padding: 16px 0;
    }
    .stat { text-align: center; }
    .stat-value {
      font-size: 36px;
      font-weight: 700;
    }
    .stat-value.completed { color: #2e7d32; }
    .stat-value.pending { color: #ed6c02; }
    .stat-label {
      font-size: 13px;
      color: #666;
      margin-top: 4px;
    }
    .placeholder-card {
      background: #f5f5f5;
      text-align: center;
      color: #888;
    }
  `]
})
export class DashboardComponent {
  private taskService = inject(TaskService);

  // TaskService ke computed signals directly expose
  totalCount = this.taskService.totalCount;
  completedCount = this.taskService.completedCount;
  pendingCount = this.taskService.pendingCount;
}
