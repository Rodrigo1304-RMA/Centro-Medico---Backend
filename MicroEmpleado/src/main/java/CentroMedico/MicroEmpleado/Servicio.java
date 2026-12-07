package CentroMedico.MicroEmpleado;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio r;

    public void grabar(Empleado e) {
        r.save(e);
    }

    public Empleado buscar(Long idEmp) {
        return r.findById(idEmp).orElse(null);
    }

    public List<Empleado> listar() {
        return r.findAll();
    }
}