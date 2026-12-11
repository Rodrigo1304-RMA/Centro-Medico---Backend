package CentroMedico.MicroCompHorario;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rest;

    private final String URL_MEDICO = "http://localhost:8082/medico";
    private final String URL_EMPLEADO = "http://localhost:7071/empleado";
    private final String URL_FRANJA = "http://localhost:7073/franja";
    private final String URL_CARRITO = "http://localhost:7074/carrito";
    private final String URL_HORARIO = "http://localhost:7072/horario";

    private Salida sal;
    private Horario hor;
    private String estadoActual = "Programado";

    public List<FranjaHorario> listarFranjas() {
        FranjaHorario[] arr = rest.getForObject(URL_FRANJA + "/listar", FranjaHorario[].class);
        return Arrays.asList(arr != null ? arr : new FranjaHorario[0]);
    }

    public void agregarFranja(Entrada e) {
        FranjaHorario f = rest.getForObject(URL_FRANJA + "/buscar/" + e.getIdFra(), FranjaHorario.class);
        if (f != null) {
            String estado = (e.getEst() != null && !e.getEst().isBlank()) ? e.getEst() : "Programado";
            Linea lin = new Linea(null, f.getIdFra(), f.getHoraInicio(), f.getHoraFin(), estado);
            rest.postForObject(URL_CARRITO + "/agregar", lin, Void.class);
        }
    }

    public void quitarFranja(Long idLin) {
        rest.delete(URL_CARRITO + "/quitar/" + idLin);
    }

    public List<Linea> verCarrito() {
        Linea[] arr = rest.getForObject(URL_CARRITO + "/listar", Linea[].class);
        return Arrays.asList(arr != null ? arr : new Linea[0]);
    }

    public int verTotalMinutos() {
        Integer total = rest.getForObject(URL_CARRITO + "/total", Integer.class);
        return total != null ? total : 0;
    }

    public void limpiarCarrito() {
        rest.delete(URL_CARRITO + "/limpiar");
    }

    public Salida nuevoHorario(Entrada e) {
        Medico med = rest.getForObject(URL_MEDICO + "/buscar/" + e.getIdMed(), Medico.class);
        if (med != null) {
            med.setPas(null);
        }
        Empleado emp = rest.getForObject(URL_EMPLEADO + "/buscar/" + e.getIdEmp(), Empleado.class);
        if (emp != null) {
            emp.setPas(null);
        }

        this.estadoActual = (e.getEst() != null && !e.getEst().isBlank()) ? e.getEst() : "Programado";
        List<Linea> franjas = verCarrito();
        int totalMin = verTotalMinutos();

        this.sal = new Salida(e.getFecha(), e.getConsultorio(), med, emp, franjas, totalMin);
        return this.sal;
    }

    public Salida verSalida() {
        if (this.sal != null) {
            List<Linea> franjasActuales = verCarrito();
            if (!franjasActuales.isEmpty()) {
                this.sal.setFranjas(franjasActuales);
                this.sal.setTotalMinutos(verTotalMinutos());
            }
        }
        return this.sal;
    }

    public void grabarHorario() {
        if (this.sal == null) {
            return;
        }
        List<Linea> franjas = verCarrito();
        int totalMin = verTotalMinutos();
        if (!franjas.isEmpty()) {
            this.sal.setFranjas(franjas);
            this.sal.setTotalMinutos(totalMin);
        }

        Long idMed = (this.sal.getMedico() != null) ? this.sal.getMedico().getIdMed() : null;
        Long idEmp = (this.sal.getEmpleado() != null) ? this.sal.getEmpleado().getIdEmp() : null;
        String esp = (this.sal.getMedico() != null) ? this.sal.getMedico().getEsp() : null;

        Horario h = new Horario(
                null,
                this.sal.getFecha(),
                this.sal.getConsultorio(),
                this.estadoActual,
                idMed,
                idEmp,
                this.sal.getTotalMinutos(),
                esp
        );

        this.hor = rest.postForObject(URL_HORARIO + "/grabar", h, Horario.class);
        limpiarCarrito();
    }

    public Horario verHorario() {
        return this.hor;
    }
}