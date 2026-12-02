package cl.vitairos.checkins;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/checkins")
public class CheckInController {

    private final CheckInService service;

    public CheckInController(CheckInService service) {
        this.service = service;
    }

    @GetMapping
    public List<CheckIn> listar(@RequestParam String usuarioEmail) {
        return service.listar(usuarioEmail);
    }

    @GetMapping("/{id}")
    public CheckIn obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CheckIn crear(@Valid @RequestBody CheckIn checkIn) {
        return service.crear(checkIn);
    }

    @PutMapping("/{id}")
    public CheckIn actualizar(@PathVariable Long id, @Valid @RequestBody CheckIn checkIn) {
        return service.actualizar(id, checkIn);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
