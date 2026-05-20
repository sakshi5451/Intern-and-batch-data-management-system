import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableModule, MatTableDataSource } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { RouterModule } from '@angular/router';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { InternService } from '../../services/intern.service';
import { Intern } from '../../models/intern.model';

@Component({
  selector: 'app-intern-list',
  standalone: true,
  imports: [
    CommonModule, MatTableModule, MatButtonModule, MatIconModule, RouterModule,
    MatPaginatorModule, MatSortModule, MatInputModule, MatFormFieldModule
  ],
  templateUrl: './intern-list.component.html'
})
export class InternListComponent implements OnInit {
  displayedColumns: string[] = ['internId', 'name', 'email', 'mobile', 'idCardType', 'joiningDate', 'actions'];
  dataSource!: MatTableDataSource<Intern>;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private internService: InternService) { }

  ngOnInit(): void {
    this.loadInterns();
  }

  loadInterns() {
    this.internService.getAllInterns().subscribe({
      next: (data) => {
        this.dataSource = new MatTableDataSource(data);
        this.dataSource.paginator = this.paginator;
        this.dataSource.sort = this.sort;
      },
      error: (err) => console.error(err)
    });
  }

  applyFilter(event: Event) {
    const filterValue = (event.target as HTMLInputElement).value;
    this.dataSource.filter = filterValue.trim().toLowerCase();

    if (this.dataSource.paginator) {
      this.dataSource.paginator.firstPage();
    }
  }

  deleteIntern(id: number) {
    if(confirm('Are you sure to delete this intern?')) {
      this.internService.deleteIntern(id).subscribe({
        next: () => this.loadInterns(),
        error: (err) => console.error(err)
      });
    }
  }
}
