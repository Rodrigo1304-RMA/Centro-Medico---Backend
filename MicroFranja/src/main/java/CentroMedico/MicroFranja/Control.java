package CentroMedico.MicroFranja;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/franja")
public class Control {

    @Autowired
    private Servicio s;

    @PostMapping("/grabar")
    public void grabar(@RequestBody FranjaHorario f) {
        s.grabar(f);
    }

    @GetMapping("/buscar/{idFra}")
    public FranjaHorario buscar(@PathVariable Long idFra) {
        return s.buscar(idFra);
    }

    @GetMapping("/listar")
    public List<FranjaHorario> listar() {
        return s.listar();
    }
}