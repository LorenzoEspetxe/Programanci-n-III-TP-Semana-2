package org.yo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pacientes")
public class Paciente extends Persona {
    // No lleva @Id por que ya lo tiene Persona.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPaciente;
    private int nroSocio;
    @OneToMany(mappedBy = "paciente")
    private List<Turno> listaTurnos;
    @OneToOne
    @JoinColumn(name = "id_historia_clinica")
    private HistoriaClinica historiaClinica;

    // IMPORTANTE SI SE PONEN CONSTRUCTORES:
    // El constructor por defecto es necesario para Hibernate.
    // Los id no se ponen en los constructores, porque Hibernate los genera solos.

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getNroSocio() {
        return nroSocio;
    }

    public void setNroSocio(int nroSocio) {
        this.nroSocio = nroSocio;
    }

    public List<Turno> getListaTurnos() {
        return listaTurnos;
    }

    public void setListaTurnos(List<Turno> listaTurnos) {
        this.listaTurnos = listaTurnos;
    }

    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }
}
