package cl.vitairos.checkins;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CheckInService {

    private final CheckInRepository repo;

    public CheckInService(CheckInRepository repo) {
        this.repo = repo;
    }

    public List<CheckIn> listar(String usuarioEmail) {
        return repo.findByUsuarioEmailOrderByFechaDesc(usuarioEmail);
    }

    public CheckIn obtener(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Check-in no encontrado"));
    }

    public CheckIn crear(CheckIn checkIn) {
        checkIn.setId(null);
        return repo.save(checkIn);
    }

    public CheckIn actualizar(Long id, CheckIn checkIn) {
        obtener(id);
        checkIn.setId(id);
        return repo.save(checkIn);
    }

    public void eliminar(Long id) {
        obtener(id);
        repo.deleteById(id);
    }
}