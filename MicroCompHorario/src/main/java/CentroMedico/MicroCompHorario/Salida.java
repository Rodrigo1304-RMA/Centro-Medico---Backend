package CentroMedico.MicroCompHorario;

import java.util.List;

public class Salida {
    private String fecha;
    private String consultorio;
    private Medico medico;
    private Empleado empleado;
    private List<Linea> franjas;
    private int totalMinutos;

    public Salida() {
    }

    public Salida(String fecha, String consultorio, Medico medico, Empleado empleado, List<Linea> franjas, int totalMinutos) {
        this.fecha = fecha;
        this.consultorio = consultorio;
        this.medico = medico;
        this.empleado = empleado;
        this.franjas = franjas;
        this.totalMinutos = totalMinutos;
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
    
    public Medico getMedico() { 
        return medico;
    }
    
    public void setMedico(Medico medico) {
        this.medico = medico;
    }
    
    public Empleado getEmpleado() { 
        return empleado; 
    }
    
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
    
    public List<Linea> getFranjas() { 
        return franjas; 
    }
    
    public void setFranjas(List<Linea> franjas) {
        this.franjas = franjas;
    }
    
    public int getTotalMinutos() {
        return totalMinutos;
    }
    
    public void setTotalMinutos(int totalMinutos) {
        this.totalMinutos = totalMinutos;
    }
}