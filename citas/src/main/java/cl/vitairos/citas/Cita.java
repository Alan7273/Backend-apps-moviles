package cl.vitairos.citas;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String usuarioEmail;

    @Min(1)
    private long profesionalId;

    private long fechaHora;

    @NotBlank
    @Size(max = 500)
    @Column(length = 500)
    private String motivo;

    @Pattern(regexp = "SOLICITADA|CONFIRMADA|REPROGRAMADA|CANCELADA|REALIZADA")
    private String estado = "SOLICITADA";

    private boolean compartirResumen;

    @Size(max = 2000)
    @Column(length = 2000)
    private String resumenContexto = "";
}