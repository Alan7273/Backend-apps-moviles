package cl.vitairos.checkins;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CheckInRepository extends JpaRepository<CheckIn, Long> {
    List<CheckIn> findByUsuarioEmailOrderByFechaDesc(String usuarioEmail);
}