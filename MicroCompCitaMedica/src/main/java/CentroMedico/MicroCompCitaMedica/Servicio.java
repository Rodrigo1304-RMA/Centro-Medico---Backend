package CentroMedico.MicroCompCitaMedica;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rest;

    private final String URL_PACIENTE = "http://localhost:5051/paciente";
    private final String URL_FRANJA = "http://localhost:7073/franja";
    private final String URL_HORARIO = "http://localhost:7072/horario";
    private final String URL_CITA = "http://localhost:8084/cita";

    private Salida sal;

    public List<Horario> listarMedicosPorEspecialidad(String esp) {
        Horario[] arr = rest.getForObject(URL_HORARIO + "/especialidad/" + esp, Horario[].class);
        return Arrays.asList(arr != null ? arr : new Horario[0]);
    }

    public List<Horario> listarHorarioPorMedico(Long idMedico) {
        Horario[] arr = rest.getForObject(URL_HORARIO + "/medico/" + idMedico, Horario[].class);
        return Arrays.asList(arr != null ? arr : new Horario[0]);
    }

    public Paciente buscarPaciente(String dni) {
        return rest.getForObject(URL_PACIENTE + "/buscar/" + dni, Paciente.class);
    }

    public Salida solicitarCita(Entrada e) {
        Paciente pac = rest.getForObject(URL_PACIENTE + "/buscar/" + e.getDniPaciente(), Paciente.class);
        FranjaHorario fra = rest.getForObject(URL_FRANJA + "/buscar/" + e.getIdFra(), FranjaHorario.class);
        Horario hor = rest.getForObject(URL_HORARIO + "/buscar/" + e.getIdHorario(), Horario.class);

        if (pac == null || fra == null || hor == null) {
            return null;
        }

        CitaMedica nuevaCita = new CitaMedica(
                null,
                e.getIdHorario(),
                e.getIdFra(),
                LocalDate.now(),
                e.getDniPaciente(),
                "Registrada"
        );

        CitaMedica citaGuardada = rest.postForObject(URL_CITA + "/grabar", nuevaCita, CitaMedica.class);

        rest.put(URL_HORARIO + "/estado/" + e.getIdHorario() + "/Reservado", null);
        hor.setEst("Reservado");

        this.sal = new Salida(
                citaGuardada != null ? citaGuardada.getIdCita() : null,
                citaGuardada != null ? citaGuardada.getFechaRegistro() : LocalDate.now(),
                pac,
                fra,
                hor,
                citaGuardada != null ? citaGuardada.getEstado() : "Registrada"
        );

        return this.sal;
    }

    public Salida verSalida() {
        return this.sal;
    }
}