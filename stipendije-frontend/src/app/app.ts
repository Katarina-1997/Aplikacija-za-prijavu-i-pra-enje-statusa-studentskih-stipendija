import { Component, ChangeDetectorRef } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from './services/auth.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class AppComponent {

  prikaziMeni = false;

  constructor(
    private authService: AuthService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  get ulogovan() { return this.authService.ulogovan; }
  get trenutniStudent() { return this.authService.trenutniStudent; }

  idNaPocetnu() { this.router.navigate(['/']); }

  toggleMeni() {
    this.prikaziMeni = !this.prikaziMeni;
    this.cdr.detectChanges();
  }

  odjava() {
    this.authService.odjava();
    this.prikaziMeni = false;
    this.router.navigate(['/']);
    this.cdr.detectChanges();
  }
}