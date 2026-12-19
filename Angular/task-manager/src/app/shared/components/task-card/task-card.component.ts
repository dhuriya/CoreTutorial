import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { Task } from '../../../core/models/task.model';

@Component({
  selector: 'app-task-card',
  standalone: true,
  imports: [CommonModule, MatCardModule, MatCheckboxModule, MatIconModule, MatButtonModule],
  template: `
    <mat-card class="task-card" [class.completed]="task.completed">
      <div class="task-row">
        <mat-checkbox
          [checked]="task.completed"
          (change)="toggle.emit(task.id)">
        </mat-checkbox>

        <div class="task-content">
          <div class="task-title" [class.strike]="task.completed">
            {{ task.title }}
          </div>
          @if (task.decription) {
            <div class="task-desc">{{ task.decription }}</div>
          }
          <div class="task-meta">
            <span class="priority" [class]="'priority-' + task.priority">
              {{ task.priority | uppercase }}
            </span>
          </div>
        </div>

        <div class="task-actions">
          <button mat-icon-button (click)="edit.emit(task)" title="Edit">
            <mat-icon>edit</mat-icon>
          </button>
          <button mat-icon-button color="warn" (click)="delete.emit(task.id)" title="Delete">
            <mat-icon>delete</mat-icon>
          </button>
        </div>
      </div>
    </mat-card>
  `,
  styles: [`
    .task-card {
      margin-bottom: 12px;
      transition: opacity 0.2s;
    }
    .task-card.completed {
      opacity: 0.7;
      background: #f9f9f9;
    }
    .task-row {
      display: flex;
      align-items: center;
      gap: 12px;
      padding: 12px 16px;
    }
    .task-content {
      flex: 1;
    }
    .task-title {
      font-size: 16px;
      font-weight: 500;
    }
    .task-title.strike {
      text-decoration: line-through;
      color: #888;
    }
    .task-desc {
      font-size: 13px;
      color: #666;
      margin-top: 2px;
    }
    .task-meta {
      margin-top: 6px;
    }
    .priority {
      font-size: 11px;
      font-weight: 600;
      padding: 2px 8px;
      border-radius: 12px;
    }
    .priority-low {
      background: #e8f5e9;
      color: #2e7d32;
    }
    .priority-medium {
      background: #fff3e0;
      color: #ed6c02;
    }
    .priority-high {
      background: #ffebee;
      color: #c62828;
    }
    .task-actions {
      display: flex;
    }
  `]
})
export class TaskCardComponent {
  @Input({ required: true }) task!: Task;

  @Output() toggle = new EventEmitter<string>();
  @Output() edit = new EventEmitter<Task>();
  @Output() delete = new EventEmitter<string>();
}
