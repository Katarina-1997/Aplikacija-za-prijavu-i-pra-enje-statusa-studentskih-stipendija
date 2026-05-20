import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Prijava } from '../../models/prijava';
import { PrijavaService } from '../../services/prijava';

@Component({
  selector: 'app-prijava',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './prijava.html',
  styleUrls: ['./prijava.css']
})
export class PrijavaComponent {

  prijava: Prijava = {
    ime: '',
    prezime: '',
    jmbg: '',
    email: '',
    telefon: '',
    fakultet: '',
    vrstaStudija: '',
    godinaStudija: null,
    prosek: null,
    statusStudenta: '',
    prviPutUpisanaGodina: false,
    sviPolozeniIspiti: false,
    prihodPorodice: null,
    brojClanovaDomacinstva: null
  };

  constructor(private prijavaService: PrijavaService) {}

  posaljiPrijavu() {
    if (!this.prijava.statusStudenta) {
      alert('Molimo izaberite status studenta!');
      return;
    }
    if (!this.prijava.vrstaStudija) {
      alert('Molimo izaberite vrstu studija!');
      return;
    }

    this.prijavaService.sacuvajPrijavu(this.prijava)
      .subscribe({
        next: () => {
          alert('Prijava uspešno poslata!');
          this.prijava = {
            ime: '',
            prezime: '',
            jmbg: '',
            email: '',
            telefon: '',
            fakultet: '',
            vrstaStudija: '',
            godinaStudija: null,
            prosek: null,
            statusStudenta: '',
            prviPutUpisanaGodina: false,
            sviPolozeniIspiti: false,
            prihodPorodice: null,
            brojClanovaDomacinstva: null
          };
        },
        error: (err) => {
          if (err.status === 400) {
            alert('Prijava sa ovim emailom već postoji!');
          } else {
            alert('Došlo je do greške, pokušajte ponovo.');
          }
        }
      });
  }
}