package CentroMedico.MicroHorario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/horario")
public class Control {

    @Autowired
    private Servicio s;

    @PostMapping("/grabar")
    public Horario grabar(@RequestBody Horario h) {
        return s.grabar(h);
    }

    @GetMapping("/buscar/{idHor}")
    public Horario buscar(@PathVariable Long idHor) {
        return s.buscar(idHor);
    }

    @GetMapping("/listar")
    public List<Horario> listar() {
        return s.listar();
    }
    
    @DeleteMapping("/eliminar/{idHor}")
    public void eliminar(@PathVariable Long idHor) {
        s.eliminar(idHor);
    }
    
    @GetMapping("/medico/{idMed}")
    public List<Horario> listarPorMedico(@PathVariable Long idMed) {
        return s.listarPorMedico(idMed);
    }

    @GetMapping("/especialidad/{esp}")
    public List<Horario> listarPorEspecialidad(@PathVariable String esp) {
        return s.listarPorEspecialidad(esp);
    }

    @PutMapping("/estado/{idHor}/{est}")
    public Horario actualizarEstado(@PathVariable Long idHor, @PathVariable String est) {
        return s.actualizarEstado(idHor, est);
    }
}