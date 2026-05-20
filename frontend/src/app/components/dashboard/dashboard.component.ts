import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, MatCardModule, RouterModule],
  templateUrl: './dashboard.component.html',
  styles: [`
    .dashboard-cards {
      display: flex;
      gap: 20px;
      margin-top: 20px;
    }
    .card {
      width: 300px;
      cursor: pointer;
    }
  `]
})
export class DashboardComponent {
}
