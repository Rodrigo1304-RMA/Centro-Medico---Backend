package CentroMedico.MicroCita;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio r;

    public CitaMedica grabar(CitaMedica c) {
        if (c.getFechaRegistro() == null) {
            c.setFechaRegistro(LocalDate.now());
        }
        return r.save(c);
    }

    public CitaMedica buscar(Long idCita) {
        return r.findById(idCita).orElse(null);
    }

    public List<CitaMedica> listarPorPaciente(String dni) {
        return r.findByDniPaciente(dni);
    }

    public void eliminar(Long idCita) {
        r.deleteById(idCita);
    }
}