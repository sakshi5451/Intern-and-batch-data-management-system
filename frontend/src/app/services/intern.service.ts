import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Intern } from '../models/intern.model';

@Injectable({
  providedIn: 'root'
})
export class InternService {
  private apiUrl = 'http://localhost:8080/api/interns';

  constructor(private http: HttpClient) { }

  getAllInterns(): Observable<Intern[]> {
    return this.http.get<Intern[]>(this.apiUrl);
  }

  getInternById(id: number): Observable<Intern> {
    return this.http.get<Intern>(`${this.apiUrl}/${id}`);
  }

  createIntern(intern: Intern): Observable<Intern> {
    return this.http.post<Intern>(this.apiUrl, intern);
  }

  updateIntern(id: number, intern: Intern): Observable<Intern> {
    return this.http.put<Intern>(`${this.apiUrl}/${id}`, intern);
  }

  deleteIntern(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
