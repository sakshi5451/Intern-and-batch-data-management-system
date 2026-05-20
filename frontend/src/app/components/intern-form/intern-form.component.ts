import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { InternService } from '../../services/intern.service';
import { BatchService } from '../../services/batch.service';
import { Batch } from '../../models/batch.model';
import { Intern } from '../../models/intern.model';

@Component({
  selector: 'app-intern-form',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule, RouterModule,
    MatFormFieldModule, MatInputModule, MatSelectModule, 
    MatButtonModule, MatDatepickerModule, MatNativeDateModule
  ],
  templateUrl: './intern-form.component.html'
})
export class InternFormComponent implements OnInit {
  internForm!: FormGroup;
  batches: Batch[] = [];
  isEditMode = false;
  internId!: number;

  constructor(
    private fb: FormBuilder,
    private internService: InternService,
    private batchService: BatchService,
    private router: Router,
    private route: ActivatedRoute
  ) { }

  ngOnInit(): void {
    this.initForm();
    this.loadBatches();
    
    this.route.params.subscribe(params => {
      if (params['id']) {
        this.isEditMode = true;
        this.internId = +params['id'];
        this.loadInternData();
      }
    });
  }

  initForm() {
    this.internForm = this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      mobile: ['', [Validators.required, Validators.pattern('^[0-9]{10}$')]],
      idCardType: ['', Validators.required],
      joiningDate: ['', Validators.required],
      batchId: ['', Validators.required]
    });
  }

  loadBatches() {
    this.batchService.getAllBatches().subscribe({
      next: (data) => this.batches = data,
      error: (err) => console.error(err)
    });
  }

  loadInternData() {
    this.internService.getInternById(this.internId).subscribe({
      next: (data) => {
        this.internForm.patchValue({
          name: data.name,
          email: data.email,
          mobile: data.mobile,
          idCardType: data.idCardType,
          joiningDate: data.joiningDate,
          batchId: data.batchId
        });
      },
      error: (err) => console.error(err)
    });
  }

  onSubmit() {
    if (this.internForm.valid) {
      const internData: Intern = this.internForm.value;
      if (this.isEditMode) {
        this.internService.updateIntern(this.internId, internData).subscribe({
          next: () => this.router.navigate(['/interns']),
          error: (err) => console.error(err)
        });
      } else {
        this.internService.createIntern(internData).subscribe({
          next: () => this.router.navigate(['/interns']),
          error: (err) => console.error(err)
        });
      }
    }
  }
}
