package com.stipendije.app.service;

import com.stipendije.app.model.Student;
import com.stipendije.app.repository.StudentRepository;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    
    public List<Student> sviStudenti() {
        return studentRepository.findAll();
    }

    public StudentService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Registracija studenta
    public Student registrujStudenta(Student student) {

        // Provera duplikata po emailu
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Student sa ovim emailom vec postoji");
        }

        // Provera duplikata po JMBG
        if (studentRepository.existsByJmbg(student.getJmbg())) {
            throw new RuntimeException("Student sa ovim JMBG vec postoji");
        }

        // Enkriptovanje lozinke pre cuvanja
        student.setLozinka(passwordEncoder.encode(student.getLozinka()));

        return studentRepository.save(student);
    }

    // Login studenta
    public Student loginStudenta(String email, String lozinka) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student sa ovim emailom ne postoji"));

        if (!passwordEncoder.matches(lozinka, student.getLozinka())) {
            throw new RuntimeException("Pogresna lozinka");
        }

        return student;
    }
    
    public void obrisi(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Prijava sa ID " + id + " ne postoji");
        }
        studentRepository.deleteById(id);
    }
}