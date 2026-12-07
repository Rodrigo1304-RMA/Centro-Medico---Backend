package CentroMedico.MicroCarrito;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Linea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLin;
    private Long idFra;
    private String ini;
    private String fin;
    private String est;

    public Linea() {
    }

    public Linea(Long idLin, Long idFra, String ini, String fin, String est) {
        this.idLin = idLin;
        this.idFra = idFra;
        this.ini = ini;
        this.fin = fin;
        this.est = est;
    }

    public Long getIdLin() {
        return idLin;
    }

    public void setIdLin(Long idLin) {
        this.idLin = idLin;
    }

    public Long getIdFra() {
        return idFra;
    }

    public void setIdFra(Long idFra) {
        this.idFra = idFra;
    }

    public String getIni() {
        return ini;
    }

    public void setIni(String ini) {
        this.ini = ini;
    }

    public String getFin() {
        return fin;
    }

    public void setFin(String fin) {
        this.fin = fin;
    }

    public String getEst() {
        return est;
    }

    public void setEst(String est) {
        this.est = est;
    }
}