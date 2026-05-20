import { Routes } from '@angular/router';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { InternListComponent } from './components/intern-list/intern-list.component';
import { InternFormComponent } from './components/intern-form/intern-form.component';
import { BatchListComponent } from './components/batch-list/batch-list.component';
import { BatchFormComponent } from './components/batch-form/batch-form.component';

export const routes: Routes = [
  { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'interns', component: InternListComponent },
  { path: 'interns/add', component: InternFormComponent },
  { path: 'interns/edit/:id', component: InternFormComponent },
  { path: 'batches', component: BatchListComponent },
  { path: 'batches/add', component: BatchFormComponent }
];
