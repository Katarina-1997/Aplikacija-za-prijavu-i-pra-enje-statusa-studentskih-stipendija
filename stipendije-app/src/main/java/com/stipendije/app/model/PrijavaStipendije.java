package com.stipendije.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.stipendije.app.validation.ValidanJmbg;
import java.time.LocalDate;

@Entity
public class PrijavaStipendije {

    // ====================== //
    // Enumeracije            //
    // ====================== //

    public enum StatusPrijave {
        PRIHVACENA, ODBIJENA
    }

    public enum StatusStudenta {
        REDOVAN, VANREDAN
    }

    public enum VrstaStudija {
        OSNOVNE, MASTER, DOKTORSKE
    }

    // ====================== //
    // Polja                  //
    // ====================== //

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false)
    private Long id;

    @NotBlank(message = "Ime je obavezno")
    private String ime;

    @NotBlank(message = "Prezime je obavezno")
    private String prezime;

    @ValidanJmbg
    private String jmbg;

    @NotBlank(message = "Email je obavezan")
    @Email(message = "Email nije ispravnog formata")
    private String email;

    @NotBlank(message = "Telefon je obavezan")
    private String telefon;

    @NotBlank(message = "Fakultet je obavezan")
    private String fakultet;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Vrsta studija je obavezna")
    private VrstaStudija vrstaStudija;

    @Min(value = 1, message = "Godina studija mora biti najmanje 1")
    @Max(value = 4, message = "Godina studija ne moze biti veca od 4")
    private int godinaStudija;

    @DecimalMin(value = "6.0", message = "Prosek mora biti najmanje 6.0")
    @DecimalMax(value = "10.0", message = "Prosek ne moze biti veci od 10.0")
    private double prosek;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Status studenta je obavezan")
    private StatusStudenta statusStudenta;

    private boolean prviPutUpisanaGodina;
    private boolean sviPolozeniIspiti;

    @DecimalMin(value = "0.0", message = "Prihod ne moze biti negativan")
    private double prihodPorodice;

    @Min(value = 1, message = "Broj clanova domacinstva mora biti najmanje 1")
    private int brojClanovaDomacinstva;

    @Enumerated(EnumType.STRING)
    private StatusPrijave status;

    @Column(updatable = false)
    private LocalDate datumPrijave = LocalDate.now();

    // ====================== //
    // Konstruktori           //
    // ====================== //

    public PrijavaStipendije() {
    }

    // ====================== //
    // Getteri i Setteri      //
    // ====================== //

    public Long getId() { return id; }

    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }

    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }

    public String getJmbg() { return jmbg; }
    public void setJmbg(String jmbg) { this.jmbg = jmbg; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public String getFakultet() { return fakultet; }
    public void setFakultet(String fakultet) { this.fakultet = fakultet; }

    public VrstaStudija getVrstaStudija() { return vrstaStudija; }
    public void setVrstaStudija(VrstaStudija vrstaStudija) { this.vrstaStudija = vrstaStudija; }

    public int getGodinaStudija() { return godinaStudija; }
    public void setGodinaStudija(int godinaStudija) { this.godinaStudija = godinaStudija; }

    public double getProsek() { return prosek; }
    public void setProsek(double prosek) { this.prosek = prosek; }

    public StatusStudenta getStatusStudenta() { return statusStudenta; }
    public void setStatusStudenta(StatusStudenta statusStudenta) { this.statusStudenta = statusStudenta; }

    public boolean isPrviPutUpisanaGodina() { return prviPutUpisanaGodina; }
    public void setPrviPutUpisanaGodina(boolean prviPutUpisanaGodina) { this.prviPutUpisanaGodina = prviPutUpisanaGodina; }

    public boolean isSviPolozeniIspiti() { return sviPolozeniIspiti; }
    public void setSviPolozeniIspiti(boolean sviPolozeniIspiti) { this.sviPolozeniIspiti = sviPolozeniIspiti; }

    public double getPrihodPorodice() { return prihodPorodice; }
    public void setPrihodPorodice(double prihodPorodice) { this.prihodPorodice = prihodPorodice; }

    public int getBrojClanovaDomacinstva() { return brojClanovaDomacinstva; }
    public void setBrojClanovaDomacinstva(int brojClanovaDomacinstva) { this.brojClanovaDomacinstva = brojClanovaDomacinstva; }

    public StatusPrijave getStatus() { return status; }
    public void setStatus(StatusPrijave status) { this.status = status; }

    public LocalDate getDatumPrijave() { return datumPrijave; }
    public void setDatumPrijave(LocalDate datumPrijave) { this.datumPrijave = datumPrijave; }
}