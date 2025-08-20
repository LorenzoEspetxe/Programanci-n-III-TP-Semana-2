package org.yo;

import jakarta.persistence.*;

@Entity // Le dice a Hibernate que esta clase debe ser una Tabla en la DB
@Table(name = "personas") // personas será el nombre en la DB
@Inheritance(strategy = InheritanceType.JOINED) // indica que cada clase en la herencia tendrá su tabla y se uniran con joins por su PK para hacer el objeto entero.

public abstract class Persona { // opto por hacerla abstracta
    @Id // PK de la entidad, todas las entidades deben tenerla.
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Configura que la DB aumente el valor de la PK para cada nuevo registro.
    private int idPersona;
    private String nombre;
    private String apellido;
    private long dni;

    //CascadeType.ALL: incluye todos los tipos de cascada: PERSIST, MERGE, REMOVE, REFRESH, and DETACH.
    // Significa que cualquier operación que realices sobre la entidad padre se aplicará automáticamente a la entidad hija asociada.
    @OneToOne(cascade = CascadeType.ALL) // Relacion 1 a 1, generalmente se ponen en la clase "propietaria"
    @JoinColumn(name = "id_domicilio") // Tambien en la clase "propietaria", indica que id_domicilio es la FK, haciendo referencia a la PK de domicilios.
    private Domicilio domicilio;

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public long getDni() {
        return dni;
    }

    public void setDni(long dni) {
        this.dni = dni;
    }

    public Domicilio getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio) {
        this.domicilio = domicilio;
    }
}
