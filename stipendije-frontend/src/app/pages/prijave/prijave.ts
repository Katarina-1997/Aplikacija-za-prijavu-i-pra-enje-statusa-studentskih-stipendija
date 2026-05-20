import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PrijavaService } from '../../services/prijava';
import { Prijava } from '../../models/prijava';

@Component({
  selector: 'app-prijave',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './prijave.html',
  styleUrls: ['./prijave.css'],
})
export class PrijaveComponent implements OnInit {

  prijave: Prijava[] = [];
  filterPrezime: string = '';
  filterFakultet: string = '';
  filterStatus: string = '';

  constructor(
    private prijavaService: PrijavaService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit() {
    this.ucitajPrijave();
  }

  ucitajPrijave() {
    this.prijavaService.getSvePrijave()
      .subscribe({
        next: (data: Prijava[]) => {
          this.prijave = data;
          this.cdr.detectChanges();
        },
        error: (err) => console.error('Greška prilikom učitavanja:', err)
      });
  }

  pretrazi() {
    this.prijavaService.pretrazi({
      prezime: this.filterPrezime,
      fakultet: this.filterFakultet,
      status: this.filterStatus
    }).subscribe({
      next: (data: Prijava[]) => {
        this.prijave = data;
        this.cdr.detectChanges();
      },
      error: (err) => console.error('Greška prilikom pretrage:', err)
    });
  }

  resetFilter() {
    this.filterPrezime = '';
    this.filterFakultet = '';
    this.filterStatus = '';
    this.ucitajPrijave();
  }

  promeniStatus(prijava: Prijava, noviStatus: string) {
    if (!prijava.id) return;
    this.prijavaService.promeniStatus(prijava.id, noviStatus)
      .subscribe({
        next: () => this.ucitajPrijave(),
        error: (err) => console.error('Greška prilikom promene statusa:', err)
      });
  }

  obrisiPrijavu(prijava: Prijava) {
    if (!prijava.id) return;
    if (!confirm('Da li ste sigurni da želite da obrišete ovu prijavu?')) return;
    this.prijavaService.obrisiPrijavu(prijava.id)
      .subscribe({
        next: () => this.ucitajPrijave(),
        error: (err) => console.error('Greška prilikom brisanja:', err)
      });
  }
}