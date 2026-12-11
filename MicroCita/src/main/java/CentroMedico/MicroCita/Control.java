package CentroMedico.MicroCita;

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
@RequestMapping("/cita")
public class Control {

    @Autowired
    private Servicio s;

    @PostMapping("/grabar")
    public CitaMedica grabar(@RequestBody CitaMedica c) {
        return s.grabar(c);
    }

    @GetMapping("/buscar/{idCita}")
    public CitaMedica buscar(@PathVariable Long idCita) {
        return s.buscar(idCita);
    }

    @GetMapping("/paciente/{dni}")
    public List<CitaMedica> listarPorPaciente(@PathVariable String dni) {
        return s.listarPorPaciente(dni);
    }

    @DeleteMapping("/eliminar/{idCita}")
    public void eliminar(@PathVariable Long idCita) {
        s.eliminar(idCita);
    }
}