package com.stipendije.app.service;

import com.stipendije.app.model.PrijavaStipendije;
import com.stipendije.app.model.PrijavaStipendije.StatusPrijave;
import com.stipendije.app.model.PrijavaStipendije.StatusStudenta;
import com.stipendije.app.repository.PrijavaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PrijavaService {

    private final PrijavaRepository prijavaRepository;

    public PrijavaService(PrijavaRepository prijavaRepository) {
        this.prijavaRepository = prijavaRepository;
    }

    // Cuva prijavu i automatski odlucuje o statusu
    public PrijavaStipendije sacuvajPrijavu(PrijavaStipendije prijava) {
        if (prijavaRepository.existsByEmail(prijava.getEmail())) {
            throw new RuntimeException("Prijava sa ovim emailom vec postoji");
        }
        if (prijavaRepository.existsByJmbg(prijava.getJmbg())) {
            throw new RuntimeException("Prijava sa ovim JMBG vec postoji");
        }
        prijava.setStatus(odrediStatus(prijava));
        return prijavaRepository.save(prijava);
    }

    // Logika odlucivanja
    private StatusPrijave odrediStatus(PrijavaStipendije prijava) {
        if (prijava.getProsek() >= 8.5
                && prijava.getStatusStudenta() == StatusStudenta.REDOVAN
                && prijava.isSviPolozeniIspiti()
                && prijava.isPrviPutUpisanaGodina()) {
            return StatusPrijave.PRIHVACENA;
        }
        return StatusPrijave.ODBIJENA;
    }

    // Vraca sve prijave
    public List<PrijavaStipendije> svePrijave() {
        return prijavaRepository.findAll();
    }

    // Pretraga za admina
    public List<PrijavaStipendije> pretrazi(String prezime, String fakultet, StatusPrijave status) {
        if (prezime != null && !prezime.isBlank()) {
            return prijavaRepository.findByPrezime(prezime);
        }
        if (fakultet != null && !fakultet.isBlank()) {
            return prijavaRepository.findByFakultet(fakultet);
        }
        if (status != null) {
            return prijavaRepository.findByStatus(status);
        }
        return prijavaRepository.findAll();
    }

    // Vraca prijavu po ID
    public Optional<PrijavaStipendije> prijavaPoId(Long id) {
        return prijavaRepository.findById(id);
    }

    // Vraca prijavu po emailu
    public Optional<PrijavaStipendije> prijavaPoEmailu(String email) {
        return prijavaRepository.findByEmail(email);
    }

    // Vraca prijavu po JMBG
    public Optional<PrijavaStipendije> prijavaPoJmbg(String jmbg) {
        return prijavaRepository.findByJmbg(jmbg);
    }

    // Admin menja status
    public PrijavaStipendije promeniStatus(Long id, StatusPrijave noviStatus) {
        PrijavaStipendije prijava = prijavaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prijava sa ID " + id + " ne postoji"));
        prijava.setStatus(noviStatus);
        return prijavaRepository.save(prijava);
    }

    // Brise prijavu
    public void obrisi(Long id) {
        if (!prijavaRepository.existsById(id)) {
            throw new RuntimeException("Prijava sa ID " + id + " ne postoji");
        }
        prijavaRepository.deleteById(id);
    }
}