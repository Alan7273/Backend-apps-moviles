package cl.vitairos.citas;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CitaService {

    private final CitaRepository repo;

    public CitaService(CitaRepository repo) {
        this.repo = repo;
    }

    public List<Cita> listar(String usuarioEmail) {
        return repo.findByUsuarioEmailOrderByFechaHoraAsc(usuarioEmail);
    }

    public Cita obtener(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Cita no encontrada"));
    }

    public Cita crear(Cita cita) {
        cita.setId(null);
        return repo.save(cita);
    }

    public Cita actualizar(Long id, Cita cita) {
        Cita existente = obtener(id);
        if (!existente.getUsuarioEmail().equalsIgnoreCase(cita.getUsuarioEmail()))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "La cita pertenece a otro usuario");
        cita.setId(id);
        return repo.save(cita);
    }

    public void eliminar(Long id, String usuarioEmail) {
        Cita existente = obtener(id);
        if (!existente.getUsuarioEmail().equalsIgnoreCase(usuarioEmail))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "La cita pertenece a otro usuario");
        repo.deleteById(id);
    }
}