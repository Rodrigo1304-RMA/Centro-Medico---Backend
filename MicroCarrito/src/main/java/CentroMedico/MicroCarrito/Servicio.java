package CentroMedico.MicroCarrito;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public void agregar(Linea lin) {
        repo.save(lin);
    }

    public void quitar(Long idLin) {
        repo.deleteById(idLin);
    }

    public List<Linea> listar() {
        return repo.findAll();
    }

    public void limpiar() {
        repo.deleteAll();
    }

    public int totalMinutos() {
        int total = 0;
        for (Linea lin : repo.findAll()) {
            if (lin.getIni() != null && lin.getFin() != null) {
                LocalTime inicio = LocalTime.parse(lin.getIni());
                LocalTime fin = LocalTime.parse(lin.getFin());
                total += (int) Duration.between(inicio, fin).toMinutes();
            }
        }
        return total;
    }
}