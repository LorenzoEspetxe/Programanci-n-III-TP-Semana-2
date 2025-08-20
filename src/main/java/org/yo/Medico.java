package org.yo;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "medicos")
public class Medico extends Persona {
    // No lleva @Id por que ya lo tiene Persona.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMedico;
    private int matricula;
    private long celular;

    @ManyToMany(cascade = CascadeType.ALL) // Unidireccional, Medico ve Especialidad.
    // Como un medico puede tener varias especialidades, y una especialidad varios medicos, necesitamos tabla intermedia.
    @JoinTable(
            name = "medico_especialidad",
            joinColumns = @JoinColumn(name = "id_medico"),
            inverseJoinColumns = @JoinColumn(name = "id_especialidad")
    )
    private List<Especialidad> especialidades;
    @OneToMany(mappedBy = "medico")
    private List<Turno> turnos;

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public long getCelular() {
        return celular;
    }

    public void setCelular(long celular) {
        this.celular = celular;
    }

    public List<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<Especialidad> especialidades) {
        this.especialidades = especialidades;
    }

    public List<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(List<Turno> turnos) {
        this.turnos = turnos;
    }
}
