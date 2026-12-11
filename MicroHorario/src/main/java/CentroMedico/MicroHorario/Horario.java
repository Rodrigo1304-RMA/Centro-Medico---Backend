package CentroMedico.MicroHorario;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHor;
    private String fecha;
    private String consultorio;
    private String est;
    private Long idMed;
    private Long idEmp;
    private int totalMinutos;
    private String esp;

    public Horario() {
    }

    public Horario(Long idHor, String fecha, String consultorio, String est, Long idMed, Long idEmp, int totalMinutos, String esp) {
        this.idHor = idHor;
        this.fecha = fecha;
        this.consultorio = consultorio;
        this.est = est;
        this.idMed = idMed;
        this.idEmp = idEmp;
        this.totalMinutos = totalMinutos;
        this.esp= esp;
    }

    public Long getIdHor() {
        return idHor;
    }

    public void setIdHor(Long idHor) {
        this.idHor = idHor;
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

    public Long getIdMed() {
        return idMed;
    }

    public void setIdMed(Long idMed) {
        this.idMed = idMed;
    }

    public Long getIdEmp() {
        return idEmp;
    }

    public void setIdEmp(Long idEmp) {
        this.idEmp = idEmp;
    }

    public int getTotalMinutos() {
        return totalMinutos;
    }

    public void setTotalMinutos(int totalMinutos) {
        this.totalMinutos = totalMinutos;
    }
    
    public String getEsp() {
        return esp;
    }
    
    public void setEsp(String esp) {
        this.esp = esp;
    }
}