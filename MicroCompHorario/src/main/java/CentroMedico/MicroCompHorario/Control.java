package CentroMedico.MicroCompHorario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Control {

    @Autowired
    private Servicio s;

    @GetMapping("/listarFranjas")
    public List<FranjaHorario> listarFranjas() {
        return s.listarFranjas();
    }

    @PostMapping("/agregarFranja")
    public void agregarFranja(@RequestBody Entrada e) {
        s.agregarFranja(e);
    }

    @DeleteMapping("/quitarFranja/{idLin}")
    public void quitarFranja(@PathVariable Long idLin) {
        s.quitarFranja(idLin);
    }

    @GetMapping("/verCarrito")
    public List<Linea> verCarrito() {
        return s.verCarrito();
    }

    @GetMapping("/verTotalMinutos")
    public int verTotalMinutos() {
        return s.verTotalMinutos();
    }

    @DeleteMapping("/limpiarCarrito")
    public void limpiarCarrito() {
        s.limpiarCarrito();
    }

    @PostMapping("/nuevoHorario")
    public Salida nuevoHorario(@RequestBody Entrada e) {
        return s.nuevoHorario(e);
    }

    @GetMapping("/verSalida")
    public Salida verSalida() {
        return s.verSalida();
    }

    @PostMapping("/grabarHorario")
    public void grabarHorario() {
        s.grabarHorario();
    }

    @GetMapping("/verHorario")
    public Horario verHorario() {
        return s.verHorario();
    }
}