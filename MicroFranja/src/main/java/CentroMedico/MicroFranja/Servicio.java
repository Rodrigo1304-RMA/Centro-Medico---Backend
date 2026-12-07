package CentroMedico.MicroFranja;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio r;

    public void grabar(FranjaHorario f) {
        r.save(f);
    }

    public FranjaHorario buscar(Long idFra) {
        return r.findById(idFra).orElse(null);
    }

    public List<FranjaHorario> listar() {
        return r.findAll();
    }
}