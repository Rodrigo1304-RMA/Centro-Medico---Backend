package CentroMedico.MicroPaciente;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/paciente")
public class Control {

    @Autowired
    private Servicio s;

    @PostMapping("/grabar")
    public void grabar(@RequestBody Paciente p) {
        s.grabar(p);
    }

    @GetMapping("/buscar/{dni}")
    public Paciente buscar(@PathVariable String dni) {
        return s.buscar(dni);
    }

    @DeleteMapping("/eliminar/{dni}")
    public void eliminar(@PathVariable String dni) {
        s.eliminar(dni);
    }

    @GetMapping("/listar")
    public List<Paciente> listar() {
        return s.listar();
    }
}