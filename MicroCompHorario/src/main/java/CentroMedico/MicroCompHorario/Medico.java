package CentroMedico.MicroCompHorario;

public class Medico {
    private Long idMed;
    private String nom;
    private String esp;
    private String pas;

    public Medico() {
    }

    public Medico(Long idMed, String nom, String esp, String pas) {
        this.idMed = idMed;
        this.nom = nom;
        this.esp = esp;
    }

    public Long getIdMed() { 
        return idMed; 
    }
    
    public void setIdMed(Long idMed) { 
        this.idMed = idMed;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom; 
    }
    
    public String getEsp() { 
        return esp;
    }
    
    public void setEsp(String esp) {
        this.esp = esp;
    }
    
    public String getPas() {
        return pas;
    }
    
    public void setPas(String pas) {
        this.pas = pas;
    }
}