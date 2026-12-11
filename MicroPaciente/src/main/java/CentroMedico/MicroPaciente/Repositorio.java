package CentroMedico.MicroPaciente;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<Paciente, String> {
}