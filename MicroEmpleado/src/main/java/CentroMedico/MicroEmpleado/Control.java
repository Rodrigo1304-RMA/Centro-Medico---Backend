package CentroMedico.MicroEmpleado;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/empleado")
public class Control {

    @Autowired
    private Servicio s;

    @PostMapping("/grabar")
    public void grabar(@RequestBody Empleado e) {
        s.grabar(e);
    }

    @GetMapping("/buscar/{idEmp}")
    public Empleado buscar(@PathVariable Long idEmp) {
        return s.buscar(idEmp);
    }

    @GetMapping("/listar")
    public List<Empleado> listar() {
        return s.listar();
    }
}