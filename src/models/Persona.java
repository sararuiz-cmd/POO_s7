package models;

import java.time.LocalDate;

/**
 * Clase Persona
 */

public class Persona {
    /**
     * Atributos: nombre, apellidos, fecha nacimiento. sexo
     */
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private boolean sexo;
    /**
     * Constructore
     */
    public Persona() {
    }

    public Persona(String apellidos, String nombres, boolean sexo, LocalDate fechaNacimiento) {
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
    }
    /**
     * Getters setters
     */
    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public boolean isSexo() {
        return sexo;
    }

    public void setSexo(boolean sexo) {
        this.sexo = sexo;
    }
    /**
     * To string
     */
    @Override
    public String toString() {
        return "Persona{" +
                "nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", sexo=" + sexo +
                '}';
    }
}
