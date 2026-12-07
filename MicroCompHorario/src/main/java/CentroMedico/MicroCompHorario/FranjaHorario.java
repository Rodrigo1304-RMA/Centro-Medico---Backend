package CentroMedico.MicroCompHorario;

public class FranjaHorario {
    private Long idFra;
    private String horaInicio;
    private String horaFin;

    public FranjaHorario() {
    }

    public FranjaHorario(Long idFra, String horaInicio, String horaFin) {
        this.idFra = idFra;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public Long getIdFra() { 
        return idFra; 
    }
    
    public void setIdFra(Long idFra) {
        this.idFra = idFra;
    }
    
    public String getHoraInicio() { 
        return horaInicio;
    }
    
    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }
    
    public String getHoraFin() {
        return horaFin; 
    }
    
    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin; 
    }
}