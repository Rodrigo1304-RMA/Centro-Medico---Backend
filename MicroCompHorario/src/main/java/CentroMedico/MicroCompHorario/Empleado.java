package CentroMedico.MicroCompHorario;

public class Empleado {
    private Long idEmp;
    private String nom;
    private String car;
    private String pas;

    public Empleado() {
    }

    public Empleado(Long idEmp, String nom, String car, String pas) {
        this.idEmp = idEmp;
        this.nom = nom;
        this.car = car;
        this.pas = pas;
    }

    public Long getIdEmp() { 
        return idEmp; 
    }
    
    public void setIdEmp(Long idEmp) {
        this.idEmp = idEmp; 
    }
    
    public String getNom() { 
        return nom;
    }
    
    public void setNom(String nom) { 
        this.nom = nom; 
    }
    
    public String getCar() { 
        return car; 
    }
    
    public void setCar(String car) {
        this.car = car;
    }
    
    public String getPas() {
        return pas; 
    }
    
    public void setPas(String pas) {
        this.pas = pas; 
    }
}