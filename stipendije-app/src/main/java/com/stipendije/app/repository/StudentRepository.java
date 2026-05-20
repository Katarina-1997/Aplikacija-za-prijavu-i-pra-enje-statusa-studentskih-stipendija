package com.stipendije.app.repository;

import com.stipendije.app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Pronalazi studenta po emailu
    Optional<Student> findByEmail(String email);

    // Pronalazi studenta po JMBG
    Optional<Student> findByJmbg(String jmbg);

    // Provera da li postoji student sa emailom
    boolean existsByEmail(String email);

    // Provera da li postoji student sa JMBG
    boolean existsByJmbg(String jmbg);
}
