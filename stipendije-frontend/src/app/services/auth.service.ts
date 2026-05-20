import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';
import { tap } from 'rxjs/operators';

export interface Student {
  id?: number;
  ime: string;
  prezime: string;
  jmbg: string;
  email: string;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  // 🔥 PROVERENO: koristi osnovni API URL (bez /studenti da ne praviš grešku)
  private apiUrl = 'http://localhost:8080/api';

  private studentSubject = new BehaviorSubject<Student | null>(null);
  student$ = this.studentSubject.asObservable();

  constructor(private http: HttpClient) {
    const saved = sessionStorage.getItem('student');
    if (saved) {
      this.studentSubject.next(JSON.parse(saved));
    }
  }

  // ======================
  // REGISTRACIJA
  // ======================
  registruj(payload: any): Observable<Student> {
    return this.http.post<Student>(
      `${this.apiUrl}/studenti/registracija`,
      payload
    );
  }

  // ======================
  // LOGIN
  // ======================
  login(email: string, lozinka: string): Observable<Student> {
    return this.http.post<Student>(
      `${this.apiUrl}/studenti/login`,
      { email, lozinka }
    ).pipe(
      tap((student) => {
        this.studentSubject.next(student);
        sessionStorage.setItem('student', JSON.stringify(student));
      })
    );
  }

  // ======================
  // ODJAVA
  // ======================
  odjava() {
    this.studentSubject.next(null);
    sessionStorage.removeItem('student');
  }

  // ======================
  // STATUS
  // ======================
  get ulogovan(): boolean {
    return this.studentSubject.value !== null;
  }

  get trenutniStudent(): Student | null {
    return this.studentSubject.value;
  }
}