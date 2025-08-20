package org.yo;

import jakarta.persistence.*;

@Entity
@Table(name = "empleados")
public class Empleado extends Persona {
    // No lleva @Id por que ya lo tiene Persona.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEmpleado;
    private int nroLegajo;
    private double sueldo;

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public int getNroLegajo() {
        return nroLegajo;
    }

    public void setNroLegajo(int nroLegajo) {
        this.nroLegajo = nroLegajo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}
