package com.stipendije.app.controller;

import com.stipendije.app.model.PrijavaStipendije;
import com.stipendije.app.model.PrijavaStipendije.StatusPrijave;
import com.stipendije.app.service.PrijavaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prijave")
public class PrijavaController {

    private final PrijavaService prijavaService;

    public PrijavaController(PrijavaService prijavaService) {
        this.prijavaService = prijavaService;
    }

    // STUDENT SALJE PRIJAVU
    @PostMapping
    public ResponseEntity<?> sacuvajPrijavu(@Valid @RequestBody PrijavaStipendije prijava) {
        try {
            return ResponseEntity.ok(prijavaService.sacuvajPrijavu(prijava));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // SVE PRIJAVE + PRETRAGA ZA ADMINA
    @GetMapping
    public ResponseEntity<List<PrijavaStipendije>> svePrijave(
            @RequestParam(required = false) String prezime,
            @RequestParam(required = false) String fakultet,
            @RequestParam(required = false) StatusPrijave status) {
        return ResponseEntity.ok(prijavaService.pretrazi(prezime, fakultet, status));
    }

    // PRIJAVA PO ID
    @GetMapping("/{id}")
    public ResponseEntity<PrijavaStipendije> prijavaPoId(@PathVariable Long id) {
        return prijavaService.prijavaPoId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PROVERA STATUSA PO JMBG (za studenta)
    @GetMapping("/status/{jmbg}")
    public ResponseEntity<?> statusPoJmbg(@PathVariable String jmbg) {
        return prijavaService.prijavaPoJmbg(jmbg)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ADMIN MENJA STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<?> promeniStatus(@PathVariable Long id, @RequestParam StatusPrijave noviStatus) {
        try {
            return ResponseEntity.ok(prijavaService.promeniStatus(id, noviStatus));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // BRISANJE PRIJAVE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> obrisi(@PathVariable Long id) {
        try {
            prijavaService.obrisi(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}