import { Routes } from '@angular/router';
import { PocetnaComponent } from './pages/pocetna/pocetna';
import { PrijavaComponent } from './pages/prijava/prijava';
import { PrijaveComponent } from './pages/prijave/prijave';
import { StatusComponent } from './pages/status/status';

export const routes: Routes = [
  { path: '', component: PocetnaComponent },
  { path: 'prijava', component: PrijavaComponent },
  { path: 'prijave', component: PrijaveComponent },
  { path: 'status', component: StatusComponent }
];
