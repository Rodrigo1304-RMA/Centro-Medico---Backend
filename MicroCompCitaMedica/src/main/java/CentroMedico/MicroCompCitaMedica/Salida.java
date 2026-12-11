package CentroMedico.MicroCompCitaMedica;

import java.time.LocalDate;

public class Salida {

    private Long idCita;
    private LocalDate fechaRegistro;
    private Paciente paciente;
    private FranjaHorario franja;
    private Horario horario;
    private String estado;

    public Salida() {
    }

    public Salida(Long idCita, LocalDate fechaRegistro, Paciente paciente,
            FranjaHorario franja, Horario horario, String estado) {
        this.idCita = idCita;
        this.fechaRegistro = fechaRegistro;
        this.paciente = paciente;
        this.franja = franja;
        this.horario = horario;
        this.estado = estado;
    }

    public Long getIdCita() {
        return idCita;
    }

    public void setIdCita(Long idCita) {
        this.idCita = idCita;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public FranjaHorario getFranja() {
        return franja;
    }

    public void setFranja(FranjaHorario franja) {
        this.franja = franja;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}