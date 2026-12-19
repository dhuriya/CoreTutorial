import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { Task } from '../../../core/models/task.model';

export interface TaskFormData {
  task?: Task;  // agar edit hai toh task, warna undefined (add mode)
}

@Component({
  selector: 'app-task-form',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule, MatDialogModule,
    MatFormFieldModule, MatInputModule, MatSelectModule, MatButtonModule
  ],
  template: `
    <h2 mat-dialog-title>{{ data.task ? 'Edit Task' : 'Add New Task' }}</h2>

    <mat-dialog-content>
      <form [formGroup]="taskForm" class="form">
        <mat-form-field appearance="outline" class="full-width">
          <mat-label>Title</mat-label>
          <input matInput formControlName="title" />
          <mat-error *ngIf="taskForm.get('title')?.hasError('required')">
            Title required
          </mat-error>
        </mat-form-field>

        <mat-form-field appearance="outline" class="full-width">
          <mat-label>Description</mat-label>
          <textarea matInput formControlName="description" rows="3"></textarea>
        </mat-form-field>

        <mat-form-field appearance="outline" class="full-width">
          <mat-label>Priority</mat-label>
          <mat-select formControlName="priority">
            <mat-option value="low">Low</mat-option>
            <mat-option value="medium">Medium</mat-option>
            <mat-option value="high">High</mat-option>
          </mat-select>
        </mat-form-field>
      </form>
    </mat-dialog-content>

    <mat-dialog-actions align="end">
      <button mat-button mat-dialog-close>Cancel</button>
      <button mat-raised-button color="primary" (click)="save()">
        {{ data.task ? 'Update' : 'Add' }}
      </button>
    </mat-dialog-actions>
  `,
  styles: [`
    .form {
      display: flex;
      flex-direction: column;
      min-width: 400px;
      padding-top: 8px;
    }
    .full-width { width: 100%; margin-bottom: 8px; }
  `]
})
export class TaskFormComponent {
  private fb = inject(FormBuilder);
  private dialogRef = inject(MatDialogRef<TaskFormComponent>);
  data: TaskFormData = inject(MAT_DIALOG_DATA);

  taskForm = this.fb.group({
    title: [this.data.task?.title ?? '', Validators.required],
    description: [this.data.task?.decription ?? ''],
    priority: [this.data.task?.priority ?? 'medium', Validators.required]
  });

  save(): void {
    if (this.taskForm.invalid) return;

    const formValue = this.taskForm.value;
    const result = {
      title: formValue.title!,
      description: formValue.description ?? '',
      priority: formValue.priority as 'low' | 'medium' | 'high'
    };

    this.dialogRef.close(result);  // parent ko result bhejo
  }
}
