package CentroMedico.MicroCompCitaMedica;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compCita")
public class Control {

    @Autowired
    private Servicio s;

    @GetMapping("/especialidad/{esp}")
    public List<Horario> listarMedicosPorEspecialidad(@PathVariable String esp) {
        return s.listarMedicosPorEspecialidad(esp);
    }

    @GetMapping("/medico/{idMedico}")
    public List<Horario> listarHorarioPorMedico(@PathVariable Long idMedico) {
        return s.listarHorarioPorMedico(idMedico);
    }

    @GetMapping("/paciente/{dni}")
    public Paciente buscarPaciente(@PathVariable String dni) {
        return s.buscarPaciente(dni);
    }

    @PostMapping("/solicitar")
    public Salida solicitarCita(@RequestBody Entrada e) {
        return s.solicitarCita(e);
    }

    @GetMapping("/verSalida")
    public Salida verSalida() {
        return s.verSalida();
    }
}