package CentroMedico.MicroCompHorario;

public class Entrada {
    private Long idEmp;
    private Long idMed;
    private Long idFra;
    private String fecha;
    private String consultorio;
    private String est;

    public Entrada() {
    }

    public Entrada(Long idEmp, Long idMed, Long idFra, String fecha, String consultorio, String est) {
        this.idEmp = idEmp;
        this.idMed = idMed;
        this.idFra = idFra;
        this.fecha = fecha;
        this.consultorio = consultorio;
        this.est = est;
    }

    public Long getIdEmp() { 
        return idEmp;
    }
    
    public void setIdEmp(Long idEmp) { 
        this.idEmp = idEmp; 
    }
    
    public Long getIdMed() { 
        return idMed;
    }
    
    public void setIdMed(Long idMed) { 
        this.idMed = idMed; 
    }
    
    public Long getIdFra() { 
        return idFra; 
    }
    
    public void setIdFra(Long idFra) {
        this.idFra = idFra; 
    }
    
    public String getFecha() {
        return fecha;
    }
    
    public void setFecha(String fecha) { 
        this.fecha = fecha;
    }
    
    public String getConsultorio() {
        return consultorio; 
    }
    
    public void setConsultorio(String consultorio) { 
        this.consultorio = consultorio;
    }
    
    public String getEst() {
        return est;
    }
    
    public void setEst(String est) {
        this.est = est; 
    }
}