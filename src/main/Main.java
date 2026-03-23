package main;
import java.time.LocalDate;
import models.Persona;

import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;
import java.time.Period;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {


    Persona sara = new Persona("Sara", "Ruiz", new LocalDate.of(2007, 8, 22), false);
    System.out.printLN(sara);
    int edad = Period.between(sara.getFechaNacimiento(), hoy).getYears();
    System.out.printLn(sara.getNombres()+"");
}

}
