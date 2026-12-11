package CentroMedico.MicroPaciente;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio r;

    public void grabar(Paciente p) {
        r.save(p);
    }

    public Paciente buscar(String dni) {
        return r.findById(dni).orElse(null);
    }

    public void eliminar(String dni) {
        r.deleteById(dni);
    }

    public List<Paciente> listar() {
        return r.findAll();
    }
}