import { Component, inject, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatDialog } from '@angular/material/dialog';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { TaskService } from '../../../core/services/task.service';
import { TaskCardComponent } from '../../../shared/components/task-card/task-card.component';
import { TaskFormComponent, TaskFormData } from '../task-form/task-form.component';
import { Task } from '../../../core/models/task.model';

@Component({
  selector: 'app-task-list',
  standalone: true,
  imports: [
    CommonModule, FormsModule, MatButtonModule, MatIconModule,
    MatInputModule, MatFormFieldModule, MatSnackBarModule, TaskCardComponent
  ],
  template: `
    <div class="toolbar">
      <button mat-raised-button color="primary" (click)="openAddDialog()">
        <mat-icon>add</mat-icon> Add Task
      </button>

      <mat-form-field appearance="outline" class="search-field">
        <mat-label>Search tasks...</mat-label>
        <input matInput [(ngModel)]="searchTerm" />
        <mat-icon matSuffix>search</mat-icon>
      </mat-form-field>

      <mat-form-field appearance="outline" class="filter-field">
        <mat-label>Filter</mat-label>
        <select matNativeControl [(ngModel)]="filterStatus">
          <option value="all">All</option>
          <option value="pending">Pending</option>
          <option value="completed">Completed</option>
        </select>
      </mat-form-field>
    </div>

    @if (filteredTasks().length === 0) {
      <div class="empty-state">
        <mat-icon>inbox</mat-icon>
        <p>No tasks found. Add one to get started!</p>
      </div>
    } @else {
      @for (task of filteredTasks(); track task.id) {
        <app-task-card
          [task]="task"
          (toggle)="onToggle($event)"
          (edit)="openEditDialog(task)"
          (delete)="onDelete($event)">
        </app-task-card>
      }
    }
  `,
  styles: [`
    .toolbar {
      display: flex;
      gap: 12px;
      align-items: center;
      margin-bottom: 16px;
      flex-wrap: wrap;
    }
    .search-field { flex: 1; min-width: 200px; }
    .filter-field { width: 140px; }
    .empty-state {
      text-align: center;
      padding: 48px;
      color: #888;
    }
    .empty-state mat-icon {
      font-size: 48px;
      width: 48px;
      height: 48px;
    }
  `]
})
export class TaskListComponent {
  private taskService = inject(TaskService);
  private dialog = inject(MatDialog);
  private snackBar = inject(MatSnackBar);

  searchTerm = signal('');
  filterStatus = signal<'all' | 'pending' | 'completed'>('all');

  // Computed — auto-update jab tasks/search/filter change
  filteredTasks = computed(() => {
    let tasks = this.taskService.getTasksForCurrentUser();

    // Filter by status
    if (this.filterStatus() === 'pending') {
      tasks = tasks.filter(t => !t.completed);
    } else if (this.filterStatus() === 'completed') {
      tasks = tasks.filter(t => t.completed);
    }

    // Search by title/description
    const term = this.searchTerm().toLowerCase().trim();
    if (term) {
      tasks = tasks.filter(t =>
        t.title.toLowerCase().includes(term) ||
        t.decription.toLowerCase().includes(term)
      );
    }

    return tasks;
  });

  openAddDialog(): void {
    const dialogRef = this.dialog.open(TaskFormComponent, {
      data: {} as TaskFormData
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.taskService.addTask(result.title, result.description, result.priority);
        this.snackBar.open('Task added ✅', 'OK', { duration: 2000 });
      }
    });
  }

  openEditDialog(task: Task): void {
    const dialogRef = this.dialog.open(TaskFormComponent, {
      data: { task } as TaskFormData
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.taskService.updateTask(task.id, result);
        this.snackBar.open('Task updated ✅', 'OK', { duration: 2000 });
      }
    });
  }

  onToggle(id: string): void {
    this.taskService.toggleComplete(id);
  }

  onDelete(id: string): void {
    this.taskService.deleteTask(id);
    this.snackBar.open('Task deleted 🗑️', 'OK', { duration: 2000 });
  }
}
