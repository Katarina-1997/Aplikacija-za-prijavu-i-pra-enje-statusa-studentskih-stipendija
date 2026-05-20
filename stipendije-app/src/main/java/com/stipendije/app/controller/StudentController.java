package com.stipendije.app.controller;

import com.stipendije.app.model.Student;
import com.stipendije.app.service.StudentService;
import com.stipendije.app.validation.JmbgValidator;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/studenti")
public class StudentController {

    private final StudentService studentService;
    
    private final JmbgValidator validator;

    public StudentController(StudentService studentService, JmbgValidator validator) {
        this.studentService = studentService;
        this.validator = validator;
    }
    
    @GetMapping
    public ResponseEntity<?> sviStudenti() {
        List<Student> studenti = studentService.sviStudenti();
        
        studenti.forEach(s -> s.setLozinka(null));
        
        return ResponseEntity.ok(studenti);
    }

    // REGISTRACIJA
    @PostMapping("/registracija")
    public ResponseEntity<?> registracija(@Valid @RequestBody Student student) {
        try {
        	boolean validanJmbg = validator.isValid(student.getJmbg(), null);
        	if(!validanJmbg) return ResponseEntity.status(400).body("Nevalidan jmbg");
            Student sacuvan = studentService.registrujStudenta(student);
            // Ne vracamo lozinku frontendu
            sacuvan.setLozinka(null);
            return ResponseEntity.ok(sacuvan);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> kredencijali) {
        try {
            String email = kredencijali.get("email");
            String lozinka = kredencijali.get("lozinka");
            Student student = studentService.loginStudenta(email, lozinka);
            student.setLozinka(null);
            return ResponseEntity.ok(student);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // BRISANJE STUDENTA
    @DeleteMapping("/{id}")
    public ResponseEntity<?> obrisi(@PathVariable Long id) {
        try {
            studentService.obrisi(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
        	return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}