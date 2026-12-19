import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { WeatherService, WeatherData } from '../../../../core/services/weather.service';

@Component({
  selector: 'app-weather-widget',
  standalone: true,
  imports: [CommonModule, MatCardModule, MatIconModule, MatProgressSpinnerModule],
  template: `
    <mat-card class="weather-card">
      <mat-card-content>
        @if (loading()) {
          <div class="loading">
            <mat-spinner diameter="32"></mat-spinner>
          </div>
        } @else if (weather()) {
          <div class="weather-content">
            <div class="city">📍 {{ weather()!.city }}</div>
            <div class="temp-row">
              <img [src]="weather()!.icon" [alt]="weather()!.description" class="icon" />
              <span class="temp">{{ weather()!.temp }}°C</span>
            </div>
            <div class="desc">{{ weather()!.description | titlecase }}</div>
            <div class="meta">
              💧 {{ weather()!.humidity }}% &nbsp; 💨 {{ weather()!.windSpeed }} m/s
            </div>
          </div>
        } @else {
          <div class="unavailable">Weather unavailable</div>
        }
      </mat-card-content>
    </mat-card>
  `,
  styles: [`
    .weather-card {
      min-height: 180px;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      color: white;
    }
    .loading, .unavailable {
      display: flex;
      align-items: center;
      justify-content: center;
      height: 140px;
    }
    .weather-content { padding: 8px; }
    .city { font-size: 14px; opacity: 0.9; margin-bottom: 8px; }
    .temp-row { display: flex; align-items: center; gap: 12px; }
    .icon { width: 64px; height: 64px; }
    .temp { font-size: 42px; font-weight: 600; }
    .desc { font-size: 16px; margin-top: 4px; }
    .meta { font-size: 13px; opacity: 0.85; margin-top: 8px; }
  `]
})
export class WeatherWidgetComponent implements OnInit {
  private weatherService = inject(WeatherService);

  weather = signal<WeatherData | null>(null);
  loading = signal(true);

  ngOnInit(): void {
    this.weatherService.getWeather('Mumbai').subscribe({
      next: (data) => {
        this.weather.set(data);
        this.loading.set(false);
      },
      error: () => this.loading.set(false)
    });
  }
}
