package cl.vitairos.citas;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    List<Cita> findByUsuarioEmailOrderByFechaHoraAsc(String usuarioEmail);
}