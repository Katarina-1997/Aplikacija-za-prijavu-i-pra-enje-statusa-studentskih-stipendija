package com.stipendije.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false)
    private Long id;

    @NotBlank(message = "Ime je obavezno")
    private String ime;

    @NotBlank(message = "Prezime je obavezno")
    private String prezime;

    @NotBlank(message = "JMBG je obavezan")
    @Size(min = 13, max = 13, message = "JMBG mora imati tacno 13 cifara")
    private String jmbg;

    @NotBlank(message = "Email je obavezan")
    @Email(message = "Email nije ispravnog formata")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Lozinka je obavezna")
    @Size(min = 6, message = "Lozinka mora imati najmanje 6 karaktera")
    private String lozinka;

    // ====================== //
    // Konstruktori           //
    // ====================== //

    public Student() {}

    public Student(String ime, String prezime, String jmbg, String email, String lozinka) {
        this.ime = ime;
        this.prezime = prezime;
        this.jmbg = jmbg;
        this.email = email;
        this.lozinka = lozinka;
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

    public String getLozinka() { return lozinka; }
    public void setLozinka(String lozinka) { this.lozinka = lozinka; }
}