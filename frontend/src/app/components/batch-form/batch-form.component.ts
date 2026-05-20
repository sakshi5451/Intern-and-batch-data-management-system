import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { BatchService } from '../../services/batch.service';
import { Batch } from '../../models/batch.model';

@Component({
  selector: 'app-batch-form',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule, RouterModule,
    MatFormFieldModule, MatInputModule, MatButtonModule,
    MatDatepickerModule, MatNativeDateModule
  ],
  templateUrl: './batch-form.component.html'
})
export class BatchFormComponent implements OnInit {
  batchForm!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private batchService: BatchService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.batchForm = this.fb.group({
      startDate: ['', Validators.required]
    });
  }

  onSubmit() {
    if (this.batchForm.valid) {
      const batchData: Batch = this.batchForm.value;
      this.batchService.createBatch(batchData).subscribe({
        next: () => this.router.navigate(['/batches']),
        error: (err) => console.error(err)
      });
    }
  }
}
