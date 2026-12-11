package CentroMedico.MicroCompCitaMedica;

public class Entrada {

    private Long idFra;
    private String dniPaciente;
    private Long idHorario;

    public Entrada() {
    }

    public Entrada(Long idFra, String dniPaciente, Long idHorario) {
        this.idFra = idFra;
        this.dniPaciente = dniPaciente;
        this.idHorario = idHorario;
    }

    public Long getIdFra() {
        return idFra;
    }

    public void setIdFra(Long idFra) {
        this.idFra = idFra;
    }

    public String getDniPaciente() {
        return dniPaciente;
    }

    public void setDniPaciente(String dniPaciente) {
        this.dniPaciente = dniPaciente;
    }

    public Long getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(Long idHorario) {
        this.idHorario = idHorario;
    }
}