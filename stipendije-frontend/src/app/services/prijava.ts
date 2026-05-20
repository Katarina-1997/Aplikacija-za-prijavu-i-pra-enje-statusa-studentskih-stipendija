import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Prijava } from '../models/prijava';

@Injectable({
  providedIn: 'root'
})
export class PrijavaService {

  private apiUrl = 'http://localhost:8080/api/prijave';

  private adminHeaders = new HttpHeaders({
    'Authorization': 'Basic YWRtaW46YWRtaW4xMjM='
  });

  private adminOptions = {
    headers: this.adminHeaders,
    withCredentials: true
  };

  constructor(private http: HttpClient) {}

  // Slanje prijave (student)
  sacuvajPrijavu(prijava: Prijava): Observable<Prijava> {
    return this.http.post<Prijava>(this.apiUrl, prijava);
  }

  // Provera statusa po JMBG (student)
  getStatusPoJmbg(jmbg: string): Observable<Prijava> {
    return this.http.get<Prijava>(`${this.apiUrl}/status/${jmbg}`);
  }

  // Sve prijave (admin)
  getSvePrijave(): Observable<Prijava[]> {
    return this.http.get<Prijava[]>(this.apiUrl, this.adminOptions);
  }

  // Pretraga za admina
  pretrazi(filter: { prezime?: string, fakultet?: string, status?: string }): Observable<Prijava[]> {
    let params = new HttpParams();
    if (filter.prezime) params = params.set('prezime', filter.prezime);
    if (filter.fakultet) params = params.set('fakultet', filter.fakultet);
    if (filter.status) params = params.set('status', filter.status);
    return this.http.get<Prijava[]>(this.apiUrl, { ...this.adminOptions, params });
  }

  // Jedna prijava (admin)
  getPrijava(id: number): Observable<Prijava> {
    return this.http.get<Prijava>(`${this.apiUrl}/${id}`, this.adminOptions);
  }

  // Admin menja status
  promeniStatus(id: number, noviStatus: string): Observable<Prijava> {
    return this.http.put<Prijava>(
      `${this.apiUrl}/${id}/status?noviStatus=${noviStatus}`,
      {},
      this.adminOptions
    );
  }

  // Brisanje prijave (admin)
  obrisiPrijavu(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`, this.adminOptions);
  }
}