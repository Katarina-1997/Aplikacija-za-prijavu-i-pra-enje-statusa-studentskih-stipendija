import { ChangeDetectorRef, Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { PrijavaService } from '../../services/prijava';
import { Prijava } from '../../models/prijava';

@Component({
  selector: 'app-status',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './status.html',
  styleUrls: ['./status.css'],
})
export class StatusComponent {

  jmbg: string = '';
  prijava?: Prijava;
  greska: string = '';
  loading: boolean = false;

  constructor(
    private prijavaService: PrijavaService,
    private cdr: ChangeDetectorRef
  ) {}

  proveriStatus() {
    this.greska = '';
    this.prijava = undefined;

    const jmbgTrimmed = this.jmbg?.trim();

    if (!jmbgTrimmed) {
      this.greska = 'Molimo unesite JMBG.';
      return;
    }

    if (jmbgTrimmed.length !== 13) {
      this.greska = 'JMBG mora imati tačno 13 cifara.';
      return;
    }

    this.loading = true;

    this.prijavaService.getStatusPoJmbg(jmbgTrimmed)
      .subscribe({
        next: (p: Prijava) => {
          this.loading = false;
          this.prijava = p;
          this.cdr.detectChanges();
        },
        error: (err) => {
          this.loading = false;
          if (err.status === 404) {
            this.greska = 'Nije pronađena prijava sa unetim JMBG.';
          } else {
            this.greska = 'Greška pri učitavanju, pokušajte ponovo.';
          }
          this.cdr.detectChanges();
        }
      });
  }
}