package com.stipendije.app.repository;

import com.stipendije.app.model.PrijavaStipendije;
import com.stipendije.app.model.PrijavaStipendije.StatusPrijave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrijavaRepository extends JpaRepository<PrijavaStipendije, Long> {

    List<PrijavaStipendije> findByStatus(StatusPrijave status);

    List<PrijavaStipendije> findByFakultet(String fakultet);

    List<PrijavaStipendije> findByPrezime(String prezime);

    Optional<PrijavaStipendije> findByEmail(String email);

    boolean existsByEmail(String email);

    // Pronalazi prijavu po JMBG
    Optional<PrijavaStipendije> findByJmbg(String jmbg);

    // Proverava da li postoji prijava sa datim JMBG
    boolean existsByJmbg(String jmbg);
}