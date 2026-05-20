export interface Prijava {

  id?: number;

  // Licni podaci
  ime: string;
  prezime: string;
  jmbg: string;
  email: string;
  telefon: string;

  // Podaci o studiranju
  fakultet: string;
  vrstaStudija: string;
  godinaStudija:  number | null;
  prosek: number | null;

  statusStudenta: string;

  prviPutUpisanaGodina: boolean;
  sviPolozeniIspiti: boolean;

  // Finansijski podaci
  prihodPorodice: number | null;
  brojClanovaDomacinstva: number | null;

  // backend polja
  status?: string;
  datumPrijave?: string;
}