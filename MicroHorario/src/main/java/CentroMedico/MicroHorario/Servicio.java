package CentroMedico.MicroHorario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio r;

    public Horario grabar(Horario h) {
        return r.save(h);
    }

    public Horario buscar(Long idHor) {
        return r.findById(idHor).orElse(null);
    }

    public List<Horario> listar() {
        return r.findAll();
    }
    
    public void eliminar(Long idHor){
        r.deleteById(idHor);
    }
    
    public List<Horario> listarPorMedico(Long idMed) {
        return r.findByIdMed(idMed);
    }

    public List<Horario> listarPorEspecialidad(String esp) {
        return r.findByEspIgnoreCase(esp);
    }

    public Horario actualizarEstado(Long idHor, String est) {
        Horario h = r.findById(idHor).orElse(null);
        if (h != null) {
            h.setEst(est);
            return r.save(h);
        }
        return null;
    }
}