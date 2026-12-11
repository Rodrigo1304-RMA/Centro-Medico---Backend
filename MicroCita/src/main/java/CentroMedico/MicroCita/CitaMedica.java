package CentroMedico.MicroCita;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class CitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;
    private Long idHorario;
    private Long idFra;
    private LocalDate fechaRegistro;
    private String dniPaciente;
    private String estado;

    public CitaMedica() {
    }

    public CitaMedica(Long idCita, Long idHorario, Long idFra, LocalDate fechaRegistro,
            String dniPaciente, String estado) {
        this.idCita = idCita;
        this.idHorario = idHorario;
        this.idFra = idFra;
        this.fechaRegistro = fechaRegistro;
        this.dniPaciente = dniPaciente;
        this.estado = estado;
    }

    public Long getIdCita() {
        return idCita;
    }

    public void setIdCita(Long idCita) {
        this.idCita = idCita;
    }

    public Long getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(Long idHorario) {
        this.idHorario = idHorario;
    }

    public Long getIdFra() {
        return idFra;
    }

    public void setIdFra(Long idFra) {
        this.idFra = idFra;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getDniPaciente() {
        return dniPaciente;
    }

    public void setDniPaciente(String dniPaciente) {
        this.dniPaciente = dniPaciente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}