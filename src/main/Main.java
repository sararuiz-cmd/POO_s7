package main;
import java.time.LocalDate;
import models.Persona;
import java.time.LocalDate;
import java.time.Period;

import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;
import java.time.Period;
import java.util.Locale;

import static java.time.LocalDate.*;

public class Main {
    public static void main(String[] args) {
        LocalDate hoy = LocalDate.now();

        Persona sara = new Persona(
                "Ruiz",
                "Sara",
                LocalDate.of(2007, 8, 22),
                false
        );
        System.out.println(sara);
        int edad = Period.between(sara.getFechaNacimiento(), hoy).getYears();
        System.out.println(sara.getNombres() + " tiene " + edad + " años");
    }
}


