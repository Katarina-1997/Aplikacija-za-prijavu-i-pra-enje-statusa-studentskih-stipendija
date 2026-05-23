import { Component, ChangeDetectorRef } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-pocetna',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './pocetna.html',
  styleUrls: ['./pocetna.css']
})
export class PocetnaComponent {

  // Admin modal
  prikaziModal = false;
  lozinka = '';
  greskaLozinka = '';

  // Login modal
  prikaziLogin = false;
  loginEmail = '';
  loginLozinka = '';
  loginGreska = '';

  // Registracija modal
  prikaziRegistraciju = false;
  regStudenta = { ime: '', prezime: '', jmbg: '', email: '', lozinka: '', potvrda: '' };
  regGreska = '';
  regUspeh = '';

  constructor(
    private router: Router,
    private authService: AuthService,
    private cdr: ChangeDetectorRef
  ) {}

  get ulogovan() { return this.authService.ulogovan; }

  // ====================== //
  // Login                  //
  // ====================== //
  otvoriLogin() {
    this.loginEmail = '';
    this.loginLozinka = '';
    this.loginGreska = '';
    this.prikaziLogin = true;
    this.cdr.detectChanges();
  }

  zatvoriLogin() {
    this.prikaziLogin = false;
    this.cdr.detectChanges();
  }

  login() {
    this.loginGreska = '';
    if (!this.loginEmail || !this.loginLozinka) {
      this.loginGreska = 'Unesite email i lozinku!';
      this.cdr.detectChanges();
      return;
    }
    this.authService.login(this.loginEmail, this.loginLozinka).subscribe({
      next: () => {
        this.prikaziLogin = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.loginGreska = err.status === 400 ? err.error : 'Greška pri prijavi!';
        this.cdr.detectChanges();
      }
    });
  }
  
  // ====================== //
  // Registracija           //
  // ====================== //
  otvoriRegistraciju() {
    this.regStudenta = { ime: '', prezime: '', jmbg: '', email: '', lozinka: '', potvrda: '' };
    this.regGreska = '';
    this.regUspeh = '';
    this.prikaziRegistraciju = true;
    this.cdr.detectChanges();
  }

  zatvoriRegistraciju() {
    this.prikaziRegistraciju = false;
    this.cdr.detectChanges();
  }

  registruj() {
    this.regGreska = '';
    this.regUspeh = '';

    if (this.regStudenta.jmbg.length !== 13) {
    this.regGreska = 'JMBG mora imati tačno 13 cifara!';
    this.cdr.detectChanges();
    return;
    }

    if (this.regStudenta.lozinka !== this.regStudenta.potvrda) {
      this.regGreska = 'Lozinke se ne poklapaju!';
      this.cdr.detectChanges();
      return;
    }
    if (this.regStudenta.lozinka.length < 6) {
      this.regGreska = 'Lozinka mora imati najmanje 6 karaktera!';
      this.cdr.detectChanges();
      return;
    }

    this.authService.registruj(this.regStudenta).subscribe({
      next: () => {
        this.regUspeh = 'Registracija uspešna! Možete se prijaviti.';
        setTimeout(() => {
          this.zatvoriRegistraciju();
          this.otvoriLogin();
          this.cdr.detectChanges();
        }, 2000);
      },
      error: (err) => {
        this.regGreska = err.status === 400 ? err.error : 'Greška pri registraciji!';
        this.cdr.detectChanges();
      }
    });
  }

  // ====================== //
  // Admin                  //
  // ====================== //
  izaberiAdmin() {
    this.prikaziModal = true;
    this.lozinka = '';
    this.greskaLozinka = '';
  }

  potvrdiLozinku() {
    if (this.lozinka === 'admin123') {
      this.prikaziModal = false;
      this.router.navigate(['/prijave']);
    } else {
      this.greskaLozinka = 'Pogrešna lozinka!';
    }
  }

  zatvoriModal() {
    this.prikaziModal = false;
    this.lozinka = '';
    this.greskaLozinka = '';
  }

  // ====================== //
  // Navigacija             //
  // ====================== //
  izaberiPrijavu() { this.router.navigate(['/prijava']); }
  izaberiStatus() { this.router.navigate(['/status']); }
}