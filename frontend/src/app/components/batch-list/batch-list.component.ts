import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { RouterModule } from '@angular/router';
import { BatchService } from '../../services/batch.service';
import { Batch } from '../../models/batch.model';

@Component({
  selector: 'app-batch-list',
  standalone: true,
  imports: [CommonModule, MatTableModule, MatButtonModule, RouterModule],
  templateUrl: './batch-list.component.html'
})
export class BatchListComponent implements OnInit {
  displayedColumns: string[] = ['id', 'startDate', 'endDate', 'totalInternCount'];
  dataSource: Batch[] = [];

  constructor(private batchService: BatchService) { }

  ngOnInit(): void {
    this.loadBatches();
  }

  loadBatches() {
    this.batchService.getAllBatches().subscribe({
      next: (data) => this.dataSource = data,
      error: (err) => console.error(err)
    });
  }
}
