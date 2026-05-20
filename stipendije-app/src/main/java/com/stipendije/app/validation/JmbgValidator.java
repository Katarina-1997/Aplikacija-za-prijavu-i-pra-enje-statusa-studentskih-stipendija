package com.stipendije.app.validation;

import org.springframework.stereotype.Component;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


@Component
public class JmbgValidator implements ConstraintValidator<ValidanJmbg, String> {

    @Override
    public boolean isValid(String jmbg, ConstraintValidatorContext context) {
        if (jmbg == null) return false;

        // ====================== //
        // 1. Provera duzine      //
        // ====================== //
        if (jmbg.length() != 13) return false;

        // ====================== //
        // 2. Sve cifre           //
        // ====================== //
        for (int i = 0; i < jmbg.length(); i++) {
            if (!Character.isDigit(jmbg.charAt(i))) return false;
        }

        // ====================== //
        // 3. Validacija datuma   //
        // ====================== //
        int dan = Integer.parseInt(jmbg.substring(0, 2));
        int mesec = Integer.parseInt(jmbg.substring(2, 4));
        int godinaKod = Integer.parseInt(jmbg.substring(4, 7));

        // Godina: 000-899 = 2000+, 900-999 = 1900+
        int godina = godinaKod >= 900 ? 1900 + godinaKod : 2000 + godinaKod;

        if (mesec < 1 || mesec > 12) return false;
        if (dan < 1 || dan > maxDana(mesec, godina)) return false;

        // ====================== //
        // 4. Validacija regiona  //
        // ====================== //
        int region = Integer.parseInt(jmbg.substring(7, 9));
        // Validni regioni za Srbiju: 70-99
        if (region < 70 || region > 99) return false;

        // ====================== //
        // 5. Validacija pola     //
        // ====================== //
        int polKod = Integer.parseInt(jmbg.substring(9, 12));
        // Mora biti 000-999
        if (polKod < 0 || polKod > 999) return false;

        // ====================== //
        // 6. Kontrolna cifra     //
        // ====================== //
        int[] weights = {7, 6, 5, 4, 3, 2, 7, 6, 5, 4, 3, 2};
        int sum = 0;

        for (int i = 0; i < 12; i++) {
            sum += (jmbg.charAt(i) - '0') * weights[i];
        }

        int kontrolnaCifra = 11 - (sum % 11);
        if (kontrolnaCifra == 10) {
            kontrolnaCifra = 0;
        }

        return kontrolnaCifra == (jmbg.charAt(12) - '0');
    }

    // ====================== //
    // Pomocna metoda         //
    // Max dana u mesecu      //
    // ====================== //
    private int maxDana(int mesec, int godina) {
        return switch (mesec) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> isPrestupnaGodina(godina) ? 29 : 28;
            default -> 0;
        };
    }

    private boolean isPrestupnaGodina(int godina) {
        return (godina % 4 == 0 && godina % 100 != 0) || (godina % 400 == 0);
    }
}